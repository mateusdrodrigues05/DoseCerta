package com.example.dosecertaproject.Adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.dosecertaproject.Models.Pack;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.R;

import java.time.Instant;
import java.util.ArrayList;

public class ListaPacksRecyclerAdapter extends RecyclerView.Adapter<ListaPacksRecyclerAdapter.ItemViewHolder>{

    private ArrayList<Pack> listaPacks;
    private OnPackClickListener listener;
    private int layoutRes;

    public ListaPacksRecyclerAdapter(ArrayList<Pack> listaPacks, OnPackClickListener listener, int layoutRes) {
        this.listaPacks = listaPacks;
        this.listener = listener;
        this.layoutRes = layoutRes;
    }

    //click on item
    public interface OnPackClickListener {
        void onPackClick(Pack pack);
    }

    //use findviewbyid because that adapter use 2 diferentes layots
    public class ItemViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvNome;
        private final TextView tvDescricao;
        private final TextView tvPreco;
        private final ImageView ivPack;
        private final Button btnAdicionar;

        public ItemViewHolder(View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvDescricao = itemView.findViewById(R.id.tvDescricao);
            tvPreco = itemView.findViewById(R.id.tvPreco);
            ivPack = itemView.findViewById(R.id.ivPack);
            btnAdicionar = itemView.findViewById(R.id.btnAdicionar);
        }

        public void bind(Pack pack) {
            Context context = itemView.getContext();

            if(tvNome != null){
                tvNome.setText(pack.getName());
            }
            if(tvDescricao != null) {
                tvDescricao.setText(pack.getDescription());
            }
            if(tvPreco != null){
                tvPreco.setText(String.format("€ %.2f", pack.getPrice()));
            }
            if (ivPack != null) {
                String urlCapa = SingletonManagerRestaurant.getInstance(context).getUrlAPI() + pack.getFoto();
                Log.d("debug", urlCapa);
                Glide.with(itemView.getContext())
                        .load(urlCapa)
                        .placeholder(R.drawable.platesoffood)
                        .error(R.drawable.platesoffood)
                        .into(ivPack);
            }
            if (btnAdicionar != null) {
                btnAdicionar.setOnClickListener(v -> {
                    if (listener != null) listener.onPackClick(pack);
                });
            }

        }
    }

    //use view / findviewbyid class because this adapter use a diferents layouts
    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutRes, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Pack pack = listaPacks.get(position);
        holder.bind(pack);
    }

    @Override
    public int getItemCount() {
        return listaPacks.size();
    }


}
