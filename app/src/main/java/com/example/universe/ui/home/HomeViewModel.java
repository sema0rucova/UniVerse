package com.example.universe.ui.home;

import android.app.Application;
import android.content.res.AssetManager;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.universe.ui.menu.MenuItem;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HomeViewModel extends AndroidViewModel {

    private final MutableLiveData<String> todayDate = new MutableLiveData<>();
    private final MutableLiveData<List<MenuItem>> todayMeals = new MutableLiveData<>();
    private final MutableLiveData<Integer> totalCalories = new MutableLiveData<>();

    public HomeViewModel(@NonNull Application application) {
        super(application);
        updateDate();
        loadTodayMealsFromJson();
    }

    public LiveData<String> getTodayDate() {
        return todayDate;
    }

    public LiveData<List<MenuItem>> getTodayMeals() {
        return todayMeals;
    }

    public LiveData<Integer> getTotalCalories() {
        return totalCalories;
    }

    private void updateDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("d MMMM yyyy EEEE", new Locale("tr", "TR"));
        String currentDate = sdf.format(new Date());
        todayDate.setValue(currentDate);
    }

    private void loadTodayMealsFromJson() {
        try {
            AssetManager assetManager = getApplication().getAssets();
            InputStream is = assetManager.open("yemek_listesi.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();

            String jsonStr = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(jsonStr);

            String currentDate = todayDate.getValue();

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                if (obj.getString("tarih").equals(currentDate)) {
                    List<MenuItem> meals = new ArrayList<>();

                    meals.add(new MenuItem("Çorba: " + obj.getString("corba"), 0));
                    meals.add(new MenuItem("Ana Yemek: " + obj.getString("ana_yemek"), 0));
                    meals.add(new MenuItem("Alternatif: " + obj.getString("alternatif_yemek"), 0));
                    meals.add(new MenuItem("Yardımcı: " + obj.getString("yardimci_yemek"), 0));
                    meals.add(new MenuItem("Tatlı: " + obj.getString("tatli"), 0));

                    todayMeals.setValue(meals);

                    // JSON'daki kalori bilgisini totalCalories olarak ayarla
                    int kalori = obj.optInt("kalori", 0);
                    totalCalories.setValue(kalori);

                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            totalCalories.setValue(0);
            todayMeals.setValue(new ArrayList<>());
        }
    }
}
