package com.simats.ewp2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ViewWorkDetailsActivity extends AppCompatActivity {

    TextView tvTitle, tvTiming, tvDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_work_details);

        // Bind views
        tvTitle = findViewById(R.id.tv_title);
        tvTiming = findViewById(R.id.tv_timing);
        tvDate = findViewById(R.id.tv_date);

        // Get intent data
        String title = getIntent().getStringExtra("title");
        String timing = getIntent().getStringExtra("timing");
        String date = getIntent().getStringExtra("date");

        // Set data to views
        tvTitle.setText(title);
        tvTiming.setText(timing);
        tvDate.setText(date);
    }
}
