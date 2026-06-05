package com.example.d308smith.UI;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.d308smith.R;

import Entities.Excursions;
import Repository.Repository;

public class ExcursionDetails extends AppCompatActivity {

    private Repository repository;
    private EditText editExcursionTitle;
    private EditText editExcursionDate;

    private int vacationID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_excursion_details2);

        repository = new Repository(getApplication());

        editExcursionTitle = findViewById(R.id.editExcursionTitle);
        editExcursionDate = findViewById(R.id.editExcursionDate);

        vacationID = getIntent().getIntExtra("vacationID", -1);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_excursion_details, menu);
        return true;
    }
//excursion save--delete menu
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.excursionsave) {
            Excursions excursion = new Excursions(
                    editExcursionTitle.getText().toString(),
                    editExcursionDate.getText().toString(),
                    vacationID
            );

            repository.insert(excursion);
            finish();
            return true;
        }

        if (item.getItemId() == R.id.excursiondelete) {
            finish();
            return true;
        }

        return true;
    }
}