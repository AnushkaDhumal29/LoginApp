package com.v2v.loginapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;

public class SecondActivity extends AppCompatActivity {
    String usernameText, passwordText;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);
        db = new UserDBHelper(this);

        EditText usernameET = findViewById(R.id.username);
        EditText passwordET = findViewById(R.id.password);
        Button button = findViewById(R.id.btn);
        TextView signupText = findViewById(R.id.signup);

        signupText.setOnClickListener(v -> {
            startActivity(new Intent(SecondActivity.this, MainActivity.class));
            finish();
        });

        SharedPreferences sharedPreferences = getSharedPreferences("loginprefs", MODE_PRIVATE);
        String savedUsername = sharedPreferences.getString("Username", null);
        if (savedUsername != null) {
            usernameET.setText(savedUsername);
        }

        button.setOnClickListener(v -> {
            usernameText = usernameET.getText().toString().trim();
            passwordText = passwordET.getText().toString().trim();

            if (!usernameText.isEmpty() && passwordText.length() >= 8) {
                String hashedInputPassword = Password.hashPassword(passwordText);
                String dbPass = db.getPassword(usernameText);

                if (Objects.equals(dbPass, hashedInputPassword)) {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("Username", usernameText);
                    editor.apply();

                    startActivity(new Intent(SecondActivity.this, ThirdActivity.class)
                            .putExtra("user", usernameText));
                    finish();
                } else {
                    Toast.makeText(this, "Incorrect password!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Invalid username or password!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
