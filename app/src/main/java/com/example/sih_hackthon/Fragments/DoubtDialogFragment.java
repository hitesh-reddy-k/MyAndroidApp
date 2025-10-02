package com.example.sih_hackthon.Fragments;


import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.example.sih_hackthon.MainActivity;
import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Data.DataManager;
import com.example.sih_hackthon.Models.Course;

import java.util.ArrayList;
import java.util.List;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.example.sih_hackthon.MainActivity;
import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Data.DataManager;
import com.example.sih_hackthon.Models.Course;

import java.util.ArrayList;
import java.util.List;

public class DoubtDialogFragment extends DialogFragment {

    private Spinner courseSpinner;
    private EditText titleEdit, descriptionEdit;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_ask_doubt, null);

        initViews(view);
        setupCourseSpinner();

        builder.setView(view)
                .setTitle("Ask a Doubt")
                .setPositiveButton("Submit", null)
                .setNegativeButton("Cancel", (dialog, which) -> dismiss());

        AlertDialog dialog = builder.create();

        dialog.setOnShowListener(dialogInterface -> {
            Button positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            positiveButton.setOnClickListener(v -> {
                if (validateAndSubmit()) {
                    dismiss();
                }
            });
        });

        return dialog;
    }

    private void initViews(View view) {
        courseSpinner = view.findViewById(R.id.course_spinner);
        titleEdit = view.findViewById(R.id.doubt_title);
        descriptionEdit = view.findViewById(R.id.doubt_description);
    }

    private void setupCourseSpinner() {
        List<Course> courses = DataManager.getInstance().getCourses();
        List<String> courseNames = new ArrayList<>();
        courseNames.add("Select Course");

        for (Course course : courses) {
            courseNames.add(course.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                courseNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        courseSpinner.setAdapter(adapter);
    }

    private boolean validateAndSubmit() {
        if (courseSpinner.getSelectedItemPosition() == 0) {
            showToast("Please select a course");
            return false;
        }

        String title = titleEdit.getText().toString().trim();
        if (title.isEmpty()) {
            titleEdit.setError("Please enter a title");
            return false;
        }

        String description = descriptionEdit.getText().toString().trim();
        if (description.isEmpty()) {
            descriptionEdit.setError("Please enter a description");
            return false;
        }

        String courseName = courseSpinner.getSelectedItem().toString();
        showToast("Doubt submitted for " + courseName);
        return true;
    }

    private void showToast(String message) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).showToast(message);
        }
    }
}