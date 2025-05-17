package com.example.universe.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.RatingBar;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.universe.R;
import com.example.universe.ui.BaseFragment;
import com.example.universe.ui.menu.MenuAdapter;

public class HomeFragment extends BaseFragment {

    private HomeViewModel homeViewModel;
    private MenuAdapter menuAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView dateTextView = view.findViewById(R.id.text_today_date);
        TextView totalCaloriesText = view.findViewById(R.id.text_total_calories);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_meals);
        RatingBar ratingBar = view.findViewById(R.id.ratingBar_menu);

        menuAdapter = new MenuAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });

        recyclerView.setAdapter(menuAdapter);

        homeViewModel = new ViewModelProvider(this,
                ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().getApplication()))
                .get(HomeViewModel.class);

        homeViewModel.getTodayDate().observe(getViewLifecycleOwner(), dateTextView::setText);

        homeViewModel.getTodayMeals().observe(getViewLifecycleOwner(), meals -> {
            menuAdapter.setItems(meals);
        });

        homeViewModel.getTotalCalories().observe(getViewLifecycleOwner(), kcal -> {
            totalCaloriesText.setText("Toplam: " + kcal + " kcal");
        });

        return view;
    }
}
