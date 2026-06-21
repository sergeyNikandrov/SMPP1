package com.smpp.app;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    TextView txtTitle, txtInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        txtTitle = findViewById(R.id.txtTitle);
        txtInfo = findViewById(R.id.txtInfo);

        String title = getIntent().getStringExtra("title");
        String info = getIntent().getStringExtra("info");

        txtTitle.setText(title);
        txtInfo.setText(info);
    }
}