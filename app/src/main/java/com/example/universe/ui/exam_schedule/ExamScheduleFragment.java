// com/example/universe/ui/exam_schedule/ExamScheduleFragment.java
package com.example.universe.ui.exam_schedule;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.universe.databinding.FragmentExamScheduleBinding;
import com.example.universe.ui.exam_schedule.Exam;

public class ExamScheduleFragment extends Fragment {

    private FragmentExamScheduleBinding binding;
    private ExamAdapter adapter;
    private ExamScheduleViewModel viewModel;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(ExamScheduleViewModel.class);
        binding = FragmentExamScheduleBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        adapter = new ExamAdapter(viewModel.getExamList().getValue());
        binding.recyclerExamSchedule.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerExamSchedule.setAdapter(adapter);

        viewModel.getExamList().observe(getViewLifecycleOwner(), exams -> adapter.updateList(exams));

        binding.fabAddSchedule.setOnClickListener(v -> showAddExamDialog());

        return root;
    }

    private void showAddExamDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Sınav Ekle");

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);

        final EditText inputName = new EditText(getContext());
        inputName.setHint("Sınav Adı");
        layout.addView(inputName);

        final EditText inputDate = new EditText(getContext());
        inputDate.setHint("Tarih (YYYY-MM-DD)");
        inputDate.setInputType(InputType.TYPE_CLASS_DATETIME);
        layout.addView(inputDate);

        builder.setView(layout);

        builder.setPositiveButton("Ekle", (dialog, which) -> {
            String name = inputName.getText().toString();
            String date = inputDate.getText().toString();
            if (!name.isEmpty() && !date.isEmpty()) {
                viewModel.addExam(new Exam(name, date));
            }
        });

        builder.setNegativeButton("İptal", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
