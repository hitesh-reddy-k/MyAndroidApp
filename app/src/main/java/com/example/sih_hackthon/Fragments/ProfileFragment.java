package com.example.sih_hackthon.Fragments;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sih_hackthon.Models.Student;
import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Data.DataManager;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        loadStudentInfo(view);

        return view;
    }

    private void loadStudentInfo(View view) {
        Student student = DataManager.getInstance().getStudent();

        TextView studentName = view.findViewById(R.id.student_name);
        TextView rollNumber = view.findViewById(R.id.roll_number);
        TextView program = view.findViewById(R.id.program);
        TextView joinDate = view.findViewById(R.id.join_date);

        studentName.setText(student.getName());
        rollNumber.setText("Roll No: " + student.getRollNumber());
        program.setText("Program: " + student.getProgram());
        joinDate.setText("Joined: " + student.getJoinDate());
    }
}