package com.example.practical5;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
  TextView textViewCountter;
  Button btnStart, btnStop;

  int counter = 0;
  boolean isRunning = false;
  Handler handler = new Handler();
  Runnable runnable;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);

    textViewCountter = findViewById(R.id.textViewCounter);
    btnStart = findViewById(R.id.btnStart);
    btnStop = findViewById(R.id.btnStop);

    runnable = new Runnable() {
      @Override
      public void run() {
        if (isRunning) {
          counter++;
          textViewCountter.setText(String.valueOf(counter));
          handler.postDelayed(this, 1000);
        }
      }
    };

    btnStart.setOnClickListener(v -> {
      if (!isRunning) {
        isRunning = true;
        handler.post(runnable);
      }
    });
    btnStop.setOnClickListener(v -> {
      isRunning = false;
      handler.removeCallbacks(runnable);
    });

  }
}