package com.simats.ewp2;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class TaskActivity extends AppCompatActivity {

    EditText editDate, editTiming;
    Button btnUpload;

    String startTime = "";
    String endTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);

        editDate = findViewById(R.id.editDate);
        editTiming = findViewById(R.id.editTiming);
        btnUpload = findViewById(R.id.btnUpload);

        // Date Picker
        editDate.setOnClickListener(v -> showDatePicker());

        // Time Picker (two-step)
        editTiming.setOnClickListener(v -> showStartTimePicker());

        // Upload Button Logic
        btnUpload.setOnClickListener(v -> uploadTask());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                    editDate.setText(date);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void showStartTimePicker() {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    startTime = String.format("%02d:%02d", hourOfDay, minute);
                    showEndTimePicker(); // Once start selected, prompt end
                },
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true
        ).show();
    }

    private void showEndTimePicker() {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    endTime = String.format("%02d:%02d", hourOfDay, minute);
                    editTiming.setText(startTime + " to " + endTime);
                },
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true
        ).show();
    }

    private void uploadTask() {
        String date = editDate.getText().toString().trim();
        String timing = editTiming.getText().toString().trim();

        if (TextUtils.isEmpty(date) || TextUtils.isEmpty(timing)) {
            Toast.makeText(this, "Please select both date and timing", Toast.LENGTH_SHORT).show();
            return;
        }

        // Placeholder for upload logic
        Toast.makeText(this, "Task Uploaded Successfully", Toast.LENGTH_SHORT).show();
    }
}
