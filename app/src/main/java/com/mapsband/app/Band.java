package com.mapsband.app;

import android.app.*;
import android.content.Context;

final class Band {
    private static final String CHANNEL = "arah";
    private static int lastId = 0;

    static void send(Context c, String title, String text) {
        NotificationManager nm = c.getSystemService(NotificationManager.class);
        nm.createNotificationChannel(new NotificationChannel(
                CHANNEL, "Arah ke band", NotificationManager.IMPORTANCE_HIGH));
        // ID baru tiap kali, supaya dianggap notifikasi baru oleh Huawei Health
        if (lastId != 0) nm.cancel(lastId);
        lastId = (lastId % 1000) + 1;
        String head = title;
        String body = text;
        String label = Arrow.label(title);
        if (!label.isEmpty()) {
            head = title.substring(0, 1) + " " + label;
            String rest = title.substring(1).trim();
            body = rest.isEmpty() ? text : rest + "\n" + text;
        }
        nm.notify(lastId, new Notification.Builder(c, CHANNEL)
                .setSmallIcon(android.R.drawable.ic_dialog_map)
                .setContentTitle(head)
                .setContentText(body)
                .setStyle(new Notification.BigTextStyle().bigText(body))
                .build());
    }
}
