package com.example.dosecertaproject.Models;

import java.util.List;

public class Delivery {

    private static int autoIncrementId = 1;
    public int id;
    public String pack;
    public String user;
    public String status;
    public int img;
    public double price;
    public List<Prato> pratos;

    public Delivery(String pack, String status, int img, double price, List<Prato> pratos){
        this.id = autoIncrementId;
        this.pack = pack;
        this.status = status;
        this.img = img;
        this.price = price;
        this.pratos = pratos;
    }

    public int getId() {
        return id;
    }

    public String getPack() {
        return pack;
    }

    public void setPack(String pack) {
        this.pack = pack;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Prato> getPratos() { return pratos; }
}
