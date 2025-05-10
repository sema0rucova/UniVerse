package com.example.universe.ui.material;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.universe.R;
import java.util.List;

public class MaterialListFragment extends Fragment {

    private MaterialViewModel viewModel;
    private MaterialAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_material_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SearchView searchView = view.findViewById(R.id.search_box);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);

        adapter = new MaterialAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(MaterialViewModel.class);

        String categoryKey = getArguments() != null ? getArguments().getString("category_key") : null;
        String filterKey = getArguments() != null ? getArguments().getString("filter_key") : null;

        if (categoryKey != null) {
            viewModel.loadMaterials(categoryKey);
        }

        // Eğer bir filtreleme anahtarı varsa, filtrele işlemi yapılacak
        if (filterKey != null) {
            viewModel.filterMaterialsByOption(filterKey);
        }

        viewModel.getMaterialList().observe(getViewLifecycleOwner(), items -> {
            adapter.updateList(items);
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                viewModel.filterMaterials(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                viewModel.filterMaterials(newText);
                return true;
            }
        });
    }
}
