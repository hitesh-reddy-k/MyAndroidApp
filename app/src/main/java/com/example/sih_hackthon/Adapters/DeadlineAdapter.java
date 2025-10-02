package com.example.sih_hackthon.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Models.Course;
import com.example.sih_hackthon.Models.assignment;

import java.util.List;

public class DeadlineAdapter extends RecyclerView.Adapter<DeadlineAdapter.ViewHolder> {

    private List<assignment> assignments;

    public DeadlineAdapter(List<assignment> assignments) {
        this.assignments = assignments;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_deadline, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        assignment assignment = assignments.get(position);

        holder.assignmentTitle.setText(assignment.getTitle());
        holder.assignmentCourse.setText(assignment.getCourse());
        holder.dueDate.setText("Due: " + formatDate(assignment.getDueDate()));
        holder.daysLeft.setText(calculateDaysLeft(assignment.getDueDate()));
    }

    @Override
    public int getItemCount() {
        return assignments.size();
    }

    public void updateData(List<assignment> newAssignments) {
        this.assignments = newAssignments;
        notifyDataSetChanged();
    }

    private String formatDate(String dateString) {
        // Simple date formatting - in production, use proper date formatting
        return dateString;
    }

    private String calculateDaysLeft(String dueDate) {
        // Simple calculation - in production, use proper date calculation
        return "3 days"; // Placeholder
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView assignmentTitle, assignmentCourse, dueDate, daysLeft;

        ViewHolder(View itemView) {
            super(itemView);
            assignmentTitle = itemView.findViewById(R.id.assignment_title);
            assignmentCourse = itemView.findViewById(R.id.assignment_course);
            dueDate = itemView.findViewById(R.id.due_date);
            daysLeft = itemView.findViewById(R.id.days_left);
        }
    }
}