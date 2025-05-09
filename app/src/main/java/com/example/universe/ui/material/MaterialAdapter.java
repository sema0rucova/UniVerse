package com.example.universe.ui.material;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.universe.R;

import java.util.List;

public class MaterialAdapter extends RecyclerView.Adapter<MaterialAdapter.ViewHolder> {

    private List<MaterialItem> items;

    public MaterialAdapter(List<MaterialItem> items) {
        this.items = items;
    }

    public void setItems(List<MaterialItem> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleText, linkText, pdfText;
        ImageView imageView;

        public ViewHolder(View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.title_text);
            linkText = itemView.findViewById(R.id.link_text);
            imageView = itemView.findViewById(R.id.image_view);
            pdfText = itemView.findViewById(R.id.pdf_text);
        }
    }

    @NonNull
    @Override
    public MaterialAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_search_results, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MaterialAdapter.ViewHolder holder, int position) {
        MaterialItem item = items.get(position);
        holder.titleText.setText(item.getTitle());
        holder.linkText.setText(item.getLink());

        // Görsel varsa göster
        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            holder.imageView.setVisibility(View.VISIBLE);
            // Picasso veya Glide kullanabilirsin
            Glide.with(holder.itemView.getContext())
                    .load(item.getImageUrl())
                    .into(holder.imageView);
        } else {
            holder.imageView.setVisibility(View.GONE);
        }

        // PDF varsa göster
        if (item.getPdfUrl() != null && !item.getPdfUrl().isEmpty()) {
            holder.pdfText.setVisibility(View.VISIBLE);
            holder.pdfText.setOnClickListener(v -> {
                // PDF tıklanınca yeni activity aç veya linke git
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(item.getPdfUrl()));
                holder.itemView.getContext().startActivity(intent);
            });
        } else {
            holder.pdfText.setVisibility(View.GONE);
        }
    }


    @Override
    public int getItemCount() {
        return items.size();
    }
}
