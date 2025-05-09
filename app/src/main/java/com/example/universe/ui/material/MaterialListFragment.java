package com.example.universe.ui.material;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.universe.R;

import java.util.ArrayList;

public class MaterialListFragment extends Fragment {

    private MaterialViewModel viewModel;
    private RecyclerView recyclerView;
    private MaterialAdapter adapter;
    private EditText searchBox;
    private String selectedCategory;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_material_list, container, false);

        // Bundle'dan kategori anahtarını alıyoruz
        selectedCategory = getArguments() != null ? getArguments().getString("category_key") : "ders_notlari";

        searchBox = view.findViewById(R.id.search_box);
        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new MaterialAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(MaterialViewModel.class);

        // ViewModel üzerinden veri çekiyoruz
        viewModel.getMaterialList().observe(getViewLifecycleOwner(), items -> {
            adapter.setItems(items);
        });

        // Kategoriye göre verileri yüklüyoruz
        viewModel.loadMaterials(selectedCategory);

        // Arama kutusunu dinliyoruz
        searchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.filterMaterials(s.toString());
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }
}
