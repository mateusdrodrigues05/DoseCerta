package com.example.dosecertaproject.Models;

public class Pack {

    private static int autoIncrementId = 1;
    public int id;
    public String name;
    public int num_dishes;
    public double price;
    public String description;
    public String foto;


    public Pack(int id, String name, int num_dishes, double price, String description, String foto){
        this.id = id;
        this.name = name;
        this.num_dishes = num_dishes;
        this.price = price;
        this.description = description;
        this.foto = foto;
    }

    public int getId() {
        return id;
    }
    public void setId(int id){this.id = id;}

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

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
}
