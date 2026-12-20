package com.example.dosecertaproject.Models;

public class Prato {

    private static int autoIncrementId = 1;
    public int id;
    public String name;
    public String description;
    public double preco;
    public String imgCapa;
    public int quantidade;


    public Prato(int id, String name, String description, String imgCapa) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imgCapa = imgCapa;
        this.quantidade = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getImgCapa() {
        return imgCapa;
    }

    public void setImgCapa(String imgCapa) {
        this.imgCapa = imgCapa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
