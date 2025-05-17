package com.example.universe.ui.course_schedule;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.universe.databinding.FragmentCourseScheduleBinding;
import com.example.universe.ui.BaseFragment;

public class CourseScheduleFragment extends BaseFragment {

    private FragmentCourseScheduleBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        CourseScheduleViewModel courseScheduleViewModel =
                new ViewModelProvider(this).get(CourseScheduleViewModel.class);

        binding = FragmentCourseScheduleBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textCourseSchedule;
        courseScheduleViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}