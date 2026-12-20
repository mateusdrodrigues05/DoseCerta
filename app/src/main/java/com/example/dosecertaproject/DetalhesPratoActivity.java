package com.example.dosecertaproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.databinding.ActivityDetalhesPratoBinding;

public class DetalhesPratoActivity extends AppCompatActivity {

    public static final String PRATO_ID = "ID DO PRATO";
    private static final int QUANTIDADE_MAXIMA = 10;

    private ActivityDetalhesPratoBinding binding;

    private int quantidade = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityDetalhesPratoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.btnVoltar.setOnClickListener(v -> finish());

        int id = getIntent().getIntExtra(PRATO_ID, -1);
        Prato prato = SingletonManagerRestaurant.getInstance(this).getPrato(id);

        if(prato != null){
            binding.tvNomePrato.setText(prato.getName());
            binding.tvDescricao.setText(prato.getDescription());
            binding.tvPrecoPrato.setText(String.valueOf(prato.getPreco()));
            Glide.with(this)
                    .load(prato.getImgCapa())
                    .into(binding.ivPrato);
        } else{
            Toast.makeText(this, "Prato não encontrado", Toast.LENGTH_SHORT).show();
            finish();
        }

        //favorito button
        binding.btnFavorito.setOnClickListener(view -> view.setSelected(!view.isSelected()));



        //button menos
        binding.btnMenos.setOnClickListener(view -> {
            if (quantidade > 1) {
                quantidade--;
                binding.tvQuantidade.setText(String.valueOf(quantidade));
            }
        });

        //button++
        binding.btnMais.setOnClickListener(view -> {
            if(quantidade < QUANTIDADE_MAXIMA){
                quantidade++;
                binding.tvQuantidade.setText(String.valueOf(quantidade));
            }
        });
    }
}