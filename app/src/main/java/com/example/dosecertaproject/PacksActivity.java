package com.example.dosecertaproject;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.dosecertaproject.Adapters.ListaPacksRecyclerAdapter;
import com.example.dosecertaproject.Models.Pack;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.databinding.ActivityPacksBinding;

import java.util.ArrayList;

public class PacksActivity extends AppCompatActivity {

    private ActivityPacksBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPacksBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Packs De Refeições");
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#E4901B")));


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<Pack> packs = (ArrayList<Pack>) SingletonManagerRestaurant.getInstance().getPacks();


        ListaPacksRecyclerAdapter adaptador = new ListaPacksRecyclerAdapter(packs,
                new ListaPacksRecyclerAdapter.OnPackClickListener() {
                    @Override
                    public void onPackClick(Pack pack) {
                        PackDialogFragment dialog = PackDialogFragment.newInstance(pack);
                        dialog.show(getSupportFragmentManager(), "PackDialog");
                    }
                }, R.layout.item_pack);




        binding.rvPacks.setLayoutManager(new LinearLayoutManager(this));
        binding.rvPacks.setAdapter(adaptador);
        binding.rvPacks.setNestedScrollingEnabled(false);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}