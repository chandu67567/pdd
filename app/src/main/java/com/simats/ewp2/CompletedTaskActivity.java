package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.simats.ewp2.Task;


public class CompletedTaskActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TaskAdapter taskAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_completed_task);

        initViews();
        setupRecyclerView();
        loadCompletedTasks();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recycler_view);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(new ArrayList<>(), task -> {
            Intent intent = new Intent(CompletedTaskActivity.this, ViewWorkDetailsActivity.class);
            intent.putExtra("title", task.getTitle());
            intent.putExtra("timing", task.getTime());
            intent.putExtra("date", task.getDate());
            startActivity(intent);
        });
        recyclerView.setAdapter(taskAdapter);
    }

    private void loadCompletedTasks() {
        List<Task> completedTasks = new ArrayList<>();
        completedTasks.add(new Task("Design of App", "9:30 to 11:30", "23/04/2025", Task.TaskStatus.COMPLETED));
        completedTasks.add(new Task("Backend completed", "4:30 to 6:30", "23/04/2025", Task.TaskStatus.COMPLETED));
        completedTasks.add(new Task("Continuation of Backend", "9:30 to 11:30", "24/04/2025", Task.TaskStatus.COMPLETED));
        completedTasks.add(new Task("Frontend started", "4:30 to 6:30", "24/04/2025", Task.TaskStatus.COMPLETED));

        taskAdapter.updateTasks(completedTasks);
    }
}
