package com.example.universe;

import android.app.Application;
import com.jakewharton.threetenabp.AndroidThreeTen;

public class UniVerse extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        AndroidThreeTen.init(this); // ThreeTenABP başlatılıyor
    }
}
