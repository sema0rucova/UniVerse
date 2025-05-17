package com.example.universe.ui.exam_schedule;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.universe.databinding.FragmentExamScheduleBinding;
import com.example.universe.ui.BaseFragment;

public class ExamScheduleFragment extends BaseFragment {

    private FragmentExamScheduleBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ExamScheduleViewModel examScheduleViewModel =
                new ViewModelProvider(this).get(ExamScheduleViewModel.class);

        binding = FragmentExamScheduleBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textExamSchedule;
        examScheduleViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}