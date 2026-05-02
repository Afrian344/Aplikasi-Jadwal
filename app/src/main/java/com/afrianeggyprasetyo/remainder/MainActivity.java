package com.afrianeggyprasetyo.remainder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements JadwalAdapter.OnJadwalClickListener {

    private RecyclerView recyclerView;
    private JadwalAdapter adapter;
    private List<Jadwal> jadwalList;
    private DatabaseHelper dbHelper;
    private FloatingActionButton fabAdd;
    private LinearLayout emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        jadwalList = new ArrayList<>();

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);
        emptyState = findViewById(R.id.emptyState);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new JadwalAdapter(jadwalList, this);
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BuatJadwalActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadJadwal();
    }

    private void loadJadwal() {
        jadwalList.clear();
        jadwalList.addAll(dbHelper.getAllJadwal());
        adapter.notifyDataSetChanged();

        if (jadwalList.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onUbahClick(Jadwal jadwal) {
        Intent intent = new Intent(this, UbahJadwalActivity.class);
        intent.putExtra("jadwal_id", jadwal.getId());
        intent.putExtra("jadwal_nama", jadwal.getNama());
        intent.putExtra("jadwal_dari", jadwal.getTanggalDari());
        intent.putExtra("jadwal_sampai", jadwal.getTanggalSampai());
        startActivity(intent);
    }

    // Tambahkan di method onHapusClick

    @Override
    public void onHapusClick(Jadwal jadwal) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Jadwal")
                .setMessage("Apakah Anda yakin ingin menghapus jadwal \"" + jadwal.getNama() + "\"?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    int rows = dbHelper.deleteJadwal(jadwal.getId());
                    if (rows > 0) {
                        // CANCEL NOTIFIKASI
                        NotificationHelper.cancelNotification(this, jadwal.getId());

                        loadJadwal();
                        Toast.makeText(this, "Jadwal dan notifikasi berhasil dihapus", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}