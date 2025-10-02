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

import java.util.ArrayList;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.ViewHolder> {

    private List<Course> courses = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Course course = courses.get(position);

        holder.name.setText(course.getName());
        holder.instructor.setText(course.getInstructor());
        holder.institution.setText(course.getInstitution());
        holder.description.setText(course.getDescription());
        holder.grade.setText(course.getGrade());
        holder.assignments.setText(course.getAssignments() + " pending assignment" +
                (course.getAssignments() != 1 ? "s" : ""));
        holder.progressBar.setProgress(course.getProgress());
        holder.progressLabel.setText(course.getProgress() + "% Complete");
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    public void updateData(List<Course> newCourses) {
        this.courses = newCourses;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, instructor, institution, description, grade, assignments, progressLabel;
        ProgressBar progressBar;

        ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.course_name);
            instructor = itemView.findViewById(R.id.course_instructor);
            institution = itemView.findViewById(R.id.course_institution);
            description = itemView.findViewById(R.id.course_description);
            grade = itemView.findViewById(R.id.course_grade);
            assignments = itemView.findViewById(R.id.course_assignments);
            progressBar = itemView.findViewById(R.id.course_progress_bar);
            progressLabel = itemView.findViewById(R.id.course_progress_label);
        }
    }
}