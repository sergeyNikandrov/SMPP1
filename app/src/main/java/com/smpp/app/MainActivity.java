package com.smpp.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnStart;
    Button btnEmergency;
    Button btnAbout;
    Button btnGuide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnStart = findViewById(R.id.btnStart);
        btnEmergency = findViewById(R.id.btnEmergency);
        btnAbout = findViewById(R.id.btnAbout);
        btnGuide = findViewById(R.id.btnGuide);

        // Оказание помощи
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    HelpActivity.class
            );
            startActivity(intent);
        });

        // Экстренные номера
        btnEmergency.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    activity_emergency.class
            );
            startActivity(intent);
        });

        // О приложении
        btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );
            startActivity(intent);
        });

        // Экстренная ситуация
        btnGuide.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    EmergencyGuideActivity.class
            );
            startActivity(intent);
        });
    }
}