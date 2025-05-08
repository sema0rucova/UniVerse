package com.example.universe.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<String> todayDate = new MutableLiveData<>();

    public HomeViewModel() {
        updateDate();
    }

    public LiveData<String> getTodayDate() {
        return todayDate;
    }

    private void updateDate() {
        // Telefona göre tarih formatı ayarla
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault());
        String currentDate = sdf.format(new Date());
        todayDate.setValue(currentDate);
    }
}