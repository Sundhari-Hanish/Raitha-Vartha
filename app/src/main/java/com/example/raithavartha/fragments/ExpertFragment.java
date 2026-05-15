package com.example.raithavartha.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.raithavartha.R;
import com.example.raithavartha.adapter.ExpertAdapter;
import com.example.raithavartha.model.ExpertItem;

import java.util.ArrayList;
import java.util.List;

public class ExpertFragment extends Fragment {

    RecyclerView recyclerExpert;

    List<ExpertItem> expertList =
            new ArrayList<>();

    ExpertAdapter adapter;

    public ExpertFragment() {

    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState
    ) {

        View view = inflater.inflate(
                R.layout.fragment_expert,
                container,
                false
        );

        recyclerExpert =
                view.findViewById(
                        R.id.recyclerExpert
                );

        recyclerExpert.setLayoutManager(
                new LinearLayoutManager(
                        getContext()
                )
        );

        adapter = new ExpertAdapter(
                expertList
        );

        recyclerExpert.setAdapter(adapter);

        loadExpertData();

        return view;
    }

    private void loadExpertData() {

        expertList.add(
                new ExpertItem(
                        "Best fertilizer for paddy?",
                        "Use nitrogen-rich fertilizer during early growth stage.",
                        "Paddy",
                        "Karnataka"
                )
        );

        expertList.add(
                new ExpertItem(
                        "How often should cotton be irrigated?",
                        "Cotton should be irrigated every 7-10 days depending on soil moisture.",
                        "Cotton",
                        "Maharashtra"
                )
        );

        expertList.add(
                new ExpertItem(
                        "How to improve soil fertility?",
                        "Use compost, crop rotation and organic manure regularly.",
                        "Agriculture",
                        "Tamil Nadu"
                )
        );

        expertList.add(
                new ExpertItem(
                        "Best season for sugarcane planting?",
                        "Spring season is generally ideal for sugarcane cultivation.",
                        "Sugarcane",
                        "Uttar Pradesh"
                )
        );

        adapter.notifyDataSetChanged();
    }
}
