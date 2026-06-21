package com.smpp.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HelpActivity extends AppCompatActivity {

    Button btnPneumonia, btnFaint, btnHeart, btnPoison;
    Button btnBurn, btnFracture, btnBleeding, btnStroke, btnConvulsion;;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        btnPneumonia = findViewById(R.id.btnPneumonia);
        btnFaint = findViewById(R.id.btnFaint);
        btnHeart = findViewById(R.id.btnHeart);
        btnPoison = findViewById(R.id.btnPoison);
        btnBurn = findViewById(R.id.btnBurn);
        btnFracture = findViewById(R.id.btnFracture);
        btnBleeding = findViewById(R.id.btnBleeding);
        btnStroke = findViewById(R.id.btnStroke);
        btnConvulsion = findViewById(R.id.btnConvulsion);

        btnPneumonia.setOnClickListener(v -> {
            openInfo(
                    "Пневмония",
                    "1. Вызвать скорую помощь.\n\n" +
                            "2. Обеспечить покой больному.\n\n" +
                            "3. Давать теплое питье.\n\n" +
                            "4. Следить за температурой.\n\n" +
                            "5. Не заниматься самолечением."
            );
        });

        btnFaint.setOnClickListener(v -> {
            openInfo(
                    "Обморок",
                    "1. Уложить человека на спину.\n\n" +
                            "2. Поднять ноги выше головы.\n\n" +
                            "3. Ослабить тесную одежду.\n\n" +
                            "4. Обеспечить доступ свежего воздуха.\n\n" +
                            "5. При необходимости вызвать скорую помощь."
            );
        });

        btnHeart.setOnClickListener(v -> {
            openInfo(
                    "Инфаркт",
                    "1. Немедленно вызвать скорую помощь.\n\n" +
                            "2. Посадить человека.\n\n" +
                            "3. Обеспечить покой.\n\n" +
                            "4. Контролировать состояние до приезда врачей."
            );
        });

        btnPoison.setOnClickListener(v -> {
            openInfo(
                    "Отравление",
                    "1. Прекратить контакт с токсином.\n\n" +
                            "2. Дать воду.\n\n" +
                            "3. Вызвать скорую помощь.\n\n" +
                            "4. Следить за дыханием и сознанием."

            );
        });
        btnBurn.setOnClickListener(v -> {
            openInfo(
                    "Ожог",
                    "1. Охладить место ожога прохладной водой 10-15 минут.\n\n" +
                            "2. Не прокалывать пузыри.\n\n" +
                            "3. Наложить стерильную повязку.\n\n" +
                            "4. При сильном ожоге вызвать скорую помощь."
            );
        });btnFracture.setOnClickListener(v -> {
            openInfo(
                    "Перелом",
                    "1. Обеспечить неподвижность поврежденной конечности.\n\n" +
                            "2. Наложить шину при возможности.\n\n" +
                            "3. Приложить холод.\n\n" +
                            "4. Вызвать скорую помощь."
            );
        });btnBleeding.setOnClickListener(v -> {
            openInfo(
                    "Кровотечение",
                    "1. Поднять поврежденную конечность.\n\n" +
                            "2. Наложить давящую повязку.\n\n" +
                            "3. При сильном кровотечении использовать жгут.\n\n" +
                            "4. Немедленно обратиться за медицинской помощью."
            );
        });btnStroke.setOnClickListener(v -> {
            openInfo(
                    "Инсульт",
                    "1. Немедленно вызвать скорую помощь.\n\n" +
                            "2. Уложить человека с приподнятой головой.\n\n" +
                            "3. Обеспечить доступ свежего воздуха.\n\n" +
                            "4. Не давать еду и воду."
            );
        });btnConvulsion.setOnClickListener(v -> {
            openInfo(
                    "Судороги",
                    "1. Убрать опасные предметы рядом.\n\n" +
                            "2. Не удерживать человека силой.\n\n" +
                            "3. После приступа уложить на бок.\n\n" +
                            "4. При длительном приступе вызвать скорую помощь."
            );
        });
    }

    private void openInfo(String title, String info) {

        Intent intent = new Intent(
                HelpActivity.this,
                InfoActivity.class
        );

        intent.putExtra("title", title);
        intent.putExtra("info", info);

        startActivity(intent);
    }
}