package com.afrianeggyprasetyo.remainder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class JadwalAdapter extends RecyclerView.Adapter<JadwalAdapter.JadwalViewHolder> {

    private List<Jadwal> jadwalList;
    private OnJadwalClickListener listener;

    public interface OnJadwalClickListener {
        void onUbahClick(Jadwal jadwal);
        void onHapusClick(Jadwal jadwal); // TAMBAH METHOD HAPUS
    }

    public JadwalAdapter(List<Jadwal> jadwalList, OnJadwalClickListener listener) {
        this.jadwalList = jadwalList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JadwalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_jadwal, parent, false);
        return new JadwalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JadwalViewHolder holder, int position) {
        Jadwal jadwal = jadwalList.get(position);
        holder.tvNama.setText(jadwal.getNama());
        holder.tvTanggalDari.setText("Dari: " + jadwal.getTanggalDari());
        holder.tvTanggalSampai.setText("Sampai: " + jadwal.getTanggalSampai());

        holder.btnUbah.setOnClickListener(v -> listener.onUbahClick(jadwal));
        holder.btnHapus.setOnClickListener(v -> listener.onHapusClick(jadwal)); // TAMBAH LISTENER HAPUS
    }

    @Override
    public int getItemCount() {
        return jadwalList.size();
    }

    static class JadwalViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvTanggalDari, tvTanggalSampai;
        Button btnUbah, btnHapus; // TAMBAH BUTTON HAPUS

        public JadwalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaJadwal);
            tvTanggalDari = itemView.findViewById(R.id.tvTanggalDari);
            tvTanggalSampai = itemView.findViewById(R.id.tvTanggalSampai);
            btnUbah = itemView.findViewById(R.id.btnUbah);
            btnHapus = itemView.findViewById(R.id.btnHapus); // INISIALISASI BUTTON HAPUS
        }
    }
}