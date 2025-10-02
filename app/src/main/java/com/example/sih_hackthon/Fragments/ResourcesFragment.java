package com.example.sih_hackthon.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sih_hackthon.MainActivity;
import com.example.sih_hackthon.R;

public class ResourcesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_resources, container, false);

        setupResourceButtons(view);

        return view;
    }

    private void setupResourceButtons(View view) {
        view.findViewById(R.id.btn_video_lectures).setOnClickListener(v -> {
            showToast("Opening video lectures...");
        });

        view.findViewById(R.id.btn_research_papers).setOnClickListener(v -> {
            showToast("Opening research papers...");
        });

        view.findViewById(R.id.btn_code_examples).setOnClickListener(v -> {
            showToast("Opening code examples...");
        });

        view.findViewById(R.id.btn_datasets).setOnClickListener(v -> {
            showToast("Opening datasets...");
        });
    }

    private void showToast(String message) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).showToast(message);
        }
    }
}
