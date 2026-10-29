package com.example.dosecertaproject.Models;

import com.example.dosecertaproject.R;

import java.util.ArrayList;
import java.util.List;

import kotlin.collections.ArrayDeque;

public class SingletonManagerRestaurant {

    private static SingletonManagerRestaurant instance;

    private List<Pack> packs;

    private SingletonManagerRestaurant() {
        packs = new ArrayList<>();
        loadData();
    }

    public static SingletonManagerRestaurant getInstance(){
        if(instance == null){
            instance = new SingletonManagerRestaurant();
        }

        return instance;
    }

    public List<Pack> getPacks(){
        return packs;
    }

    private void loadData(){
        packs.add(new Pack("Pack Individual", 1, 12.99,"Perfeito para quem quer receber apenas 1 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood));
        packs.add(new Pack("Pack Simples", 2, 23.99,"Perfeito para quem quer receber apenas 2 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood2));
        packs.add(new Pack("Pack Semanal", 5, 32.99,"Perfeito para quem quer receber apenas 5 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood));
        packs.add(new Pack("Pack Completo", 7, 51.99,"Perfeito para quem quer receber apenas 7 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood2));
        packs.add(new Pack("Pack Familiar", 10, 73.99,"Perfeito para quem quer receber apenas 10 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood));
    }
}
