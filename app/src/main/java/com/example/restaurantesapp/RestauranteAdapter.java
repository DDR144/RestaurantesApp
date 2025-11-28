package com.example.restaurantesapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RestauranteAdapter extends RecyclerView.Adapter<RestauranteAdapter.ViewHolder> {

    private List<Restaurante> restauranteList;
    private Context context;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Restaurante restaurante);
    }

    public RestauranteAdapter(Context context, List<Restaurante> restauranteList, OnItemClickListener listener) {
        this.context = context;
        this.restauranteList = restauranteList;
        this.listener = listener;
    }

    public void setRestaurantes(List<Restaurante> restaurantes) {
        this.restauranteList = restaurantes;
        notifyDataSetChanged();
    }
    
    public Restaurante getRestauranteAt(int position) {
        return restauranteList.get(position);
    }
    
    public void removeRestauranteAt(int position) {
        restauranteList.remove(position);
        notifyItemRemoved(position);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_restaurante, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Restaurante restaurante = restauranteList.get(position);
        holder.txtNombre.setText(restaurante.getNombre());
        holder.txtCategoria.setText(restaurante.getCategoria());
        holder.ratingBar.setRating(restaurante.getPuntuacion());
        
        // Placeholder logic for images
        holder.imgThumbnail.setImageResource(android.R.drawable.ic_menu_gallery);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(restaurante);
            }
        });
    }

    @Override
    public int getItemCount() {
        return restauranteList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre;
        TextView txtCategoria;
        RatingBar ratingBar;
        ImageView imgThumbnail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txt_nombre);
            txtCategoria = itemView.findViewById(R.id.txt_categoria);
            ratingBar = itemView.findViewById(R.id.rating_bar_item);
            imgThumbnail = itemView.findViewById(R.id.img_thumbnail);
        }
    }
}
