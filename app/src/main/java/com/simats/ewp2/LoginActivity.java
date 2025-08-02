package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Spinner roleSpinner;
    Button loginButton, signInButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen); // Make sure this matches your XML filename

        // Initialize UI components
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        roleSpinner = findViewById(R.id.roleSpinner);
        loginButton = findViewById(R.id.loginButton);
        signInButton = findViewById(R.id.signInButton);

        // Populate the spinner (dropdown)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.roles_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roleSpinner.setAdapter(adapter);

        // Handle Login button click
        loginButton.setOnClickListener(v -> {
            String role = roleSpinner.getSelectedItem().toString();

            if (role.equals("Admin")) {
                Intent intent = new Intent(LoginActivity.this, AdminDashboard.class);
                startActivity(intent);
            } else if (role.equals("Employee")) {
                Intent intent = new Intent(LoginActivity.this, EmployeeDashboardActivity.class);
                startActivity(intent);
            }
        });

        // Handle Sign-In button (optional)
        signInButton.setOnClickListener(v -> {
            // Navigate to Sign-Up screen (if you have one)
            Intent intent = new Intent(LoginActivity.this, LoginClass.class);
            startActivity(intent);
        });
    }
}
