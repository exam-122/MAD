package com.example.practical12;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

  Button btnLoad, btnSend;
  ListView listView;
  EditText etPhone, etMessage;
  ArrayList<String> smsList;
  ArrayAdapter<String> adapter;

  private static final int PERMISSION_REQUEST_CODE = 100;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    btnLoad = findViewById(R.id.btn_load_sms);
    btnSend = findViewById(R.id.btn_send);
    listView = findViewById(R.id.list_sms);
    etPhone = findViewById(R.id.et_phone);
    etMessage = findViewById(R.id.et_message);

    smsList = new ArrayList<>();
    adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, smsList);
    listView.setAdapter(adapter);

    if (!hasPermissions()) {
      requestPermissions();
    }

    btnLoad.setOnClickListener(v -> {
      if (hasPermissions()) {
        loadSMS();
      } else {
        requestPermissions();
      }
    });

    btnSend.setOnClickListener(v -> {
      if (hasPermissions()) {
        sendSMS();
      } else {
        requestPermissions();
      }
    });
  }

  private boolean hasPermissions() {
    return ContextCompat.checkSelfPermission(this, Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED
        && ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED
        && ContextCompat.checkSelfPermission(this,
            Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED;
  }

  private void requestPermissions() {
    ActivityCompat.requestPermissions(this,
        new String[] { Manifest.permission.READ_SMS, Manifest.permission.SEND_SMS, Manifest.permission.RECEIVE_SMS },
        PERMISSION_REQUEST_CODE);
  }

  private void loadSMS() {
    smsList.clear();
    ContentResolver resolver = getContentResolver();
    Cursor cursor = resolver.query(Uri.parse("content://sms/inbox"),
        null, null, null, null);

    if (cursor != null && cursor.moveToFirst()) {
      do {
        String address = cursor.getString(cursor.getColumnIndexOrThrow("address"));
        String body = cursor.getString(cursor.getColumnIndexOrThrow("body"));
        smsList.add("From: " + address + "\n" + body);
      } while (cursor.moveToNext());
      cursor.close();
    }

    adapter.notifyDataSetChanged();
    Toast.makeText(this, "Messages Loaded", Toast.LENGTH_SHORT).show();
  }

  private void sendSMS() {
    String number = etPhone.getText().toString().trim();
    String message = etMessage.getText().toString().trim();

    if (number.isEmpty() || message.isEmpty()) {
      Toast.makeText(this, "Please enter number and message", Toast.LENGTH_SHORT).show();
      return;
    }

    try {
      SmsManager smsManager = SmsManager.getDefault();
      smsManager.sendTextMessage(number, null, message, null, null);
      Toast.makeText(this, "Message Sent!", Toast.LENGTH_SHORT).show();
    } catch (Exception e) {
      Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
    }
  }

  @Override
  public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    if (requestCode == PERMISSION_REQUEST_CODE) {
      if (hasPermissions()) {
        Toast.makeText(this, "Permissions Granted", Toast.LENGTH_SHORT).show();
      } else {
        Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
      }
    }
  }
}
