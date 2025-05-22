package com.example.universe.ui.exam_schedule;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExamScheduleViewModel extends ViewModel {
    private final MutableLiveData<List<Exam>> examList = new MutableLiveData<>(new ArrayList<>());

    public LiveData<List<Exam>> getExamList() {
        return examList;
    }

    public void addExam(Exam exam) {
        List<Exam> currentList = new ArrayList<>(examList.getValue());
        currentList.add(exam);
        Collections.sort(currentList); // Tarihe göre sırala
        examList.setValue(currentList);
    }
}
