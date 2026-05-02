package com.afrianeggyprasetyo.remainder;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class BuatJadwalActivity extends AppCompatActivity {

    private static final int NOTIFICATION_PERMISSION_CODE = 100;

    private EditText etNamaAcara;
    private TextView tvTanggalDari, tvTanggalSampai;
    private Button btnBatal, btnSimpan;
    private DatabaseHelper dbHelper;
    private String tanggalDari = "";
    private String tanggalSampai = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buat_jadwal);

        dbHelper = new DatabaseHelper(this);

        etNamaAcara = findViewById(R.id.etNamaAcara);
        tvTanggalDari = findViewById(R.id.tvTanggalDari);
        tvTanggalSampai = findViewById(R.id.tvTanggalSampai);
        btnBatal = findViewById(R.id.btnBatal);
        btnSimpan = findViewById(R.id.btnNext);
        LinearLayout btnPilihTanggalDari = findViewById(R.id.btnPilihTanggalDari);
        LinearLayout btnPilihTanggalSampai = findViewById(R.id.btnPilihTanggalSampai);

        // Request permission notifikasi untuk Android 13+
        checkNotificationPermission();

        // Restore data jika kembali dari halaman pilih tanggal
        if (getIntent().hasExtra("tanggal_dari")) {
            tanggalDari = getIntent().getStringExtra("tanggal_dari");
            tvTanggalDari.setText(tanggalDari);
        }
        if (getIntent().hasExtra("tanggal_sampai")) {
            tanggalSampai = getIntent().getStringExtra("tanggal_sampai");
            tvTanggalSampai.setText(tanggalSampai);
        }
        if (getIntent().hasExtra("nama_acara")) {
            etNamaAcara.setText(getIntent().getStringExtra("nama_acara"));
        }

        btnPilihTanggalDari.setOnClickListener(v -> {
            Intent intent = new Intent(this, PilihTanggalActivity.class);
            intent.putExtra("selecting_for", "dari");
            intent.putExtra("nama_acara", etNamaAcara.getText().toString());
            intent.putExtra("tanggal_dari", tanggalDari);
            intent.putExtra("tanggal_sampai", tanggalSampai);
            startActivity(intent);
            finish();
        });

        btnPilihTanggalSampai.setOnClickListener(v -> {
            Intent intent = new Intent(this, PilihTanggalActivity.class);
            intent.putExtra("selecting_for", "sampai");
            intent.putExtra("nama_acara", etNamaAcara.getText().toString());
            intent.putExtra("tanggal_dari", tanggalDari);
            intent.putExtra("tanggal_sampai", tanggalSampai);
            startActivity(intent);
            finish();
        });

        btnBatal.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // SIMPAN JADWAL DAN SET NOTIFIKASI
        btnSimpan.setOnClickListener(v -> {
            String nama = etNamaAcara.getText().toString().trim();

            if (nama.isEmpty()) {
                Toast.makeText(this, "Masukkan nama acara", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tanggalDari.isEmpty()) {
                Toast.makeText(this, "Pilih tanggal dari", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tanggalSampai.isEmpty()) {
                Toast.makeText(this, "Pilih tanggal sampai", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simpan ke database
            Jadwal jadwal = new Jadwal(0, nama, tanggalDari, tanggalSampai);
            long id = dbHelper.addJadwal(jadwal);

            if (id > 0) {
                jadwal.setId((int) id);

                // SET NOTIFIKASI
                NotificationHelper.scheduleNotification(this, jadwal);

                Toast.makeText(this, "Jadwal berhasil ditambahkan dengan notifikasi", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Gagal menambahkan jadwal", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_CODE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Izin notifikasi diberikan", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Izin notifikasi ditolak. Notifikasi tidak akan muncul.", Toast.LENGTH_LONG).show();
            }
        }
    }
}