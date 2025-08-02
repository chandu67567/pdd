package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ViewWorkActivity extends AppCompatActivity {

    CardView cardCompleted, cardIncomplete, cardActive;
    TextView completedCount, incompleteCount, activeCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_work);

        cardCompleted = findViewById(R.id.cardCompleted);
        cardIncomplete = findViewById(R.id.cardIncomplete);
        cardActive = findViewById(R.id.cardActive);

        completedCount = findViewById(R.id.completedCount);
        incompleteCount = findViewById(R.id.incompleteCount);
        activeCount = findViewById(R.id.activeCount);

        // Example click listeners (update with actual destinations)
        cardCompleted.setOnClickListener(v -> {
            //Navigate to completed tasks list
            startActivity(new Intent(this, CompletedTaskActivity.class));
        });

        cardIncomplete.setOnClickListener(v -> {
            // Navigate to incomplete tasks
            startActivity(new Intent(this, IncompleteTaskActivity.class));
        });

        cardActive.setOnClickListener(v -> {
            // Navigate to active tasks
            startActivity(new Intent(this, ActiveTaskActivity.class));
        });
    }
}
