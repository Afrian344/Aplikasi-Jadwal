package com.afrianeggyprasetyo.remainder;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class NotificationHelper {

    public static void scheduleNotification(Context context, Jadwal jadwal) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        Intent intent = new Intent(context, NotificationReceiver.class);
        intent.putExtra("nama_jadwal", jadwal.getNama());
        intent.putExtra("tanggal_dari", jadwal.getTanggalDari());
        intent.putExtra("jadwal_id", jadwal.getId());

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                jadwal.getId(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Parse tanggal dari string
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            Date date = sdf.parse(jadwal.getTanggalDari());

            if (date != null) {
                long triggerTime = date.getTime();

                // Set alarm 10 menit sebelum jadwal
                long reminderTime = triggerTime - (10 * 60 * 1000);

                // Cek jika waktu sudah lewat
                if (reminderTime > System.currentTimeMillis()) {
                    // Set exact alarm
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        alarmManager.setExactAndAllowWhileIdle(
                                AlarmManager.RTC_WAKEUP,
                                reminderTime,
                                pendingIntent
                        );
                    } else {
                        alarmManager.setExact(
                                AlarmManager.RTC_WAKEUP,
                                reminderTime,
                                pendingIntent
                        );
                    }

                    Toast.makeText(context,
                            "Notifikasi dijadwalkan 10 menit sebelum acara",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context,
                            "Waktu jadwal sudah lewat",
                            Toast.LENGTH_SHORT).show();
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
            Toast.makeText(context,
                    "Error parsing tanggal",
                    Toast.LENGTH_SHORT).show();
        }
    }

    public static void cancelNotification(Context context, int jadwalId) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        Intent intent = new Intent(context, NotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                jadwalId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        alarmManager.cancel(pendingIntent);
    }
}