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

import com.example.sih_hackthon.Adapters.LiveSessionAdapter;
import com.example.sih_hackthon.Models.Livesession;
import com.example.sih_hackthon.R;
import com.example.sih_hackthon.Data.DataManager;

import java.util.List;

public class LiveSessionsFragment extends Fragment {

    private RecyclerView sessionsRecycler;
    private LiveSessionAdapter sessionAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_live_sessions, container, false);

        sessionsRecycler = view.findViewById(R.id.sessions_recycler);
        setupRecyclerView();
        loadSessions();

        return view;
    }

    private void setupRecyclerView() {
        sessionsRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        sessionAdapter = new LiveSessionAdapter();
        sessionsRecycler.setAdapter(sessionAdapter);
    }

    private void loadSessions() {
        List<Livesession> sessions = DataManager.getInstance().getUpcomingSessions();
        sessionAdapter.updateData(sessions);
    }
}