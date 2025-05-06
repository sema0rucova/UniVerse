package com.example.universe.ui.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.universe.ui.menu.MenuItem;


import com.example.universe.R;

import java.util.ArrayList;
import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    private final List<MenuItem> items = new ArrayList<>();

    public void setItems(List<MenuItem> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class MenuViewHolder extends RecyclerView.ViewHolder {
        TextView nameText, calText;

        MenuViewHolder(View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.text_meal_name);
            calText = itemView.findViewById(R.id.text_total_calories);
        }
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_meal, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = items.get(position);
        holder.nameText.setText(item.getName());
        holder.calText.setText(item.getCalories() + " kcal");
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
