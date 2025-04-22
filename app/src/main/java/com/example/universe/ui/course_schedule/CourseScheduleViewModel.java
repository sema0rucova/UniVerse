package com.example.universe.ui.course_schedule;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CourseScheduleViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public CourseScheduleViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Ders Programı sayfası");
    }

    public LiveData<String> getText() {
        return mText;
    }
}