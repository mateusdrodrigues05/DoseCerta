package com.example.dosecertaproject.Models;

import java.util.List;

public class Delivery {

    private int id;
    private String pack;
    private String user;
    private String status;
    private int img;
    private double price;
    private List<Prato> pratos;

    public Delivery(int id, String pack, String status, int img, double price, List<Prato> pratos){
        this.id = id;
        this.pack = pack;
        this.status = status;
        this.img = img;
        this.price = price;
        this.pratos = pratos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
