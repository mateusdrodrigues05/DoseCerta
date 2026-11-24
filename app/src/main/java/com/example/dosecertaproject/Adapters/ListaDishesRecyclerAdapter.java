package com.example.dosecertaproject.Adapters;

import android.content.ClipData;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.dosecertaproject.DetalhesPratoActivity;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.databinding.ItemPratoBinding;

import java.util.ArrayList;
import java.util.List;

public class ListaDishesRecyclerAdapter extends RecyclerView.Adapter<ListaDishesRecyclerAdapter.ItemViewHolder> {

    private List<Prato> pratos;
    private String buttonText;

    public ListaDishesRecyclerAdapter(List<Prato> pratos, String textButton) {
        this.pratos = pratos;
        this.buttonText = textButton;
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder{

        private final ItemPratoBinding binding;

        public ItemViewHolder(ItemPratoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Prato pratos) {
            binding.tvNome.setText(pratos.getName());
            binding.tvPreco.setText(pratos.getPreco() + "");
            binding.tvDescricao.setText(pratos.getDescription());
            Glide.with(itemView.getContext())
                    .load(pratos.getImgCapa())
                    .into(binding.ivPrato);
            binding.btnAdicionar.setText(buttonText);

            binding.btnAdicionar.setOnClickListener(v -> {
                int position = getAdapterPosition();

                if(position != RecyclerView.NO_POSITION){
                    Intent intent = new Intent(v.getContext(), DetalhesPratoActivity.class);
                    intent.putExtra(DetalhesPratoActivity.PRATO_ID, position);
                    v.getContext().startActivity(intent);
                }
            });
        }
    }


    @NonNull
    @Override
    public ListaDishesRecyclerAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPratoBinding binding = ItemPratoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ItemViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ListaDishesRecyclerAdapter.ItemViewHolder holder, int position) {
        Prato prato = pratos.get(position);
        holder.bind(prato);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetalhesPratoActivity.class);
            intent.putExtra(DetalhesPratoActivity.PRATO_ID, position);

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return pratos.size();
    }
}
