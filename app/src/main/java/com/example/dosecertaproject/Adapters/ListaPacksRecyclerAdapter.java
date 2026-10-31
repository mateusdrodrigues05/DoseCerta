package com.example.dosecertaproject.Adapters;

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
import com.example.dosecertaproject.R;
import com.example.dosecertaproject.databinding.ItemPackBinding;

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


    //use findviewbyif because this adapter use a many layouts
    //all layouts need have the same ids on components
    public class ItemViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvNome, tvDescricao, tvPreco;
        private final ImageView ivPack;
        private final Button btnAdicionar;

        public ItemViewHolder(View view) {
            super(view);
            tvNome = view.findViewById(R.id.tvNome);
            tvDescricao = view.findViewById(R.id.tvDescricao);
            tvPreco = view.findViewById(R.id.tvPreco);
            ivPack = view.findViewById(R.id.ivPack);
            btnAdicionar = view.findViewById(R.id.btnAdicionar);
        }

        // Metodo bind() preenche os dados na linha
        public void bind(Pack pack) {
            if(tvNome != null){
                tvNome.setText(pack.getName());
            }

            if(tvDescricao != null) {
                tvDescricao.setText(pack.getDescription());
            }

            if(tvPreco != null){
                tvPreco.setText(String.format("€ %.2f", pack.getPrice()));
            }

            if(ivPack != null){
                Glide.with(itemView.getContext())
                        .load(pack.getFoto())
                        .into(ivPack);
            }


            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onPackClick(pack);
            });


            if (btnAdicionar != null) {
                btnAdicionar.setOnClickListener(v -> {
                    if (listener != null) listener.onPackClick(pack);
                });
            }

        }
    }

    //use view class because this adapter use a diferents layouts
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
