package com.example.dosecertaproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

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

    private ActivityDetalhesPratoBinding binding;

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

        int id = getIntent().getIntExtra(PRATO_ID, -1);

        Prato prato = SingletonManagerRestaurant.getInstance().getPrato(id);

        if(prato != null){
            binding.tvNomePrato.setText(prato.getName());
            binding.tvDescricao.setText(prato.getDescription());
            binding.tvPrecoPrato.setText(String.valueOf(prato.getPreco()));
            Glide.with(this)
                    .load(prato.getImgCapa())
                    .into(binding.ivPrato);
        }

    }
}