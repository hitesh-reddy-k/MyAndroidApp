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

import java.util.List;

public class CourseProgressAdapter extends RecyclerView.Adapter<CourseProgressAdapter.ViewHolder> {

    private List<Course> courses;

    public CourseProgressAdapter(List<Course> courses) {
        this.courses = courses;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course_progress, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Course course = courses.get(position);

        holder.courseName.setText(course.getName());
        holder.courseInstructor.setText(course.getInstructor() + " - " + course.getInstitution());
        holder.nextLecture.setText("Next: " + course.getNextLecture());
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
        TextView courseName, courseInstructor, nextLecture, progressLabel;
        ProgressBar progressBar;

        ViewHolder(View itemView) {
            super(itemView);
            courseName = itemView.findViewById(R.id.course_name);
            courseInstructor = itemView.findViewById(R.id.course_instructor);
            nextLecture = itemView.findViewById(R.id.next_lecture);
            progressBar = itemView.findViewById(R.id.progress_bar);
            progressLabel = itemView.findViewById(R.id.progress_label);
        }
    }
}