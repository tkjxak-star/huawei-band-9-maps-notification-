package com.mapsband.app;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class MapsListener extends NotificationListenerService {
    private static final String MAPS = "com.google.android.apps.maps";
    private static final long REPEAT_MS = 30000;
    private String lastText = "";
    private long lastSent = 0;

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (!MAPS.equals(sbn.getPackageName()) || !sbn.isOngoing()) return;
        Bundle e = sbn.getNotification().extras;
        String title = str(e.getCharSequence(Notification.EXTRA_TITLE));
        String text = str(e.getCharSequence(Notification.EXTRA_TEXT));
        if (title.isEmpty() && text.isEmpty()) return;

        // Kirim saat instruksi berubah, atau tiap 30 detik untuk update jarak
        long now = System.currentTimeMillis();
        if (text.equals(lastText) && now - lastSent < REPEAT_MS) return;
        lastText = text;
        lastSent = now;
        String arrow = Arrow.of(title + " " + text);
        Band.send(this, (arrow + " " + title).trim(), text);
    }

    private static String str(CharSequence s) {
        return s == null ? "" : s.toString();
    }
}
