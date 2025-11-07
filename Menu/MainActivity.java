package com.example.practical4;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
  RelativeLayout rootLayout;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);

    rootLayout = findViewById(R.id.root_layout);

  }

  @Override
  public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.options_menu, menu);
    return true;
  }

  @Override
  public boolean onOptionsItemSelected(MenuItem item) {
    if (item.getItemId() == R.id.color_red) {
      rootLayout.setBackgroundColor(Color.RED);
    } else if (item.getItemId() == R.id.color_green) {
      rootLayout.setBackgroundColor(Color.GREEN);
    } else if (item.getItemId() == R.id.color_yellow) {
      rootLayout.setBackgroundColor(R.id.color_yellow);
    }

    return super.onOptionsItemSelected(item);

  }

}