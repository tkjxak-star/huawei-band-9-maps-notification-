package com.mapsband.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
        }
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 96, 48, 48);

        Button access = new Button(this);
        access.setText("1. Izinkan baca notifikasi");
        access.setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));

        Button test = new Button(this);
        test.setText("2. Tes kirim ke band (5 detik)");
        test.setOnClickListener(v -> v.postDelayed(() ->
                Band.send(getApplicationContext(), "200 m", "Belok kiri (tes)"), 5000));

        root.addView(access);
        root.addView(test);
        setContentView(root);
    }
}
