package com.example.dosecertaproject.Models;

public class Prato {

    //private int id;
    private String name;
    private String description;
    private int quantidade;


    public Prato(String name, String description) {
        this.name = name;
        this.description = description;
        this.quantidade = 0;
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
