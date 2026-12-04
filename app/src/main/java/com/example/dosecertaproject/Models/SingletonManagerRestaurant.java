package com.example.dosecertaproject.Models;

import com.example.dosecertaproject.R;

import java.util.ArrayList;
import java.util.List;

import kotlin.collections.ArrayDeque;

public class SingletonManagerRestaurant {

    private static SingletonManagerRestaurant instance;



    private SingletonManagerRestaurant() {
        packs = new ArrayList<>();
        pratos = new ArrayList<>();
        deliveries = new ArrayList<>();
        users = new ArrayList<>();
        loadPacks();
        loadPratos();
        loadDeliveries();
        loadUsers();
    }

    public static SingletonManagerRestaurant getInstance(){
        if(instance == null){
            instance = new SingletonManagerRestaurant();
        }

        return instance;
    }


    //======packs=======
    private List<Pack> packs;

    public List<Pack> getPacks(){
        return packs;
    }

    public ArrayList<Pack> getPopularPacks() {
        return new ArrayList<>(packs.subList(0, Math.min(4, packs.size())));
    }

    private void loadPacks(){
        packs.add(new Pack("Pack Individual", 1, 12.99,"Perfeito para quem quer receber apenas 1 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood));
        packs.add(new Pack("Pack Simples", 2, 23.99,"Perfeito para quem quer receber apenas 2 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood2));
        packs.add(new Pack("Pack Semanal", 5, 32.99,"Perfeito para quem quer receber apenas 5 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood));
        packs.add(new Pack("Pack Completo", 7, 51.99,"Perfeito para quem quer receber apenas 7 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood2));
        packs.add(new Pack("Pack Familiar", 10, 73.99,"Perfeito para quem quer receber apenas 10 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood));
    }



    //========Dishes==========
    private List<Prato> pratos;
    private List<Prato> popularPratos;

    public List<Prato> getPratos() { return pratos; }

    public ArrayList<Prato> getPopularDishes() {
        popularPratos = pratos.subList(0, Math.min(5, pratos.size()));
        return new ArrayList<>(popularPratos);
    }

    private void loadPratos() {
        pratos.add(new Prato("Frango Grelhado",    "Frango grelhado com legumes", 12.99, R.drawable.platesoffood));
        pratos.add(new Prato("Bacalhau com Natas", "Bacalhau cremoso com natas", 12.99, R.drawable.platesoffood));
        pratos.add(new Prato("Arroz de Pato",      "Arroz de pato estufado", 12.99, R.drawable.platesoffood));
        pratos.add(new Prato("Salmão no Forno",    "Salmão assado com batata", 12.99, R.drawable.platesoffood));
        pratos.add(new Prato("Massa à Bolonhesa",  "Massa com molho de carne", 12.99, R.drawable.platesoffood));
    }

    public Prato getPrato(int id){
        if(id >= 0 && id < pratos.size()){
            return pratos.get(id);
        }
        return null;
    }


    //=========Delivery=========
    private List<Delivery> deliveries = new ArrayList<>();

    public List<Delivery> getDeliveries() { return deliveries; }

    private void loadDeliveries() {

    }

    public void criarDelivery(Delivery delivery){
        deliveries.add(delivery);
    }


    //================ User Auth ========================
    private List<User> users;
    private User currentUser;

    //private List<User> getUsers() {return users; }

    private void loadUsers() {
        users.add(new User("jony", "joaomanel@gmail.com", "jony123"));
        users.add(new User("mary", "mariaalbertina@gmail.com", "mary123"));
        users.add(new User("matt", "mateus@gmail.com", "mat321"));
    }

    public boolean login(String email, String pass){
        for (User u : users) {
            if(u.getEmail().equals(email)){
                if(u.getPassword().equals(pass)){
                    currentUser = u;
                    return true;
                }
            }
        }
        return false;
    }

    public void logout(){
        currentUser = null;
    }

    public User getCurrentUser(){
        return currentUser;
    }

}
