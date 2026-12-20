package com.example.dosecertaproject;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;

import com.example.dosecertaproject.Adapters.ListaDeliveryRecyclerAdapter;
import com.example.dosecertaproject.Models.Delivery;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.databinding.FragmentDeliveryBinding;

import java.util.List;


public class DeliveryFragment extends Fragment {
    private FragmentDeliveryBinding binding;

    public DeliveryFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDeliveryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        List<Delivery> deliveries = SingletonManagerRestaurant.getInstance(requireContext()).getDeliveries();
        binding.rvEntregas.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvEntregas.setAdapter(new ListaDeliveryRecyclerAdapter(deliveries));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}