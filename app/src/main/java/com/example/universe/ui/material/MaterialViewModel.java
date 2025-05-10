package com.example.universe.ui.material;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;
public class MaterialViewModel extends ViewModel {

    private final MutableLiveData<List<MaterialItem>> materialList = new MutableLiveData<>();
    private final List<MaterialItem> allItems = new ArrayList<>();
    private final DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("materials");

    public LiveData<List<MaterialItem>> getMaterialList() {
        return materialList;
    }

    public void loadMaterials(String categoryKey) {
        dbRef.child(categoryKey).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                allItems.clear();
                for (DataSnapshot snap : snapshot.getChildren()) {
                    MaterialItem item = snap.getValue(MaterialItem.class);
                    allItems.add(item);
                }
                materialList.setValue(allItems);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Hata yönetimi
            }
        });
    }

    // Filtreleme işlemi
    public void filterMaterials(String query) {
        List<MaterialItem> filtered = new ArrayList<>();
        for (MaterialItem item : allItems) {
            if (item.getTitle().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(item);
            }
        }
        materialList.setValue(filtered);
    }

    // Seçilen filtre ile verileri filtreleme
    public void filterMaterialsByOption(String filterKey) {
        List<MaterialItem> filtered = new ArrayList<>();
        // Burada filtreleme için filtre anahtarına göre işlemler yapılacak
        // Örneğin, "filter_option_1" seçildiğinde, sadece belirli bir kriteri karşılayan veriler alınır.
        // Örnek olarak sadece type'a göre filtreleme yapıyoruz:
        for (MaterialItem item : allItems) {
            if (item.getType().equals(filterKey)) {
                filtered.add(item);
            }
        }
        materialList.setValue(filtered);
    }
}
