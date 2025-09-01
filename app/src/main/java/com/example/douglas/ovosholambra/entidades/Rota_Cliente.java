package com.example.douglas.ovosholambra.entidades;

public class Rota_Cliente {

    private int rota_id;
    private int client_id;

    public Rota_Cliente(){}

    public Rota_Cliente(int rota_id, int client_id) {
        this.rota_id = rota_id;
        this.client_id = client_id;
    }

    public int getRota_id() {
        return rota_id;
    }

    public void setRota_id(int rota_id) {
        this.rota_id = rota_id;
    }

    public int getClient_id() {
        return client_id;
    }

    public void setClient_id(int client_id) {
        this.client_id = client_id;
    }
}
