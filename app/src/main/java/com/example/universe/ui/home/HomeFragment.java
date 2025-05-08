package com.example.universe.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.universe.R;
import com.example.universe.ui.home.HomeViewModel;

public class HomeFragment extends Fragment {

    private HomeViewModel homeViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView dateTextView = view.findViewById(R.id.text_today_date);

        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        homeViewModel.getTodayDate().observe(getViewLifecycleOwner(), dateTextView::setText);

        return view;
    }
}
