package com.example.dosecertaproject.Models;

public class Pack {

    //private int id;
    private String name;
    private int num_dishes;
    private double price;
    private String description;
    private int foto;


    public Pack(String name, int num_dishes, double price, String description, int foto){
        //this.id = id;
        this.name = name;
        this.num_dishes = num_dishes;
        this.price = price;
        this.description = description;
        this.foto = foto;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNum_dishes() {
        return num_dishes;
    }

    public void setNum_dishes(int num_dishes) {
        this.num_dishes = num_dishes;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getFoto() {
        return foto;
    }

    public void setFoto(int foto) {
        this.foto = foto;
    }
}
