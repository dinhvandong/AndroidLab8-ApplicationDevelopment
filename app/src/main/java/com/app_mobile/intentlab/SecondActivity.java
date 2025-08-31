package com.app_mobile.intentlab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvDisplay = findViewById(R.id.tvDisplay);
        Button btnGoBack = findViewById(R.id.btnGoBack);
        Button btnOpenWeb = findViewById(R.id.btnOpenWeb);

        // Receive data from MainActivity
        Intent intent = getIntent();
        String receivedMessage = intent.getStringExtra("EXTRA_MESSAGE");
        if (receivedMessage != null && !receivedMessage.isEmpty()) {
            tvDisplay.setText(receivedMessage);
        } else {
            tvDisplay.setText("No message received");
        }

        // Go back to MainActivity
        btnGoBack.setOnClickListener(v -> {
            Intent backIntent = new Intent(SecondActivity.this, MainActivity.class);
            startActivity(backIntent);
        });

        // Open website
        btnOpenWeb.setOnClickListener(v -> {
            Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://developer.android.com"));
            startActivity(webIntent);
        });
    }
}
