package com.example.dosecertaproject;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.databinding.FragmentHomeBinding;
import com.example.dosecertaproject.databinding.FragmentSettingsBinding;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;

    public SettingsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        SharedPreferences preferences = requireContext().getSharedPreferences("auth", MODE_PRIVATE);
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(requireContext());

        binding.btnLogout.setOnClickListener(v -> {
            String token = preferences.getString("token", null);
            singleton.logout(token, new SingletonManagerRestaurant.LogoutCallback() {
                @Override
                public void onDone() {
                    preferences.edit().clear().apply();

                    Intent intent = new Intent(getActivity(), LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);

                    onDestroyView();
                }
            });
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}