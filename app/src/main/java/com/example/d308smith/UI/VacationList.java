package com.example.d308smith.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.d308smith.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import Entities.Vacations;
import Repository.Repository;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import Entities.Vacations;
import Repository.Repository;

public class VacationList extends AppCompatActivity {

    private Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_list);

        repository = new Repository(getApplication());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        FloatingActionButton button = findViewById(R.id.addButton);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(VacationList.this, VacationDetails.class);
            startActivity(intent);
        });
        //section B1 --I kept losing this
        repository = new Repository(getApplication());

        RecyclerView recyclerView = findViewById(R.id.vacationRecyclerView);
        VacationAdapter adapter = new VacationAdapter(this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Vacations> allVacations = repository.getAllVacations();
        adapter.setVacations(allVacations);
    }
    //section B1
    @Override
    protected void onResume() {
        super.onResume();

        RecyclerView recyclerView = findViewById(R.id.vacationRecyclerView);
        VacationAdapter adapter = new VacationAdapter(this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Vacations> allVacations = repository.getAllVacations();
        adapter.setVacations(allVacations);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.sampleData) {

            Vacations vacation = new Vacations(
                    "Icelandic Cruise",
                    "Enterprise Cruise",
                    "10/19/26",
                    "10/28/26"
            );
            repository.insert(vacation);

            vacation = new Vacations(
                    "Moscow Trip",
                    "Tourist Hotel",
                    "07/08/26",
                    "07/16/26"
            );
            repository.insert(vacation);

            vacation = new Vacations(
                    "New York City",
                    "Marriott Suites",
                    "08/08/26",
                    "08/16/26"
            );
            repository.insert(vacation);

            Toast.makeText(VacationList.this, "Sample vacations added", Toast.LENGTH_LONG).show();
            return true;
        }

        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }

        return true;
    }
}