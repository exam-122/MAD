package com.example.practical17;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

  ImageView imageView;
  Button btnFade, btnRotate, btnScale;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    imageView = findViewById(R.id.imageView);
    btnFade = findViewById(R.id.btnFade);
    btnRotate = findViewById(R.id.btnRotate);
    btnScale = findViewById(R.id.btnScale);

    btnFade.setOnClickListener(v -> startAnimation(R.anim.fade));
    btnRotate.setOnClickListener(v -> startAnimation(R.anim.rotate));
    btnScale.setOnClickListener(v -> startAnimation(R.anim.zoom));
  }

  private void startAnimation(int animRes) {
    Animation animation = AnimationUtils.loadAnimation(this, animRes);
    imageView.startAnimation(animation);
  }
}
