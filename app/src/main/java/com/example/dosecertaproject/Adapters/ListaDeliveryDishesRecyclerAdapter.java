package com.example.dosecertaproject.Adapters;

import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ListPopupWindow;
import android.widget.PopupWindow;

import androidx.activity.ViewTreeFullyDrawnReporterOwner;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.dosecertaproject.Models.Delivery;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.R;
import com.example.dosecertaproject.databinding.ItemDeliveryBinding;
import com.example.dosecertaproject.databinding.ItemPratoBinding;
import com.example.dosecertaproject.databinding.ItemPratoDeliveryBinding;

import java.util.ArrayList;
import java.util.List;

public class ListaDeliveryDishesRecyclerAdapter extends RecyclerView.Adapter<ListaDeliveryDishesRecyclerAdapter.ItemViewHolder>{
    private List<Prato> pratos;

    public ListaDeliveryDishesRecyclerAdapter(List<Prato> pratos) {
        this.pratos = pratos;
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder{
        private final ItemPratoDeliveryBinding binding;

        public ItemViewHolder(ItemPratoDeliveryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Prato pratos){
            binding.tvNomePrato.setText(pratos.getName());
            binding.tvQuantidade.setText(pratos.getQuantidade() + "");
        }
    }

    @NonNull
    @Override
    public ListaDeliveryDishesRecyclerAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPratoDeliveryBinding binding = ItemPratoDeliveryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ItemViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Prato prato = pratos.get(position);
        holder.bind(prato);
    }

    @Override
    public int getItemCount() {
        return pratos.size();
    }


}
