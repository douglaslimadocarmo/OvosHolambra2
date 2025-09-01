package com.example.douglas.ovosholambra.entidades;

import java.sql.Date;

public class Usuario_Produto {

    private int usuario_id;
    private int produto_id;
    private int quantidade;
    private Date data;

    public Usuario_Produto(){}

    public Usuario_Produto(int usuario_id, int produto_id, int quantidade, Date data) {
        this.usuario_id = usuario_id;
        this.produto_id = produto_id;
        this.quantidade = quantidade;
        this.data = data;
    }

    public int getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }

    public int getProduto_id() {
        return produto_id;
    }

    public void setProduto_id(int produto_id) {
        this.produto_id = produto_id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }
}
