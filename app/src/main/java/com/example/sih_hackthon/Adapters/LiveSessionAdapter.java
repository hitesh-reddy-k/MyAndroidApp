package com.example.sih_hackthon.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sih_hackthon.Models.Livesession;
import com.example.sih_hackthon.R;

import java.util.ArrayList;
import java.util.List;

public class LiveSessionAdapter extends RecyclerView.Adapter<LiveSessionAdapter.ViewHolder> {

    private List<Livesession> sessions = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_live_session, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Livesession session = sessions.get(position);

        holder.title.setText(session.getTitle());
        holder.instructor.setText(session.getInstructor());
        holder.time.setText(session.getDate() + " • " + session.getTime());

        holder.joinButton.setOnClickListener(v -> {
            // Handle join session
        });
    }

    @Override
    public int getItemCount() {
        return sessions.size();
    }

    public void updateData(List<Livesession> newSessions) {
        this.sessions = newSessions;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, instructor, time;
        Button joinButton;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.session_title);
            instructor = itemView.findViewById(R.id.session_instructor);
            time = itemView.findViewById(R.id.session_time);
            joinButton = itemView.findViewById(R.id.join_session_btn);
        }
    }
}