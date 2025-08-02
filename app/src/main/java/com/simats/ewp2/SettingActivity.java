package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SettingActivity extends AppCompatActivity {

    Button btnProfileEdit, btnUpdate, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        btnProfileEdit = findViewById(R.id.editProfileEdit);
        //btnUpdate = findViewById(R.id.editUpdate);
        btnLogout = findViewById(R.id.editLogout);

        btnProfileEdit.setOnClickListener(v -> {
            // Example: Navigate to ProfileActivity
            Intent intent = new Intent(SettingActivity.this, ProfileEditActivity.class);
            startActivity(intent);
        });

//        btnUpdate.setOnClickListener(v -> {
//            Toast.makeText(SettingActivity.this, "App Updated!", Toast.LENGTH_SHORT).show();
//            // You could add update logic or navigation here
//        });

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(SettingActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();
            // Example: Clear session and return to Login
            Intent intent = new Intent(SettingActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
