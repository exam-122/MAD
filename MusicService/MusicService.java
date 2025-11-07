package com.example.practical7;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Toast;

public class MusicService extends Service {

  private MediaPlayer player;
  private Handler handler = new Handler();
  private Runnable showMessageTask;

  @Override
  public void onCreate() {
    super.onCreate();

    player = MediaPlayer.create(this, R.raw.song);
    player.setLooping(true);

    showMessageTask = new Runnable() {
      @Override
      public void run() {
        Toast.makeText(MusicService.this, "Music is playing...", Toast.LENGTH_SHORT).show();
        handler.postDelayed(this, 5000);
      }
    };
  }

  @Override
  public int onStartCommand(Intent intent, int flags, int startId) {
    if (!player.isPlaying()) {
      player.start();
      handler.post(showMessageTask);
      Toast.makeText(this, "Service Started: Music Playing", Toast.LENGTH_SHORT).show();
    }
    return START_STICKY;
  }

  @Override
  public void onDestroy() {
    super.onDestroy();
    if (player != null && player.isPlaying()) {
      player.stop();
      player.release();
    }
    handler.removeCallbacks(showMessageTask);
    Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show();
  }

  @Override
  public IBinder onBind(Intent intent) {
    return null;
  }
}
