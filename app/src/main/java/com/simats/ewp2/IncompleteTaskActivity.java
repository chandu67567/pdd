package com.simats.ewp2;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class IncompleteTaskActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TaskAdapter taskAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incomplete_task);

        initViews();
        setupRecyclerView();
        loadIncompleteTasks();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recycler_view);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(new ArrayList<>(), task -> {
            Intent intent = new Intent(IncompleteTaskActivity.this, ViewWorkDetailsActivity.class);
            intent.putExtra("title", task.getTitle());
            intent.putExtra("task", task.getTitle());
            intent.putExtra("file", "No file attached");
            intent.putExtra("timing", task.getTime());
            intent.putExtra("date", task.getDate());
            startActivity(intent);
        });
        recyclerView.setAdapter(taskAdapter);
    }

    private void loadIncompleteTasks() {
        List<Task> incompleteTasks = new ArrayList<>();
        incompleteTasks.add(new Task("Design of App", "4:30 to 6:30", "05/07/2025", Task.TaskStatus.INCOMPLETE));
        incompleteTasks.add(new Task("Backend completed", "4:30 to 6:30", "05/07/2025", Task.TaskStatus.INCOMPLETE));

        taskAdapter.updateTasks(incompleteTasks);
    }
}
