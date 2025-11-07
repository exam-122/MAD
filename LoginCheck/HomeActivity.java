package com.example.practical2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.home_main);

    TextView welcomeText = findViewById(R.id.welcomeText);
    String username = getIntent().getStringExtra("USERNAME");
    welcomeText.setText("Welcome, " + username + "!");
  }
}