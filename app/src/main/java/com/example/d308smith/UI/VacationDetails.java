package com.example.d308smith.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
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

import Entities.Excursions;

public class VacationDetails extends AppCompatActivity {

    private Repository repository;

    private EditText editTitle;
    private EditText editHotel;
    private EditText editStartDate;
    private EditText editEndDate;

    private int vacationID;
    private RecyclerView excursionRecyclerView ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_details);

        repository = new Repository(getApplication());

        editTitle = findViewById(R.id.editTitle);
        editHotel = findViewById(R.id.editHotel);
        editStartDate = findViewById(R.id.editStartDate);
        editEndDate = findViewById(R.id.editEndDate);

        vacationID = getIntent().getIntExtra("vacationID", -1);

        if (vacationID != -1) {
            editTitle.setText(getIntent().getStringExtra("title"));
            editHotel.setText(getIntent().getStringExtra("hotel"));
            editStartDate.setText(getIntent().getStringExtra("startDate"));
            editEndDate.setText(getIntent().getStringExtra("endDate"));
        }

        excursionRecyclerView = findViewById(R.id.excursionRecyclerView);
        excursionRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadAssociatedExcursions();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//excursion button
        FloatingActionButton button = findViewById(R.id.floatingActionButton);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(VacationDetails.this, ExcursionDetails.class);
            intent.putExtra("vacationID", vacationID);
            intent.putExtra("vacationStartDate", editStartDate.getText().toString());
            intent.putExtra("vacationEndDate", editEndDate.getText().toString());
            startActivity(intent);
        });
    }
    //related to seeing excursions
    private void loadAssociatedExcursions() {
        List<Excursions> associatedExcursions =
                repository.getAssociatedExcursions(vacationID);

        ExcursionAdapter adapter = new ExcursionAdapter(
                this,
                associatedExcursions,
                editStartDate.getText().toString(),
                editEndDate.getText().toString()
        );

        excursionRecyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (repository != null && vacationID != -1 && excursionRecyclerView != null) {
            loadAssociatedExcursions();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.vacationsave) {
            Vacations vacation = new Vacations(
                    editTitle.getText().toString(),
                    editHotel.getText().toString(),
                    editStartDate.getText().toString(),
                    editEndDate.getText().toString()
            );

            if (vacationID == -1) {
                repository.insert(vacation);
            } else {
                vacation.setVacationID(vacationID);
                repository.update(vacation);
            }

            finish();
            return true;
        }

        if (item.getItemId() == R.id.vacationdelete) {

            if (vacationID == -1) {
                finish();
                return true;
            }

            if (!repository.getAssociatedExcursions(vacationID).isEmpty()) {
                Toast.makeText(
                        VacationDetails.this,
                        "Cannot delete vacation with associated excursions.",
                        Toast.LENGTH_LONG
                ).show();
                return true;
            }

            Vacations vacation = new Vacations(
                    editTitle.getText().toString(),
                    editHotel.getText().toString(),
                    editStartDate.getText().toString(),
                    editEndDate.getText().toString()
            );

            vacation.setVacationID(vacationID);
            repository.delete(vacation);
            finish();
            return true;
        }

        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }

        return true;
    }
}