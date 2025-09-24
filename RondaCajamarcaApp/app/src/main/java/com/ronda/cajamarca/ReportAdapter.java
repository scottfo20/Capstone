package com.ronda.cajamarca;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import java.util.List;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ReportViewHolder> {

    private List<Report> reportList;

    public ReportAdapter(List<Report> reportList) {
        this.reportList = reportList;
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_report, parent, false);
        return new ReportViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        Report report = reportList.get(position);
        holder.textViewTitle.setText(report.getTitle());
        holder.textViewDescription.setText(report.getDescription());

        // Cargar imagen con Glide
        if (report.getImageUrl() != null && !report.getImageUrl().isEmpty()) {
            Glide.with(holder.imageViewReport.getContext())
                    .load(report.getImageUrl())
                    .into(holder.imageViewReport);
        } else {
            // Ocultar ImageView si no hay imagen
            holder.imageViewReport.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return reportList.size();
    }

    static class ReportViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewReport;
        TextView textViewTitle;
        TextView textViewDescription;

        public ReportViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewReport = itemView.findViewById(R.id.imageViewReport);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewDescription = itemView.findViewById(R.id.textViewDescription);
        }
    }
}