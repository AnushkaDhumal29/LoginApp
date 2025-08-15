package com.v2v.loginapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.third_activity);

        String username = getIntent().getStringExtra("user");
        TextView textView = findViewById(R.id.textview);
        textView.setText("Hello!! " + username);

        Button logoutBtn = findViewById(R.id.logoutbtn); // Make sure this button is in your XML
        logoutBtn.setOnClickListener(v -> {
            SharedPreferences preferences = getSharedPreferences("loginprefs", MODE_PRIVATE);
            preferences.edit().clear().apply();

            startActivity(new Intent(ThirdActivity.this, MainActivity.class));
            finish();
        });
    }
}
