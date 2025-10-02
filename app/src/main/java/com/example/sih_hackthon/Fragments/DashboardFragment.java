package com.example.sih_hackthon.Fragments;



import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sih_hackthon.Adapters.CourseProgressAdapter;
import com.example.sih_hackthon.Adapters.DeadlineAdapter;
import com.example.sih_hackthon.MainActivity;
import com.example.sih_hackthon.Models.assignment;
import com.example.sih_hackthon.Models.Course;
import com.example.sih_hackthon.Data.DataManager;


import com.example.sih_hackthon.R;

import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private RecyclerView coursesProgressRecycler, deadlinesRecycler;
    private CourseProgressAdapter courseProgressAdapter;
    private DeadlineAdapter deadlineAdapter;
    private Button btnJoinLive, btnViewAssignments, btnAccessResources, btnAskDoubt;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        initViews(view);
        setupRecyclerViews();
        setupClickListeners();
        loadData();

        return view;
    }

    private void initViews(View view) {
        coursesProgressRecycler = view.findViewById(R.id.courses_progress_recycler);
        deadlinesRecycler = view.findViewById(R.id.deadlines_recycler);
        btnJoinLive = view.findViewById(R.id.btn_join_live);
        btnViewAssignments = view.findViewById(R.id.btn_view_assignments);
        btnAccessResources = view.findViewById(R.id.btn_access_resources);
        btnAskDoubt = view.findViewById(R.id.btn_ask_doubt);
    }

    private void setupRecyclerViews() {
        // Course Progress RecyclerView
        coursesProgressRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        courseProgressAdapter = new CourseProgressAdapter(new ArrayList<>());
        coursesProgressRecycler.setAdapter(courseProgressAdapter);

        // Deadlines RecyclerView
        deadlinesRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        deadlineAdapter = new DeadlineAdapter(new ArrayList<>());
        deadlinesRecycler.setAdapter(deadlineAdapter);
    }

    private void setupClickListeners() {
        btnJoinLive.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showToast("Joining live lecture...");
            }
        });

        btnViewAssignments.setOnClickListener(v -> {
            // Navigate to assignments fragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.content_frame, new AssignmentsFragment())
                        .commit();
            }
        });

        btnAccessResources.setOnClickListener(v -> {
            // Navigate to resources fragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.content_frame, new ResourcesFragment())
                        .commit();
            }
        });

        btnAskDoubt.setOnClickListener(v -> {
            // Show doubt dialog
            DoubtDialogFragment dialog = new DoubtDialogFragment();
            dialog.show(getParentFragmentManager(), "doubt_dialog");
        });
    }

    private void loadData() {
        // Load course progress data
        List<Course> courses = DataManager.getInstance().getCourses();
        courseProgressAdapter.updateData(courses);

        // Load upcoming deadlines
        List<assignment> pendingAssignments = DataManager.getInstance().getPendingAssignments();
        deadlineAdapter.updateData(pendingAssignments);
    }
}