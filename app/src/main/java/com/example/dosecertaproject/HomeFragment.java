package com.example.dosecertaproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.dosecertaproject.Adapters.ListaDishesRecyclerAdapter;
import com.example.dosecertaproject.Adapters.ListaPacksRecyclerAdapter;
import com.example.dosecertaproject.Models.Pack;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.Models.User;
import com.example.dosecertaproject.databinding.FragmentHomeBinding;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    private ListaDishesRecyclerAdapter DishesAdapter;
    private ListaPacksRecyclerAdapter PacksAdapter;

    public HomeFragment() {

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance();

        singleton.iniciarBD(requireContext());

        //===== CurrentUser info ======
        User currentUser = singleton.getCurrentUser();
        if(currentUser != null){
            binding.userNameText.setText(currentUser.getUsername());
        }else{
            binding.userNameText.setText("Não Indentificado");
        }


        //===== Popular Packs ========
        ArrayList<Pack> popularPaks = singleton.getPopularPacks();
        PacksAdapter = new ListaPacksRecyclerAdapter(popularPaks, pack -> {
            Intent intent = new Intent(getActivity(), PacksActivity.class);
            startActivity(intent);
        }, R.layout.item_pack_home);

        //set the list of popular packs
        binding.rvPopularPacks.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvPopularPacks.setAdapter(PacksAdapter);



        //=======Popular Dishes ==========
        ArrayList<Prato> popuparDishes = singleton.getPopularDishes();
        DishesAdapter = new ListaDishesRecyclerAdapter(popuparDishes, "Ver Mais");

        //set the list of popular dishes
        binding.rvPratos.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvPratos.setAdapter(DishesAdapter);



        //==== Go To Packs Page =====
        binding.seeAllCategories.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), PacksActivity.class);
            startActivity(intent);
        });


        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
