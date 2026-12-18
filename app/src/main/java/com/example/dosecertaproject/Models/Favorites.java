package com.example.dosecertaproject.Models;

import java.util.List;

public class Favorites {
    private static int autoIncrementId = 1;
    public int id;
    public String user;
    public int img;
    public double price;
    public List<Prato> pratos;

    public Favorites(String pack, String status, int img, double price, List<Prato> pratos){
        this.id = autoIncrementId;
        this.img = img;
        this.price = price;
        this.pratos = pratos;
    }

    public int getId() {
        return id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    public List<Prato> getPratos() { return pratos; }
}
