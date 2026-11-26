package com.example.ffdemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private DemoView demo;
    private LinearLayout panel;

    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        getWindow().setStatusBarColor(Color.rgb(12, 12, 16));
        getWindow().setNavigationBarColor(Color.rgb(12, 12, 16));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(12, 12, 16));

        TextView title = new TextView(this);
        title.setText("FF DEMO  •  ANDROID");
        title.setTextColor(Color.WHITE);
        title.setTextSize(20);
        title.setGravity(Gravity.CENTER);
        title.setPadding(12, 16, 12, 12);
        title.setTypeface(null, 1);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView warning = new TextView(this);
        warning.setText("SIMULADOR INDEPENDENTE — não se conecta ao Free Fire");
        warning.setTextColor(Color.rgb(255, 180, 90));
        warning.setTextSize(11);
        warning.setGravity(Gravity.CENTER);
        warning.setPadding(8, 0, 8, 10);
        root.addView(warning);

        demo = new DemoView(this);
        root.addView(demo, new LinearLayout.LayoutParams(-1, 0, 1));

        ScrollView scroll = new ScrollView(this);
        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(14, 8, 14, 14);
        scroll.addView(panel);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 240));

        addToggle("ESP BOX", true, 0);
        addToggle("ESP LINE", true, 1);
        addToggle("ESP SKELETON", false, 2);
        addToggle("NICKNAME + DISTANCE", true, 3);
        addToggle("AIM COLLIDER (visual)", true, 4);
        addToggle("AIM LOCK (alvo simulado)", false, 5);

        TextView fovLabel = label("FOV: 120");
        panel.addView(fovLabel);
        SeekBar fov = new SeekBar(this);
        fov.setMax(200);
        fov.setProgress(120);
        fov.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean u) {
                int value = Math.max(10, p);
                fovLabel.setText("FOV: " + value);
                demo.setFov(value);
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });
        panel.addView(fov);

        Button reset = new Button(this);
        reset.setText("REINICIAR DEMONSTRAÇÃO");
        reset.setOnClickListener(v -> demo.resetDemo());
        panel.addView(reset);

        setContentView(root);
    }

    private TextView label(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(Color.WHITE);
        t.setTextSize(13);
        t.setPadding(2, 7, 2, 2);
        return t;
    }

    private void addToggle(String name, boolean checked, int feature) {
        Switch sw = new Switch(this);
        sw.setText(name);
        sw.setTextColor(Color.WHITE);
        sw.setTextSize(13);
        sw.setPadding(2, 5, 2, 5);
        sw.setChecked(checked);
        sw.setOnCheckedChangeListener((button, isChecked) -> demo.setFeature(feature, isChecked));
        panel.addView(sw, new LinearLayout.LayoutParams(-1, -2));
        demo.setFeature(feature, checked);
    }
          }
