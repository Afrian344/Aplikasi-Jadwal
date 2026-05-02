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

public class PilihTanggalActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private Button btnBatal, btnSimpan;
    private String selectedDate = "";
    private String selectingFor = "";
    private String namaAcara = "";
    private String tanggalDari = "";
    private String tanggalSampai = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pilih_tanggal);

        calendarView = findViewById(R.id.calendarView);
        btnBatal = findViewById(R.id.btnBatal);
        btnSimpan = findViewById(R.id.btnSimpan);

        selectingFor = getIntent().getStringExtra("selecting_for");
        namaAcara = getIntent().getStringExtra("nama_acara");
        tanggalDari = getIntent().getStringExtra("tanggal_dari");
        tanggalSampai = getIntent().getStringExtra("tanggal_sampai");

        final long[] selectedTimestamp = {System.currentTimeMillis()};

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, dayOfMonth);
            selectedTimestamp[0] = calendar.getTimeInMillis();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            selectedDate = sdf.format(new Date(selectedTimestamp[0]));
        });

        // TOMBOL BATAL - KEMBALI KE BUAT JADWAL (BUKAN MAIN ACTIVITY)
        btnBatal.setOnClickListener(v -> {
            Intent intent = new Intent(this, BuatJadwalActivity.class);
            intent.putExtra("nama_acara", namaAcara);
            intent.putExtra("tanggal_dari", tanggalDari);
            intent.putExtra("tanggal_sampai", tanggalSampai);
            startActivity(intent);
            finish();
        });

        btnSimpan.setOnClickListener(v -> {
            if (selectedDate.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
                selectedDate = sdf.format(new Date());
            }

            Intent intent = new Intent(this, BuatJadwalActivity.class);
            intent.putExtra("nama_acara", namaAcara);

            if ("dari".equals(selectingFor)) {
                intent.putExtra("tanggal_dari", selectedDate);
                intent.putExtra("tanggal_sampai", tanggalSampai);
            } else {
                intent.putExtra("tanggal_dari", tanggalDari);
                intent.putExtra("tanggal_sampai", selectedDate);
            }

            startActivity(intent);
            finish();
        });
    }
}