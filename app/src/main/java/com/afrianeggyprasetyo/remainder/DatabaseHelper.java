package com.afrianeggyprasetyo.remainder;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "jadwal.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_JADWAL = "jadwal";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA = "nama";
    private static final String COLUMN_TANGGAL_DARI = "tanggal_dari";
    private static final String COLUMN_TANGGAL_SAMPAI = "tanggal_sampai";

    private static final String CREATE_TABLE_JADWAL =
            "CREATE TABLE " + TABLE_JADWAL + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NAMA + " TEXT NOT NULL, " +
                    COLUMN_TANGGAL_DARI + " TEXT NOT NULL, " +
                    COLUMN_TANGGAL_SAMPAI + " TEXT NOT NULL)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_JADWAL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_JADWAL);
        onCreate(db);
    }

    public long addJadwal(Jadwal jadwal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, jadwal.getNama());
        values.put(COLUMN_TANGGAL_DARI, jadwal.getTanggalDari());
        values.put(COLUMN_TANGGAL_SAMPAI, jadwal.getTanggalSampai());

        long id = db.insert(TABLE_JADWAL, null, values);
        db.close();
        return id;
    }

    public List<Jadwal> getAllJadwal() {
        List<Jadwal> jadwalList = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_JADWAL + " ORDER BY " + COLUMN_ID + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Jadwal jadwal = new Jadwal();
                jadwal.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                jadwal.setNama(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAMA)));
                jadwal.setTanggalDari(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TANGGAL_DARI)));
                jadwal.setTanggalSampai(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TANGGAL_SAMPAI)));
                jadwalList.add(jadwal);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return jadwalList;
    }

    public int updateJadwal(Jadwal jadwal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, jadwal.getNama());
        values.put(COLUMN_TANGGAL_DARI, jadwal.getTanggalDari());
        values.put(COLUMN_TANGGAL_SAMPAI, jadwal.getTanggalSampai());

        int rows = db.update(TABLE_JADWAL, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(jadwal.getId())});
        db.close();
        return rows;
    }

    public int deleteJadwal(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_JADWAL, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }
}