package com.example.sih_hackthon.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.sih_hackthon.Adapters.CourseAdapter;
import com.example.sih_hackthon.Models.Course;
import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Data.DataManager;

import java.util.List;


public class CoursesFragment extends Fragment {

    private RecyclerView coursesRecycler;
    private CourseAdapter courseAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_courses, container, false);

        coursesRecycler = view.findViewById(R.id.courses_recycler);
        setupRecyclerView();
        loadCourses();

        return view;
    }

    private void setupRecyclerView() {
        coursesRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        courseAdapter = new CourseAdapter();
        coursesRecycler.setAdapter(courseAdapter);
    }

    private void loadCourses() {
        List<Course> courses = DataManager.getInstance().getCourses();
        courseAdapter.updateData(courses);
    }
}