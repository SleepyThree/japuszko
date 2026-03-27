package com.example.myapplication;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView[] jablka;
    TextView punktyText, czasText;

    int punkty = 0;

    Handler handler = new Handler();
    Runnable runnable;

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        punktyText = findViewById(R.id.punkty);
        czasText = findViewById(R.id.czas);
        jablka = new ImageView[]{
                findViewById(R.id.imageView),
                findViewById(R.id.jabko2),
                findViewById(R.id.jabko3),
                findViewById(R.id.jabko4),
                findViewById(R.id.jabko8),
                findViewById(R.id.jabko9),
                findViewById(R.id.jabko10),
                findViewById(R.id.jabko11),
                findViewById(R.id.jabko12)
        };

        for (ImageView jablko : jablka) {
            jablko.setOnClickListener(v -> {
                punkty++;
                punktyText.setText(String.valueOf(punkty));
                pokazJablko();
            });
        }

        startGame();
    }

    private void startGame() {
        new CountDownTimer(30000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                czasText.setText(String.valueOf(millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                czasText.setText("0");
                handler.removeCallbacks(runnable);
                for (ImageView jablko : jablka) {
                    jablko.setVisibility(View.INVISIBLE);
                }
            }
        }.start();

        runnable = new Runnable() {
            @Override
            public void run() {
                pokazJablko();
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(runnable);
    }

    private void pokazJablko() {
        for (ImageView jablko : jablka) {
            jablko.setVisibility(View.INVISIBLE);
        }
        int index = random.nextInt(jablka.length);
        jablka[index].setVisibility(View.VISIBLE);
    }
}