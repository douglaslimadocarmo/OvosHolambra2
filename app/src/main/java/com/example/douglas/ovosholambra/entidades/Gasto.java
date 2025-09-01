package com.example.douglas.ovosholambra.entidades;

public class Gasto {

    private int id;
    private String motivo;

    public Gasto(){ }

    public Gasto(String motivo) {
        this.motivo = motivo;
    }

    public Gasto(int id, String motivo) {
        this.id = id;
        this.motivo = motivo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}
