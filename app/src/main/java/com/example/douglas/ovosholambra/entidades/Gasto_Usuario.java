package com.example.douglas.ovosholambra.entidades;

import java.sql.Date;

public class Gasto_Usuario {

    private int gasto_id;
    private int usuario_id;
    private double valor;
    private Date data;

    public Gasto_Usuario(){}

    public Gasto_Usuario(int usuario_id, double valor, Date data) {
        this.usuario_id = usuario_id;
        this.valor = valor;
        this.data = data;
    }

    public Gasto_Usuario(int gasto_id, int usuario_id, double valor, Date data) {
        this.gasto_id = gasto_id;
        this.usuario_id = usuario_id;
        this.valor = valor;
        this.data = data;
    }

    public int getGasto_id() {
        return gasto_id;
    }

    public void setGasto_id(int gasto_id) {
        this.gasto_id = gasto_id;
    }

    public int getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }
}
