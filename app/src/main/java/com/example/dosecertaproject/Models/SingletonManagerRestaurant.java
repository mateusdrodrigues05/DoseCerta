package com.example.dosecertaproject.Models;

import android.content.Context;

import com.example.dosecertaproject.R;

import java.util.ArrayList;
import java.util.List;

import kotlin.collections.ArrayDeque;

public class SingletonManagerRestaurant {

    private static SingletonManagerRestaurant instance;

    private static BDHelper bdHelper = null;

    public static void iniciarBD(Context context){
        if(bdHelper == null){
            bdHelper = new BDHelper(context);
        }
    }

    private SingletonManagerRestaurant() {
        pratos = new ArrayList<>();
        deliveries = new ArrayList<>();
        users = new ArrayList<>();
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


    //==============BD===============
    //======packs=======
    public List<Pack> getPacks(){
        return bdHelper.getAllPacksBD();
    }

    public ArrayList<Pack> getPopularPacks() {
        return new ArrayList<>(bdHelper.getAllPacksBD().subList(0, Math.min(4, bdHelper.getAllPacksBD().size())));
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
