package com.example.dosecertaproject;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;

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
import com.example.dosecertaproject.listener.PacksListener;

import java.util.ArrayList;

public class PacksActivity extends AppCompatActivity implements PacksListener {

    private ActivityPacksBinding binding;

    private ListaPacksRecyclerAdapter adapter;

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

        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(this);

        if (singleton.getListPacks() != null) {
            atualizarLista(singleton.getListPacks());
        }


        singleton.getAllPacksAPI(this, PacksActivity.this);

        adapter = new ListaPacksRecyclerAdapter(singleton.getListPacks(),
                new ListaPacksRecyclerAdapter.OnPackClickListener() {
                    @Override
                    public void onPackClick(Pack pack) {
                        PackDialogFragment dialog = PackDialogFragment.newInstance(pack);
                        dialog.show(getSupportFragmentManager(), "PackDialog");
                    }
                }, R.layout.item_pack);


        binding.rvPacks.setLayoutManager(new LinearLayoutManager(this));
        binding.rvPacks.setAdapter(adapter);
        binding.rvPacks.setNestedScrollingEnabled(false);

        singleton.getAlPratosAPI(this);
    }

    public void atualizarLista (ArrayList<Pack> tempPacks){
        adapter = new ListaPacksRecyclerAdapter(tempPacks, pack -> {
            PackDialogFragment dialog = PackDialogFragment.newInstance(pack);
            dialog.show(getSupportFragmentManager(), "PackDialog");
        }, R.layout.item_pack);
        binding.rvPacks.setAdapter(adapter);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onRefreshListaPacks(ArrayList<Pack> packs) {
        atualizarLista(packs);
    }


}