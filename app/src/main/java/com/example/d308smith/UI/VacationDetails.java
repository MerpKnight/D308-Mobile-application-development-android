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

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VacationDetails extends AppCompatActivity {

    private Repository repository;

    private EditText editTitle;
    private EditText editHotel;
    private EditText editStartDate;
    private EditText editEndDate;

    private int vacationID;
    private RecyclerView excursionRecyclerView ;
    private final SimpleDateFormat sdf =
            new SimpleDateFormat("MM/dd/yyyy", Locale.US);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vacation_details);

        sdf.setLenient(false);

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
            //added for continuity
            if (vacationID == -1) {
                Toast.makeText(this, "Please save the vacation before adding excursions", Toast.LENGTH_LONG).show();
                return;
            }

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
        if (item.getItemId() == R.id.vacationstartalert) {
            setVacationAlert("start");
            return true;
        }

        if (item.getItemId() == R.id.vacationendalert) {
            setVacationAlert("end");
            return true;
        }

        if (item.getItemId() == R.id.vacationshare) {
            shareVacationDetails();
            return true;
        }

        if (item.getItemId() == R.id.vacationsave) {

            String title = editTitle.getText().toString().trim();
            String hotel = editHotel.getText().toString().trim();
            String startDate = editStartDate.getText().toString().trim();
            String endDate = editEndDate.getText().toString().trim();

            if (title.isEmpty() || hotel.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
                Toast.makeText(this, "Please complete all vacation fields", Toast.LENGTH_SHORT).show();
                return true;
            }

            if (!isValidDate(startDate) || !isValidDate(endDate)) {
                Toast.makeText(this, "Dates must be formatted as MM/DD/YYYY", Toast.LENGTH_LONG).show();
                return true;
            }

            if (!isEndDateAfterStartDate(startDate, endDate)) {
                Toast.makeText(this, "Vacation end date must be after start date", Toast.LENGTH_LONG).show();
                return true;
            }

            Vacations vacation = new Vacations(title, hotel, startDate, endDate);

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
    private boolean isValidDate(String date) {

        // stricter formatting
        //was passing 6/2/26 as valid
        if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return false;
        }

        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    private boolean isEndDateAfterStartDate(String startDate, String endDate) {
        try {
            Date start = sdf.parse(startDate);
            Date end = sdf.parse(endDate);

            return end.after(start);

        } catch (ParseException e) {
            return false;
        }
    }

    private void setVacationAlert(String alertType) {

        if (vacationID == -1) {
            Toast.makeText(this, "Please save the vacation before setting an alert", Toast.LENGTH_LONG).show();
            return;
        }

        String title = editTitle.getText().toString().trim();
        String date;

        if (alertType.equals("start")) {
            date = editStartDate.getText().toString().trim();
        } else {
            date = editEndDate.getText().toString().trim();
        }

        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Enter vacation title and date first", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidDate(date)) {
            Toast.makeText(this, "Date must be formatted as MM/DD/YYYY", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            Date alertDate = sdf.parse(date);

            Intent intent = new Intent(this, MyReceiver.class);

            if (alertType.equals("start")) {
                intent.putExtra("key", "Vacation starting today: " + title);
            } else {
                intent.putExtra("key", "Vacation ending today: " + title);
            }

            int requestCode;

            if (alertType.equals("start")) {
                requestCode = vacationID + 1000;
            } else {
                requestCode = vacationID + 2000;
            }

            PendingIntent sender = PendingIntent.getBroadcast(
                    this,
                    requestCode,
                    intent,
                    PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(Context.ALARM_SERVICE);

            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    alertDate.getTime(),
                    sender
            );

            Toast.makeText(this, "Vacation " + alertType + " alert set", Toast.LENGTH_SHORT).show();

        } catch (ParseException e) {
            Toast.makeText(this, "Could not set vacation alert", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareVacationDetails() {
        String title = editTitle.getText().toString().trim();
        String hotel = editHotel.getText().toString().trim();
        String startDate = editStartDate.getText().toString().trim();
        String endDate = editEndDate.getText().toString().trim();

        String shareText =
                "Vacation Details\n\n" +
                        "Title: " + title + "\n" +
                        "Hotel: " + hotel + "\n" +
                        "Start Date: " + startDate + "\n" +
                        "End Date: " + endDate;

        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        sendIntent.setType("text/plain");

        Intent shareIntent = Intent.createChooser(sendIntent, "Share vacation details");
        startActivity(shareIntent);
    }
}