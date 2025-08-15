package com.v2v.loginapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    String usernameText, passwordText, confirmPassword, emailText;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = new UserDBHelper(this);


        SharedPreferences sharedPreferences = getSharedPreferences("loginprefs", MODE_PRIVATE);
        String savedUsername = sharedPreferences.getString("Username", null);
        if (savedUsername != null) {
            startActivity(new Intent(MainActivity.this, ThirdActivity.class)
                    .putExtra("user", savedUsername));
            finish();
            return;
        }

        EditText usernameET = findViewById(R.id.username);
        EditText passwordET = findViewById(R.id.password);
        EditText confirmPassET = findViewById(R.id.confirmpass);
        EditText emailET = findViewById(R.id.email);
        Button button = findViewById(R.id.btn);
        TextView loginText = findViewById(R.id.loginText);

        loginText.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SecondActivity.class));
            finish();
        });

        button.setOnClickListener(v -> {
            usernameText = usernameET.getText().toString().trim();
            passwordText = passwordET.getText().toString().trim();
            confirmPassword = confirmPassET.getText().toString().trim();
            emailText = emailET.getText().toString().trim();

            if (usernameText.isEmpty() || passwordText.isEmpty() || confirmPassword.isEmpty() || emailText.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!passwordText.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else if (passwordText.length() < 8) {
                Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show();
            } else {
                String hashedPassword = Password.hashPassword(passwordText);
                boolean success = db.registerUser(usernameText, hashedPassword, emailText);
                if (success) {
                    Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();

                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("Username", usernameText);
                    editor.apply();

                    startActivity(new Intent(MainActivity.this, ThirdActivity.class)
                            .putExtra("user", usernameText));
                    finish();
                } else {
                    Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
