package com.example.d308smith.UI;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import Entities.Excursions;
import Repository.Repository;

public class ExcursionDetails extends AppCompatActivity {

    private Repository repository;
    private EditText editExcursionTitle;
    private EditText editExcursionDate;

    private int vacationID;
    private int excursionID;

    private String vacationStartDate;
    private String vacationEndDate;

    private final SimpleDateFormat sdf =
            new SimpleDateFormat("MM/dd/yyyy", Locale.US);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_excursion_details2);

        repository = new Repository(getApplication());

        editExcursionTitle = findViewById(R.id.editExcursionTitle);
        editExcursionDate = findViewById(R.id.editExcursionDate);

        sdf.setLenient(false);

        vacationID = getIntent().getIntExtra("vacationID", -1);
        excursionID = getIntent().getIntExtra("excursionID", -1);

        vacationStartDate = getIntent().getStringExtra("vacationStartDate");
        vacationEndDate = getIntent().getStringExtra("vacationEndDate");

        String title = getIntent().getStringExtra("title");
        String date = getIntent().getStringExtra("date");

        if (title != null) {
            editExcursionTitle.setText(title);
        }

        if (date != null) {
            editExcursionDate.setText(date);
        }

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

    // excursion save--delete--alert menu
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.excursionsave) {
            saveExcursion();
            return true;
        }

        if (item.getItemId() == R.id.excursiondelete) {
            deleteExcursion();
            return true;
        }

        if (item.getItemId() == R.id.excursionalert) {
            setExcursionAlert();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void saveExcursion() {
        String title = editExcursionTitle.getText().toString().trim();
        String date = editExcursionDate.getText().toString().trim();

        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Please enter an excursion title and date", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidDate(date)) {
            Toast.makeText(this, "Date must be formatted as MM/dd/yyyy", Toast.LENGTH_LONG).show();
            return;
        }

        if (!isDateDuringVacation(date)) {
            Toast.makeText(this, "Excursion date must be during the vacation", Toast.LENGTH_LONG).show();
            return;
        }

        Excursions excursion = new Excursions(title, date, vacationID);

        if (excursionID == -1) {
            repository.insert(excursion);
            Toast.makeText(this, "Excursion saved", Toast.LENGTH_SHORT).show();
        } else {
            excursion.setExcursionID(excursionID);
            repository.update(excursion);
            Toast.makeText(this, "Excursion updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }

    private void deleteExcursion() {
        if (excursionID == -1) {
            Toast.makeText(this, "No saved excursion to delete", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Excursions excursion = new Excursions(
                editExcursionTitle.getText().toString(),
                editExcursionDate.getText().toString(),
                vacationID
        );

        excursion.setExcursionID(excursionID);

        repository.delete(excursion);

        Toast.makeText(this, "Excursion deleted", Toast.LENGTH_SHORT).show();
        finish();
    }

    private boolean isValidDate(String date) {
        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    private boolean isDateDuringVacation(String excursionDate) {
        try {
            if (vacationStartDate == null || vacationEndDate == null) {
                return false;
            }

            Date excursion = sdf.parse(excursionDate);
            Date start = sdf.parse(vacationStartDate);
            Date end = sdf.parse(vacationEndDate);

            return !excursion.before(start) && !excursion.after(end);

        } catch (ParseException e) {
            return false;
        }
    }

    private void setExcursionAlert() {
        String title = editExcursionTitle.getText().toString().trim();
        String date = editExcursionDate.getText().toString().trim();

        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Enter excursion title and date first", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidDate(date)) {
            Toast.makeText(this, "Date must be formatted as MM/dd/yyyy", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            Date excursionDate = sdf.parse(date);

            Intent intent = new Intent(this, MyReceiver.class);
            intent.putExtra("key", "Excursion today: " + title);

            PendingIntent sender = PendingIntent.getBroadcast(
                    this,
                    excursionID == -1 ? vacationID : excursionID,
                    intent,
                    PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(Context.ALARM_SERVICE);

            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    excursionDate.getTime(),
                    sender
            );

            Toast.makeText(this, "Excursion alert set", Toast.LENGTH_SHORT).show();

        } catch (ParseException e) {
            Toast.makeText(this, "Could not set alert", Toast.LENGTH_SHORT).show();
        }
    }
}