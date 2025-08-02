//package com.simats.ewp2;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.CardView;
//import androidx.appcompat.app.AppCompatActivity;
//
//public class EmployeeDashboardActivity extends AppCompatActivity {
//
//    CardView cardSettings, cardUpload, cardViewWork;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_employee_dashboard);
//
//        cardSettings = findViewById(R.id.card_settings);
//        cardUpload = findViewById(R.id.card_upload);
//        cardViewWork = findViewById(R.id.card_view_work);
//
//        cardSettings.setOnClickListener(v -> {
//            startActivity(new Intent(EmployeeDashboardActivity.this, SettingsActivity.class));
//        });
//
//        cardUpload.setOnClickListener(v -> {
//            startActivity(new Intent(EmployeeDashboardActivity.this, TaskActivity.class));
//        });
//
//        cardViewWork.setOnClickListener(v -> {
//            startActivity(new Intent(EmployeeDashboardActivity.this, ViewTaskActivity.class));
//        });
//    }
//}
