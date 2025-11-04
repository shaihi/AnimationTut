package com.shaihi.animationtut;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    private Handler handler;
    private Runnable runAnimation;
    private ImageView runner;
    private float x = 0;  // מיקום אופקי
    private int screenWidth;
    private Button btnStart, btnStop;
    private boolean isRunning = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        runner = findViewById(R.id.runner);

        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRunning) {
                    isRunning = true;
                    handler.post(runAnimation);
                }
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isRunning = false;
                handler.removeCallbacks(runAnimation);
            }
        });


        // קבל את רוחב המסך
        screenWidth = getResources().getDisplayMetrics().widthPixels;
        // יצירת Handler
        handler = new Handler();

        runAnimation = new Runnable() {
            @Override
            public void run() {
                if (!isRunning) return;

                x = x + 5;
                if (x > screenWidth) {
                    x = -100;
                }
                runner.setX(x);
                handler.postDelayed(this, 30);
            }

        };

    }

}