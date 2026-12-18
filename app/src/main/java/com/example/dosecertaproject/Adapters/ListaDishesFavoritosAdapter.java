package com.example.dosecertaproject.Adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.dosecertaproject.DetalhesPratoActivity;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.databinding.ItemPratoBinding;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

// 1) extends RecyclerView.Adapter<...>  (faltava)
public class ListaDishesFavoritosAdapter extends RecyclerView.Adapter<ListaDishesFavoritosAdapter.ItemViewHolder> {

    // 2) Lista de Prato (o bind() recebe um Prato, não um Favorites)
    private final List<Prato> favoritos;
    private final NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "PT"));

    public ListaDishesFavoritosAdapter(List<Prato> favoritos) {
        this.favoritos = favoritos;
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        private final ItemPratoBinding binding;

        public ItemViewHolder(ItemPratoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Prato prato) {
            binding.tvNome.setText(prato.getName());
            binding.tvPreco.setText(moeda.format(prato.getPreco())); //preço com €
            binding.tvDescricao.setText(prato.getDescription());
            Glide.with(itemView.getContext())
                    .load(prato.getImgCapa())
                    .into(binding.ivPrato);

            // um só clique (card) com o ID do prato
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), DetalhesPratoActivity.class);
                intent.putExtra(DetalhesPratoActivity.PRATO_ID, prato.getId());
                v.getContext().startActivity(intent);
            });
        }
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {ItemPratoBinding binding = ItemPratoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ItemViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        holder.bind(favoritos.get(position));
    }

    @Override
    public int getItemCount() {
        return favoritos.size();
    }
}