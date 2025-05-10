package com.example.universe.ui.material;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.universe.R;

import java.util.ArrayList;
import java.util.List;

public class MaterialAdapter extends RecyclerView.Adapter<MaterialAdapter.MaterialViewHolder> {

    private List<MaterialItem> materialItems;

    public MaterialAdapter() {
        this.materialItems = new ArrayList<>();
    }

    @NonNull
    @Override
    public MaterialViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // LayoutInflater ile item'ları inflate ediyoruz
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_search_results, parent, false);
        return new MaterialViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MaterialViewHolder holder, int position) {
        MaterialItem materialItem = materialItems.get(position);

        // Veriyi holder'a bağlıyoruz
        holder.titleTextView.setText(materialItem.getTitle());
        holder.descriptionTextView.setText(materialItem.getDescription());
    }

    @Override
    public int getItemCount() {
        return materialItems.size();
    }

    // Yeni listeyi adaptöre eklemek için bir fonksiyon
    public void updateList(List<MaterialItem> newList) {
        materialItems.clear();
        materialItems.addAll(newList);
        notifyDataSetChanged(); // Listeyi güncelliyoruz
    }

    // ViewHolder sınıfı
    public static class MaterialViewHolder extends RecyclerView.ViewHolder {

        TextView titleTextView;
        TextView descriptionTextView;

        public MaterialViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.item_title);
            descriptionTextView = itemView.findViewById(R.id.item_type);
        }
    }
}
