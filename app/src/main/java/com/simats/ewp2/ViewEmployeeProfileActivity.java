package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ViewEmployeeProfileActivity extends AppCompatActivity {

    TextView nameTextView, deptTextView;
    LinearLayout completedTaskLayout, incompletedTaskLayout, activeTaskLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.employee_profile);

        // Get data from Intent
        String name = getIntent().getStringExtra("name");
        String department = getIntent().getStringExtra("department");

        // Bind views
        nameTextView = findViewById(R.id.tv_name);
        deptTextView = findViewById(R.id.tv_department);

        completedTaskLayout = findViewById(R.id.layout_completed_task);
        incompletedTaskLayout = findViewById(R.id.layout_incompleted_task);
        activeTaskLayout = findViewById(R.id.layout_active_task);

        // Set text
        nameTextView.setText(name);
        deptTextView.setText(department);

        // Click listeners
        completedTaskLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, CompletedTaskActivity.class);
            startActivity(intent);
        });

        incompletedTaskLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, IncompleteTaskActivity.class);
            startActivity(intent);
        });

        activeTaskLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, ActiveTaskActivity.class);
            startActivity(intent);
        });
    }
}
