package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ActiveTaskActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TaskAdapter taskAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_active_task);

        initViews();
        setupRecyclerView();
        loadActiveTasks();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recycler_view);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(new ArrayList<>(), task -> {
            Intent intent = new Intent(ActiveTaskActivity.this, ViewWorkDetailsActivity.class);
            intent.putExtra("title", task.getTitle());
            intent.putExtra("task", task.getTitle());
            intent.putExtra("file", "No file attached");
            intent.putExtra("timing", task.getTime());
            intent.putExtra("date", task.getDate());
            startActivity(intent);
        });
        recyclerView.setAdapter(taskAdapter);
    }

    private void loadActiveTasks() {
        List<Task> activeTasks = new ArrayList<>();
        activeTasks.add(new Task("Frontend started", "4:30 to 6:30", "25/07/2025", Task.TaskStatus.ACTIVE));
        activeTasks.add(new Task("Starting New App", "9:30 to 11:30", "26/07/2025", Task.TaskStatus.ACTIVE));

        taskAdapter.updateTasks(activeTasks);
    }
}
