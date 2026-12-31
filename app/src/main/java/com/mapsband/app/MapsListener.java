package com.mapsband.app;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class MapsListener extends NotificationListenerService {
    private static final String MAPS = "com.google.android.apps.maps";
    private static final long REPEAT_MS = 10000;
    private String lastKey = "";
    private long lastSent = 0;

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (!MAPS.equals(sbn.getPackageName()) || !sbn.isOngoing()) return;
        Bundle e = sbn.getNotification().extras;
        String title = str(e.getCharSequence(Notification.EXTRA_TITLE));
        String text = str(e.getCharSequence(Notification.EXTRA_TEXT));
        if (title.isEmpty() && text.isEmpty()) return;

        // Kirim segera saat instruksi berubah (angka jarak diabaikan),
        // selain itu tiap 10 detik untuk update jarak
        long now = System.currentTimeMillis();
        String key = (title + "|" + text).replaceAll("[0-9.,]+", "");
        if (key.equals(lastKey) && now - lastSent < REPEAT_MS) return;
        lastKey = key;
        lastSent = now;
        String arrow = Arrow.of(title + " " + text);
        Band.send(this, (arrow + " " + title).trim(), text);
    }

    private static String str(CharSequence s) {
        return s == null ? "" : s.toString();
    }
}
