package com.example.universe.ui.material_chat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.universe.databinding.FragmentMaterialChatBinding;

public class MaterialChatFragment extends Fragment {

    private FragmentMaterialChatBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        MaterialChatViewModel materialChatViewModel =
                new ViewModelProvider(this).get(MaterialChatViewModel.class);

        binding = FragmentMaterialChatBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textMaterialChat;
        materialChatViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}