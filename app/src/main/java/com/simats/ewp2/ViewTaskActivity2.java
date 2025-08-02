package com.simats.ewp2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ViewTaskActivity2 extends AppCompatActivity {

    TextView tvWorkTitle, tvWork, tvFileAttached, tvDate, tvTime, tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_task2);

        // Initialize views
        tvWorkTitle = findViewById(R.id.tvWorkTitle);
        tvWork = findViewById(R.id.tvWork);
        tvFileAttached = findViewById(R.id.tvFileAttached);
        tvDate = findViewById(R.id.tvDate);
        tvTime = findViewById(R.id.tvTime);
        tvStatus = findViewById(R.id.tvStatus);

        // Set example data
        tvWorkTitle.setText("Work Title: Backend Task");
        tvWork.setText("BACKED CODE COMPLETED");
        tvFileAttached.setText("backend_report.pdf");
        tvDate.setText("21-05-2004");
        tvTime.setText("10:00 AM");
        tvStatus.setText("Completed");
    }
}
