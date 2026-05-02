package com.afrianeggyprasetyo.remainder;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class UbahJadwalActivity extends AppCompatActivity {

    private static final String TAG = "UbahJadwal";

    private EditText etNamaAcara;
    private TextView tvDariUbah, tvSampaiUbah;
    private Button btnBatal, btnSimpan;
    private FloatingActionButton fabAdd;
    private DatabaseHelper dbHelper;
    private int jadwalId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            setContentView(R.layout.activity_ubah_jadwal);
            Log.d(TAG, "Layout loaded successfully");

            // Inisialisasi database
            dbHelper = new DatabaseHelper(this);

            // Inisialisasi views dengan try-catch
            try {
                etNamaAcara = findViewById(R.id.etNamaAcara);
                tvDariUbah = findViewById(R.id.tvDariUbah);
                tvSampaiUbah = findViewById(R.id.tvSampaiUbah);
                btnBatal = findViewById(R.id.btnBatal);
                btnSimpan = findViewById(R.id.btnReset);
                fabAdd = findViewById(R.id.fabAdd);
                Log.d(TAG, "All views initialized");
            } catch (Exception e) {
                Log.e(TAG, "Error finding views: " + e.getMessage());
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                finish();
                return;
            }

            // Ambil data dari intent
            jadwalId = getIntent().getIntExtra("jadwal_id", 0);
            String namaAcara = getIntent().getStringExtra("jadwal_nama");
            String tanggalDari = getIntent().getStringExtra("jadwal_dari");
            String tanggalSampai = getIntent().getStringExtra("jadwal_sampai");

            Log.d(TAG, "Received data - ID: " + jadwalId + ", Nama: " + namaAcara);

            // Cek jika ada data yang di-update (kembali dari pilih tanggal)
            if (getIntent().hasExtra("updated_nama")) {
                namaAcara = getIntent().getStringExtra("updated_nama");
            }
            if (getIntent().hasExtra("updated_dari")) {
                tanggalDari = getIntent().getStringExtra("updated_dari");
            }
            if (getIntent().hasExtra("updated_sampai")) {
                tanggalSampai = getIntent().getStringExtra("updated_sampai");
            }

            // Set data ke views (dengan null check)
            if (namaAcara != null && etNamaAcara != null) {
                etNamaAcara.setText(namaAcara);
            }
            if (tanggalDari != null && tvDariUbah != null) {
                tvDariUbah.setText(tanggalDari);
            }
            if (tanggalSampai != null && tvSampaiUbah != null) {
                tvSampaiUbah.setText(tanggalSampai);
            }

            // Klik TextView untuk ubah tanggal DARI
            if (tvDariUbah != null) {
                tvDariUbah.setOnClickListener(v -> {
                    Log.d(TAG, "Klik ubah tanggal DARI");
                    Intent intent = new Intent(this, PilihTanggalUbahActivity.class);
                    intent.putExtra("selecting_for", "dari");
                    intent.putExtra("jadwal_id", jadwalId);
                    intent.putExtra("nama_acara", etNamaAcara.getText().toString());
                    intent.putExtra("tanggal_dari", tvDariUbah.getText().toString());
                    intent.putExtra("tanggal_sampai", tvSampaiUbah.getText().toString());
                    startActivity(intent);
                    finish();
                });
            }

            // Klik TextView untuk ubah tanggal SAMPAI
            if (tvSampaiUbah != null) {
                tvSampaiUbah.setOnClickListener(v -> {
                    Log.d(TAG, "Klik ubah tanggal SAMPAI");
                    Intent intent = new Intent(this, PilihTanggalUbahActivity.class);
                    intent.putExtra("selecting_for", "sampai");
                    intent.putExtra("jadwal_id", jadwalId);
                    intent.putExtra("nama_acara", etNamaAcara.getText().toString());
                    intent.putExtra("tanggal_dari", tvDariUbah.getText().toString());
                    intent.putExtra("tanggal_sampai", tvSampaiUbah.getText().toString());
                    startActivity(intent);
                    finish();
                });
            }

            // Tombol BATAL
            if (btnBatal != null) {
                btnBatal.setOnClickListener(v -> {
                    Log.d(TAG, "Tombol Batal diklik");
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                });
            }

            // Tombol SIMPAN
            if (btnSimpan != null) {
                btnSimpan.setOnClickListener(v -> {
                    Log.d(TAG, "Tombol Simpan diklik");

                    String nama = etNamaAcara.getText().toString().trim();
                    String dari = tvDariUbah.getText().toString().trim();
                    String sampai = tvSampaiUbah.getText().toString().trim();

                    // Validasi
                    if (nama.isEmpty()) {
                        Toast.makeText(this, "Masukkan nama acara", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (dari.isEmpty()) {
                        Toast.makeText(this, "Pilih tanggal dari", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (sampai.isEmpty()) {
                        Toast.makeText(this, "Pilih tanggal sampai", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Buat object jadwal dengan data terbaru
                    Jadwal jadwal = new Jadwal(jadwalId, nama, dari, sampai);

                    // Update ke database
                    int rows = dbHelper.updateJadwal(jadwal);
                    Log.d(TAG, "Update result: " + rows + " rows");

                    if (rows > 0) {
                        Toast.makeText(this, "Jadwal berhasil diubah", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, MainActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(this, "Gagal mengubah jadwal", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            // FAB Add
            if (fabAdd != null) {
                fabAdd.setOnClickListener(v -> {
                    Log.d(TAG, "FAB Add diklik");
                    Intent intent = new Intent(this, BuatJadwalActivity.class);
                    startActivity(intent);
                    finish();
                });
            }

            Log.d(TAG, "onCreate completed successfully");

        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }
}