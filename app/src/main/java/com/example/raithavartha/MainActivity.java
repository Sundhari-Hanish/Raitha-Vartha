package com.example.raithavartha;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.raithavartha.fragments.ExpertFragment;
import com.example.raithavartha.fragments.NewsFragment;
import com.example.raithavartha.fragments.SuccessFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(
                getResources().getColor(
                        R.color.bg
                )
        );        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);

        loadFragment(new NewsFragment());

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment fragment;

            if(item.getItemId() == R.id.nav_news) {

                fragment = new NewsFragment();

            } else if(item.getItemId() == R.id.nav_success) {

                fragment = new SuccessFragment();

            } else {

                fragment = new ExpertFragment();
            }

            loadFragment(fragment);

            return true;
        });
    }

    void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameContainer, fragment)
                .commit();
    }
}