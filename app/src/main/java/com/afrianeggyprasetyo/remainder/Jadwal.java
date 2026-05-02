package com.afrianeggyprasetyo.remainder;

public class Jadwal {
    private int id;
    private String nama;
    private String tanggalDari;
    private String tanggalSampai;

    public Jadwal() {
    }

    public Jadwal(int id, String nama, String tanggalDari, String tanggalSampai) {
        this.id = id;
        this.nama = nama;
        this.tanggalDari = tanggalDari;
        this.tanggalSampai = tanggalSampai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTanggalDari() {
        return tanggalDari;
    }

    public void setTanggalDari(String tanggalDari) {
        this.tanggalDari = tanggalDari;
    }

    public String getTanggalSampai() {
        return tanggalSampai;
    }

    public void setTanggalSampai(String tanggalSampai) {
        this.tanggalSampai = tanggalSampai;
    }
}
