package com.example.universe.ui.exam_schedule;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ExamScheduleViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ExamScheduleViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Sınav Takvimi sayfası");
    }

    public LiveData<String> getText() {
        return mText;
    }
}