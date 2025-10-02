package com.example.sih_hackthon;


import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.sih_hackthon.Fragments.*;
import com.example.sih_hackthon.Fragments.AssignmentsFragment;
import com.example.sih_hackthon.Fragments.CoursesFragment;
import com.example.sih_hackthon.Fragments.DashboardFragment;
import com.example.sih_hackthon.Fragments.DiscussionFragment;
import com.example.sih_hackthon.Fragments.LiveSessionsFragment;
import com.example.sih_hackthon.Fragments.ProfileFragment;
import com.example.sih_hackthon.Fragments.ResourcesFragment;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();

        // Setup drawer
        setupDrawer();

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(new DashboardFragment());
            navigationView.setCheckedItem(R.id.nav_dashboard);
        }
    }

    private void initViews() {
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
    }

    private void setupDrawer() {
        toggle = new ActionBarDrawerToggle(
                this, drawerLayout, R.string.open_drawer, R.string.close_drawer);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (toggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        String title = "";

        int itemId = item.getItemId();

        if (itemId == R.id.nav_dashboard) {
            fragment = new DashboardFragment();
            title = "Dashboard";
        } else if (itemId == R.id.nav_courses) {
            fragment = new CorsesFragment();
            title = "My Courses";
        } else if (itemId == R.id.nav_live_sessions) {
            fragment = new LiveSessionsFragment();
            title = "Live Sessions";
        } else if (itemId == R.id.nav_assignments) {
            fragment = new AssignmentsFragment();
            title = "Assignments";
        } else if (itemId == R.id.nav_resources) {
            fragment = new ResourcesFragment();
            title = "Resources";
        } else if (itemId == R.id.nav_discussion) {
            fragment = new DiscussionFragment();
            title = "Discussion";
        } else if (itemId == R.id.nav_analytics) {
            fragment = new AnalyticsFragment();
            title = "Analytics";
        } else if (itemId == R.id.nav_profile) {
            fragment = new ProfileFragment();
            title = "Profile";
        }

        if (fragment != null) {
            loadFragment(fragment);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(title);
            }
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.content_frame, fragment);
        transaction.commit();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    public void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}