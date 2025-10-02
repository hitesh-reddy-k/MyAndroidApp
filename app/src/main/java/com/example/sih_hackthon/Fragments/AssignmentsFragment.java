package com.example.sih_hackthon.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;



import com.example.sih_hackthon.Adapters.*;
import com.example.sih_hackthon.R;

import com.example.sih_hackthon.Data.DataManager;
import com.example.sih_hackthon.Models.assignment;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class AssignmentsFragment extends Fragment {

    private TabLayout tabLayout;
    private RecyclerView assignmentsRecycler;
    private AssignmentAdapter assignmentAdapter;
    private String currentTab = "pending";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_assignments, container, false);

        initViews(view);
        setupTabs();
        setupRecyclerView();
        loadAssignments();

        return view;
    }

    private void initViews(View view) {
        tabLayout = view.findViewById(R.id.tab_layout);
        assignmentsRecycler = view.findViewById(R.id.assignments_recycler);
    }

    private void setupTabs() {
        tabLayout.addTab(tabLayout.newTab().setText("Pending"));
        tabLayout.addTab(tabLayout.newTab().setText("Submitted"));
        tabLayout.addTab(tabLayout.newTab().setText("Graded"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        currentTab = "pending";
                        break;
                    case 1:
                        currentTab = "submitted";
                        break;
                    case 2:
                        currentTab = "graded";
                        break;
                }
                loadAssignments();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupRecyclerView() {
        assignmentsRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        assignmentAdapter = new AssignmentAdapter();
        assignmentsRecycler.setAdapter(assignmentAdapter);
    }

    private void loadAssignments() {
        List<assignment> assignments;
        DataManager dataManager = DataManager.getInstance();

        switch (currentTab) {
            case "pending":
                assignments = dataManager.getPendingAssignments();
                break;
            case "submitted":
                assignments = dataManager.getSubmittedAssignments();
                break;
            case "graded":
                assignments = dataManager.getGradedAssignments();
                break;
            default:
                assignments = dataManager.getPendingAssignments();
                break;
        }

        assignmentAdapter.updateData(assignments);
    }
}


