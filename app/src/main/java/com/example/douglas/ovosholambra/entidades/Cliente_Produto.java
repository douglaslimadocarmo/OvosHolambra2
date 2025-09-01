package com.example.douglas.ovosholambra.entidades;

public class Cliente_Produto {

    private int cliente_id;
    private int produto_id;

    public Cliente_Produto(){}

    public Cliente_Produto(int cliente_id, int produto_id) {
        this.cliente_id = cliente_id;
        this.produto_id = produto_id;
    }

    public int getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(int cliente_id) {
        this.cliente_id = cliente_id;
    }

    public int getProduto_id() {
        return produto_id;
    }

    public void setProduto_id(int produto_id) {
        this.produto_id = produto_id;
    }
}
