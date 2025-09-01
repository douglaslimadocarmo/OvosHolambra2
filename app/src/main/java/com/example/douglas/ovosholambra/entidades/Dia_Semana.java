package com.example.douglas.ovosholambra.entidades;

import java.util.List;

public class Dia_Semana {

    private int id;
    private String nome;

    public Dia_Semana(){}

    public Dia_Semana(String nome) {
        this.nome = nome;
    }

    public Dia_Semana(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
