package com.example.sih_hackthon.Adapters;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Models.assignment;

import java.util.ArrayList;
import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<com.example.sih_hackthon.Adapters.AssignmentAdapter.ViewHolder> {

    private List<assignment> assignments = new ArrayList<>();

    @NonNull
    @Override
    public com.example.sih_hackthon.Adapters.AssignmentAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_assignment, parent, false);
        return new com.example.sih_hackthon.Adapters.AssignmentAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull com.example.sih_hackthon.Adapters.AssignmentAdapter.ViewHolder holder, int position) {
        assignment assignment = assignments.get(position);

        holder.title.setText(assignment.getTitle());
        holder.course.setText(assignment.getCourse());
        holder.dueDate.setText("Due: " + assignment.getDueDate());
        holder.type.setText(assignment.getType());

        if (assignment.getGrade() != null) {
            holder.points.setText("Grade: " + assignment.getGrade());
        } else {
            holder.points.setText(assignment.getPoints() + " points");
        }
    }

    @Override
    public int getItemCount() {
        return assignments.size();
    }

    public void updateData(List<assignment> newAssignments) {
        this.assignments = newAssignments;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, course, dueDate, type, points;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.assignment_title);
            course = itemView.findViewById(R.id.assignment_course);
            dueDate = itemView.findViewById(R.id.assignment_due_date);
            type = itemView.findViewById(R.id.assignment_type);
            points = itemView.findViewById(R.id.assignment_points);
        }
    }
}

