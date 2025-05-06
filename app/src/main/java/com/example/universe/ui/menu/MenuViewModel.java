package com.example.universe.ui.menu;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.universe.ui.menu.HtmlMenuParser;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MenuViewModel extends ViewModel {

    private final MutableLiveData<List<MenuItem>> _menuItems = new MutableLiveData<>(new ArrayList<>());
    public LiveData<List<MenuItem>> getMealList() {
        return _menuItems;
    }

    private final MutableLiveData<Integer> _totalCalories = new MutableLiveData<>(0);
    public LiveData<Integer> getTotalCalories() {
        return _totalCalories;
    }

    private final MutableLiveData<String> _dateText = new MutableLiveData<>();
    public LiveData<String> getDateText() {
        return _dateText;
    }

    private LocalDate currentDate = LocalDate.now();
    private Context appContext;

    public void loadMenuForToday(Context context) {
        this.appContext = context.getApplicationContext(); // Uygulama context'i kaydedilir
        currentDate = LocalDate.now();
        loadMenuForDate(currentDate);
    }

    public void nextDay() {
        currentDate = currentDate.plusDays(1);
        loadMenuForDate(currentDate);
    }

    public void previousDay() {
        currentDate = currentDate.minusDays(1);
        loadMenuForDate(currentDate);
    }

    private void loadMenuForDate(LocalDate date) {
        _dateText.postValue(date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));

        new Thread(() -> {
            List<MenuItem> items = new ArrayList<>();

            if (appContext == null) return;

            String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
            List<String> yemekler = HtmlMenuParser.getYemekMenusu(appContext, formattedDate);

            for (String yemek : yemekler) {
                items.add(new MenuItem(yemek.trim(), 0)); // Kalori verisi bilinmiyor
            }

            _menuItems.postValue(items);

            int total = 0;
            for (MenuItem item : items) {
                total += item.getCalories();
            }
            _totalCalories.postValue(total);
        }).start();
    }
}
