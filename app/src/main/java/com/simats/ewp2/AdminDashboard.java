package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboard extends AppCompatActivity {

    LinearLayout employeeList, task, setting, viewTasks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_dashboard);

        employeeList = findViewById(R.id.employeeList);
        task = findViewById(R.id.task);
        setting = findViewById(R.id.setting);
        viewTasks = findViewById(R.id.viewTasks);

        employeeList.setOnClickListener(v -> {
            startActivity(new Intent(this, EmployeeListActivity.class));
        });

        task.setOnClickListener(v -> {
            startActivity(new Intent(this, TaskActivity.class));
        });

        setting.setOnClickListener(v -> {
            startActivity(new Intent(this, SettingActivity.class));
        });

        viewTasks.setOnClickListener(v -> {
            startActivity(new Intent(this, ViewTaskActivity.class));
        });
    }
}
