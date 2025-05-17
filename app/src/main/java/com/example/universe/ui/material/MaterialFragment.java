package com.example.universe.ui.material;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.example.universe.R;
import com.example.universe.ui.BaseFragment;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MaterialFragment extends BaseFragment {

    private FloatingActionButton fabMain, fab1, fab2, fab3;
    private boolean isFabOpen = false;
    private MaterialViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Layout'u bağla
        return inflater.inflate(R.layout.fragment_material, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ViewModel bağlanıyor
        viewModel = new ViewModelProvider(this).get(MaterialViewModel.class);

        // FAB'ları bağla
        fabMain = view.findViewById(R.id.fab_main);
        fab1 = view.findViewById(R.id.fab_option1);
        fab2 = view.findViewById(R.id.fab_option2);
        fab3 = view.findViewById(R.id.fab_option3);

        // FAB ana buton tıklama olayı
        fabMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isFabOpen) {
                    showFabs();
                } else {
                    hideFabs();
                }
                isFabOpen = !isFabOpen;
            }
        });

        // FAB tıklamaları devre dışı bırakıldı (hiçbir şey yapmıyorlar)
        fab1.setOnClickListener(v -> {});
        fab2.setOnClickListener(v -> {});
        fab3.setOnClickListener(v -> {});

        // Normal butonlar için geçişler
        Button button1 = view.findViewById(R.id.lecture_notes);
        Button button2 = view.findViewById(R.id.links);
        Button button3 = view.findViewById(R.id.exam_questions);

        // Buton tıklama olayları
        button1.setOnClickListener(v -> openMaterialListFragment("ders_notlari", null));
        button2.setOnClickListener(v -> openMaterialListFragment("youtube_linkleri", null));
        button3.setOnClickListener(v -> openMaterialListFragment("cikmis_sorular", null));

        // Fab'lar arasındaki filtre seçeneklerine göre işlem yapılabilir
        fab1.setOnClickListener(v -> openMaterialListFragment(null, "filter_option_1"));
        fab2.setOnClickListener(v -> openMaterialListFragment(null, "filter_option_2"));
        fab3.setOnClickListener(v -> openMaterialListFragment(null, "filter_option_3"));
    }

    // Yeni fragment'ı açan fonksiyon
    private void openMaterialListFragment(String categoryKey, String filterKey) {
        // Fragment oluşturuluyor
        MaterialListFragment materialListFragment = new MaterialListFragment();
        Bundle bundle = new Bundle();

        // Kategori ve filtre anahtarlarını bundle ile gönderiyoruz
        if (categoryKey != null) {
            bundle.putString("category_key", categoryKey);
        }
        if (filterKey != null) {
            bundle.putString("filter_key", filterKey);
        }

        materialListFragment.setArguments(bundle);

        // Fragment Transaction başlatılıyor
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, materialListFragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }

    // FAB butonlarının görünür hale gelmesini sağlayan animasyon
    private void showFabs() {
        fab1.setVisibility(View.VISIBLE);
        fab2.setVisibility(View.VISIBLE);
        fab3.setVisibility(View.VISIBLE);

        fab1.animate().translationY(-150).alpha(1f).setDuration(200).start();
        fab2.animate().translationY(-300).alpha(1f).setDuration(200).start();
        fab3.animate().translationY(-450).alpha(1f).setDuration(200).start();
    }

    // FAB butonlarının gizlenmesini sağlayan animasyon
    private void hideFabs() {
        fab1.animate().translationY(0).alpha(0f).setDuration(200).withEndAction(() -> fab1.setVisibility(View.GONE)).start();
        fab2.animate().translationY(0).alpha(0f).setDuration(200).withEndAction(() -> fab2.setVisibility(View.GONE)).start();
        fab3.animate().translationY(0).alpha(0f).setDuration(200).withEndAction(() -> fab3.setVisibility(View.GONE)).start();
    }
}
