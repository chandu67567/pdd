package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView; // Make sure to use androidx version

public class ViewTaskActivity extends AppCompatActivity {

    TextView viewTasks, editEmployeeName, editDate, editTime, editStatus;
    CardView cardTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_task); // Ensure this matches your XML file name

        viewTasks = findViewById(R.id.view_tasks);
        editEmployeeName = findViewById(R.id.editemployee_name);
        editDate = findViewById(R.id.editdate);
        editTime = findViewById(R.id.edittime);
        editStatus = findViewById(R.id.editstatus);
        cardTask = findViewById(R.id.card_task); // 🟢 Add this line

        // Set example data
        editEmployeeName.setText("EMPLOYEE NAME: John Doe");
        editDate.setText("DATE: 21-05-2004");
        editTime.setText("TIME: 10:00AM");
        editStatus.setText("Task status: Completed");

        // 🔗 Set click listener to navigate to ViewTaskActivity2
        cardTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ViewTaskActivity.this, ViewTaskActivity2.class);
                startActivity(intent);
            }
        });
    }
}
