package com.example.douglas.ovosholambra.entidades;

public class Rota {

    private int id;
    private String nome;
    private int usuario_id;

    public Rota(){}

    public Rota(String nome, int usuario_id) {
        this.nome = nome;
        this.usuario_id = usuario_id;
    }

    public Rota(int id, String nome, int usuario_id) {
        this.id = id;
        this.nome = nome;
        this.usuario_id = usuario_id;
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

    public int getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }
}
