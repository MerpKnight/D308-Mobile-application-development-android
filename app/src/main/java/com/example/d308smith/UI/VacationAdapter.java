package com.example.d308smith.UI;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308smith.R;

import Entities.Vacations;

public class VacationAdapter extends RecyclerView.Adapter<VacationAdapter.VacationViewHolder> {

    private List<Vacations> vacations;
    private final Context context;
    private final LayoutInflater inflater;

    public VacationAdapter(Context context) {
        inflater = LayoutInflater.from(context);
        this.context = context;
    }

    public class VacationViewHolder extends RecyclerView.ViewHolder {
        private final TextView vacationItemText;

        public VacationViewHolder(@NonNull View itemView) {
            super(itemView);
            vacationItemText = itemView.findViewById(R.id.vacationItemText);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                final Vacations current = vacations.get(position);

                Intent intent = new Intent(context, VacationDetails.class);
                intent.putExtra("vacationID", current.getVacationID());
                intent.putExtra("title", current.getTitle());
                intent.putExtra("hotel", current.getHotel());
                intent.putExtra("startDate", current.getStartDate());
                intent.putExtra("endDate", current.getEndDate());

                context.startActivity(intent);
            });
        }
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.vacation_list_item, parent, false);
        return new VacationViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull VacationViewHolder holder, int position) {
        if (vacations != null) {
            Vacations current = vacations.get(position);
            holder.vacationItemText.setText(current.getTitle() + "\n" + current.getHotel());
        } else {
            holder.vacationItemText.setText("No vacation title");
        }
    }

    @Override
    public int getItemCount() {
        if (vacations != null) {
            return vacations.size();
        }
        return 0;
    }

    public void setVacations(List<Vacations> vacations) {
        this.vacations = vacations;
        notifyDataSetChanged();
    }
}