package com.example.d308smith.UI;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308smith.R;

import java.util.List;

import Entities.Excursions;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {

    private final Context context;
    private final List<Excursions> excursions;

    private final String vacationStartDate;
    private final String vacationEndDate;

    public ExcursionAdapter(Context context,
                            List<Excursions> excursions,
                            String vacationStartDate,
                            String vacationEndDate) {
        this.context = context;
        this.excursions = excursions;
        this.vacationStartDate = vacationStartDate;
        this.vacationEndDate = vacationEndDate;
    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.excursion_list_item, parent, false);

        return new ExcursionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {
        Excursions current = excursions.get(position);

        holder.excursionItemText.setText(
                current.getExcursionTitle()+ "\n" + current.getExcursionDate()
        );

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ExcursionDetails.class);

            intent.putExtra("excursionID", current.getExcursionID());
            intent.putExtra("title", current.getExcursionTitle());
            intent.putExtra("date", current.getExcursionDate());
            intent.putExtra("vacationID", current.getVacationID());

            intent.putExtra("vacationStartDate", vacationStartDate);
            intent.putExtra("vacationEndDate", vacationEndDate);

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return excursions.size();
    }

    public static class ExcursionViewHolder extends RecyclerView.ViewHolder {

        TextView excursionItemText;

        public ExcursionViewHolder(@NonNull View itemView) {
            super(itemView);
            excursionItemText = itemView.findViewById(R.id.excursionItemText);
        }
    }
}