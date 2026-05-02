package com.afrianeggyprasetyo.remainder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CalendarView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class PilihTanggalUbahActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private Button btnBatal, btnSimpan;
    private String selectedDate = "";
    private String selectingFor = "";
    private String namaAcara = "";
    private String tanggalDari = "";
    private String tanggalSampai = "";
    private int jadwalId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pilih_tanggal);

        calendarView = findViewById(R.id.calendarView);
        btnBatal = findViewById(R.id.btnBatal);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Ambil data dari intent
        selectingFor = getIntent().getStringExtra("selecting_for");
        jadwalId = getIntent().getIntExtra("jadwal_id", 0);
        namaAcara = getIntent().getStringExtra("nama_acara");
        tanggalDari = getIntent().getStringExtra("tanggal_dari");
        tanggalSampai = getIntent().getStringExtra("tanggal_sampai");

        final long[] selectedTimestamp = {System.currentTimeMillis()};

        // Listener ketika tanggal dipilih
        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, dayOfMonth);
            selectedTimestamp[0] = calendar.getTimeInMillis();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            selectedDate = sdf.format(new Date(selectedTimestamp[0]));
        });

        // Tombol BATAL - kembali ke UbahJadwalActivity
        btnBatal.setOnClickListener(v -> {
            Intent intent = new Intent(this, UbahJadwalActivity.class);
            intent.putExtra("jadwal_id", jadwalId);
            intent.putExtra("jadwal_nama", namaAcara);
            intent.putExtra("jadwal_dari", tanggalDari);
            intent.putExtra("jadwal_sampai", tanggalSampai);
            startActivity(intent);
            finish();
        });

        // Tombol SIMPAN - kembali ke UbahJadwalActivity dengan tanggal baru
        btnSimpan.setOnClickListener(v -> {
            // Jika belum pilih tanggal, gunakan tanggal hari ini
            if (selectedDate.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
                selectedDate = sdf.format(new Date());
            }

            Intent intent = new Intent(this, UbahJadwalActivity.class);
            intent.putExtra("jadwal_id", jadwalId);
            intent.putExtra("updated_nama", namaAcara);

            // Update tanggal sesuai yang dipilih (dari atau sampai)
            if ("dari".equals(selectingFor)) {
                intent.putExtra("updated_dari", selectedDate);
                intent.putExtra("updated_sampai", tanggalSampai);
            } else {
                intent.putExtra("updated_dari", tanggalDari);
                intent.putExtra("updated_sampai", selectedDate);
            }

            startActivity(intent);
            finish();
        });
    }
}