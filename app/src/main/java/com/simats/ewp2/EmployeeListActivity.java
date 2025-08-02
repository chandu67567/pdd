package com.simats.ewp2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class EmployeeListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<com.simats.ewp2.EmployeeModel> employeeList;
    com.simats.ewp2.EmployeeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_list);

        recyclerView = findViewById(R.id.recyclerView);
        employeeList = new ArrayList<>();

        employeeList.add(new EmployeeModel("Suresh.B", "Design Department"));
        employeeList.add(new EmployeeModel("Chandana", "Marketing Department"));
        employeeList.add(new EmployeeModel("Kumar", "Design Department"));
        employeeList.add(new EmployeeModel("Aruna", "Marketing Department"));
        employeeList.add(new EmployeeModel("Chandu", "Account Department"));
        employeeList.add(new EmployeeModel("Satya", "Marketing Department"));

        adapter = new com.simats.ewp2.EmployeeAdapter(this, employeeList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}
