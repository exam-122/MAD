package com.example.practical6;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
  Button btnStart;
  ProgressBar progressBar;
  TextView txtProgress, txtMessage;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);

    btnStart = findViewById(R.id.btStart);
    progressBar = findViewById(R.id.progressBar);
    txtMessage = findViewById(R.id.txtMessage);
    txtProgress = findViewById(R.id.txtProgress);

    btnStart.setOnClickListener(v -> {
      new ProgressTask().execute();
    });
  }

  private class ProgressTask extends AsyncTask<Void, Integer, String> {
    @Override
    protected void onPreExecute() {
      super.onPreExecute();
      progressBar.setProgress(0);
      txtProgress.setText("Progress: 0%");
      txtMessage.setText("");
    }

    @Override
    protected String doInBackground(Void... voids) {
      int progress = 0;
      while (progress <= 100) {
        try {
          Thread.sleep(50);

        } catch (InterruptedException e) {
          e.printStackTrace();
        }

        publishProgress(progress);
        progress++;
      }
      return "Task Completed";
    }

    @Override
    protected void onProgressUpdate(Integer... values) {
      int value = values[0];
      progressBar.setProgress(value);
      txtProgress.setText("Progress : " + value + "%");
    }

    @Override
    protected void onPostExecute(String result) {
      txtMessage.setText(result);
    }
  }
}
