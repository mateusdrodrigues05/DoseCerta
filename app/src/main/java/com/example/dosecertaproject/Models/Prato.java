package com.example.dosecertaproject.Models;

public class Prato {

    //private int id;
    private String name;
    private String description;
    private double preco;
    private int imgCapa;
    private int quantidade;


    public Prato(String name, String description, double preco, int imgCapa) {
        this.name = name;
        this.description = description;
        this.preco = preco;
        this.imgCapa = imgCapa;
        this.quantidade = 0;
    }


    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getImgCapa() {
        return imgCapa;
    }

    public void setImgCapa(int imgCapa) {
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
