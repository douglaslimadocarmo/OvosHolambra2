package com.example.douglas.ovosholambra.entidades;

public class Dia_Semana_Rota {

    private int dia_semana_id;
    private int rota_id;

    public Dia_Semana_Rota(){}

    public Dia_Semana_Rota(int dia_semana_id, int rota_id) {
        this.dia_semana_id = dia_semana_id;
        this.rota_id = rota_id;
    }

    public int getDia_semana_id() {
        return dia_semana_id;
    }

    public void setDia_semana_id(int dia_semana_id) {
        this.dia_semana_id = dia_semana_id;
    }

    public int getRota_id() {
        return rota_id;
    }

    public void setRota_id(int rota_id) {
        this.rota_id = rota_id;
    }
}
