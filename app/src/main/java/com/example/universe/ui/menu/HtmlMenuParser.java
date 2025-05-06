package com.example.universe.ui.menu;

import android.content.Context;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class HtmlMenuParser {

    public static List<String> getYemekMenusu(Context context, String arananTarih) {
        List<String> yemekListesi = new ArrayList<>();

        try {
            InputStream inputStream = context.getAssets().open("YemekListesi.html");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder htmlBuilder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                htmlBuilder.append(line);
            }

            String html = htmlBuilder.toString();
            Document doc = Jsoup.parse(html);
            Elements tumGunler = doc.select("div.yemek_listesi");

            for (Element gun : tumGunler) {
                Element tarihElement = gun.selectFirst("div.tarih");
                if (tarihElement != null && tarihElement.text().contains(arananTarih)) {
                    Elements yemekler = gun.select("ul.yemekler li");
                    for (Element yemek : yemekler) {
                        yemekListesi.add(yemek.text());
                    }
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return yemekListesi;
    }
}
