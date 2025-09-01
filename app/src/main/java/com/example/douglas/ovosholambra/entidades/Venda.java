package com.example.douglas.ovosholambra.entidades;

public class Venda {

    private int id;
    private int quantidade;
    private double valor;

    public Venda(){}

    public Venda(int quantidade, double valor) {
        this.quantidade = quantidade;
        this.valor = valor;
    }

    public Venda(int id, int quantidade, double valor) {
        this.id = id;
        this.quantidade = quantidade;
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
