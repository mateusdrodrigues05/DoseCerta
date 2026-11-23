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
import com.example.dosecertaproject.R;
import com.example.dosecertaproject.databinding.ItemDeliveryBinding;
import com.example.dosecertaproject.databinding.ItemPratoBinding;

import java.util.ArrayList;
import java.util.List;

public class ListaDeliveryRecyclerAdapter extends RecyclerView.Adapter<ListaDeliveryRecyclerAdapter.ItemViewHolder>{
    private List<Delivery> deliveries;

    public ListaDeliveryRecyclerAdapter(List<Delivery> deliveries) {
        this.deliveries = deliveries;
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder{
        private final ItemDeliveryBinding binding;

        public ItemViewHolder(ItemDeliveryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Delivery delivery){
            Glide.with(itemView.getContext())
                    .load(delivery.getImg())
                    .into(binding.ivPack);
            binding.tvNomePack.setText(delivery.getPack());
            binding.tvEstado.setText(delivery.getStatus());
        }
    }

    @NonNull
    @Override
    public ListaDeliveryRecyclerAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDeliveryBinding binding = ItemDeliveryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ItemViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Delivery delivery = deliveries.get(position);
        holder.bind(delivery);

        ImageButton btnToggle = holder.binding.btnToggle;
        btnToggle.setOnClickListener(v -> {
            View deliveryDishes = LayoutInflater.from(v.getContext()).inflate(R.layout.delivery_dishes, null);

            //send dishes for delivery layout
            RecyclerView recycler = deliveryDishes.findViewById(R.id.deliveryDishes);
            recycler.setLayoutManager(new LinearLayoutManager(v.getContext()));
            recycler.setAdapter(new ListaDishesRecyclerAdapter(new ArrayList<>(delivery.getPratos()), "Ver Mais"));

            PopupWindow popupWindow = new PopupWindow(
                    deliveryDishes,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    true
            );

            popupWindow.showAsDropDown(btnToggle);
        });
    }

    @Override
    public int getItemCount() {
        return deliveries.size();
    }


}
