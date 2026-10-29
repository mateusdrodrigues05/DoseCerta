package com.example.dosecertaproject.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dosecertaproject.Models.Pack;
import com.example.dosecertaproject.databinding.ItemPackBinding;

import java.util.ArrayList;

public class ListaPacksRecyclerAdapter extends RecyclerView.Adapter<ListaPacksRecyclerAdapter.ItemViewHolder>{

    private ArrayList<Pack> listaPacks;
    private OnPackClickListener listener;

    public ListaPacksRecyclerAdapter(ArrayList<Pack> listaPacks, OnPackClickListener listener) {
        this.listaPacks = listaPacks;
        this.listener = listener;
    }

    //click on item
    public interface OnPackClickListener {
        void onPackClick(Pack pack);
    }


    public class ItemViewHolder extends RecyclerView.ViewHolder {

        //Binding para o layout da linha
        private final ItemPackBinding binding;

        public ItemViewHolder(ItemPackBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        // Metodo bind() preenche os dados na linha
        public void bind(Pack pack) {
            binding.tvNome.setText(pack.getName());
            binding.tvDescricao.setText(pack.getDescription());
            binding.tvPreco.setText(String.format("€ %.2f", pack.getPrice()));
            binding.ivPrato.setImageResource(pack.getFoto());

            //Clique na linha
            binding.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onPackClick(pack);
                }
            });

            binding.btnAdicionar.setOnClickListener(v -> {
                listener.onPackClick(pack);
            });
        }
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPackBinding binding = ItemPackBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new ItemViewHolder(binding);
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
