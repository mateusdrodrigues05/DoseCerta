package com.example.dosecertaproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.dosecertaproject.Adapters.ListaDishesRecyclerAdapter;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.databinding.FragmentCatalogoBinding;

import java.util.ArrayList;
import java.util.List;

public class CatalogoFragment extends Fragment {

    private FragmentCatalogoBinding binding;

    private ListaDishesRecyclerAdapter DishesAdapter;

    public CatalogoFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCatalogoBinding.inflate(inflater, container, false);

        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(requireContext());

        //ArrayList<Prato> pratos = singleton.listPratos();
        //DishesAdapter = new ListaDishesRecyclerAdapter(pratos, "Ver Mais");

        binding.rvPratos.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvPratos.setAdapter(DishesAdapter);

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}