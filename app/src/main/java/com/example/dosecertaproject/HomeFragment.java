package com.example.dosecertaproject;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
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
import com.example.dosecertaproject.listener.PacksListener;

import org.json.JSONObject;

import java.util.ArrayList;

public class HomeFragment extends Fragment implements PacksListener {

    private FragmentHomeBinding binding;

    private ListaDishesRecyclerAdapter DishesAdapter;
    private ListaPacksRecyclerAdapter PacksAdapter;

    public HomeFragment() {

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(requireContext());

        //singleton.iniciarBD(requireContext());

        //===== CurrentUser info ======
        SharedPreferences preferences = requireContext().getSharedPreferences("auth", MODE_PRIVATE);
        String token = preferences.getString("token", null);

        if(token != null){
            singleton.getCurrentUser(token, new SingletonManagerRestaurant.UserCallback() {
                @Override
                public void onSuccess(JSONObject user) {
                    binding.userNameText.setText(user.optString("username", "Nome Indefinido"));
                }

                @Override
                public void onError(int code, String message) {

                }
            });
        }

        //===== Popular Packs ========
        //ArrayList<Pack> popularPaks = singleton.popularPacks();
        PacksAdapter = new ListaPacksRecyclerAdapter(new ArrayList<>(), pack -> {
            Intent intent = new Intent(getActivity(), PacksActivity.class);
            startActivity(intent);
        }, R.layout.item_pack_home);

        //set the list of popular packs
        binding.rvPopularPacks.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvPopularPacks.setAdapter(PacksAdapter);

        //Show cached data (if any)
        atualizarLista(singleton.getListPacks());

        //Fetch fresh data
        singleton.getAllPacksAPI(requireContext(), this);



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

    public void atualizarLista(ArrayList<Pack> tempPacks) {
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(requireContext());
        ArrayList<Pack> popular = singleton.popularPacks();

        PacksAdapter = new ListaPacksRecyclerAdapter(popular, pack -> {
            startActivity(new Intent(requireContext(), PacksActivity.class));
        }, R.layout.item_pack_home);

        binding.rvPopularPacks.setAdapter(PacksAdapter);
    }

    @Override
    public void onRefreshListaPacks(ArrayList<Pack> packs) {
        if (binding == null || packs == null) return;
        atualizarLista(packs);
    }
}
