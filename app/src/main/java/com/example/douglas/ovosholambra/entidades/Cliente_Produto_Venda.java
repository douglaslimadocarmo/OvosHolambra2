package com.example.douglas.ovosholambra.entidades;

public class Cliente_Produto_Venda {

    private int cliente_produto_cliente_id;
    private int cliente_produto_produto_id;
    private int venda_id;

    public Cliente_Produto_Venda(){}

    public Cliente_Produto_Venda(int cliente_produto_cliente_id, int cliente_produto_produto_id, int venda_id) {
        this.cliente_produto_cliente_id = cliente_produto_cliente_id;
        this.cliente_produto_produto_id = cliente_produto_produto_id;
        this.venda_id = venda_id;
    }

    public int getCliente_produto_cliente_id() {
        return cliente_produto_cliente_id;
    }

    public void setCliente_produto_cliente_id(int cliente_produto_cliente_id) {
        this.cliente_produto_cliente_id = cliente_produto_cliente_id;
    }

    public int getCliente_produto_produto_id() {
        return cliente_produto_produto_id;
    }

    public void setCliente_produto_produto_id(int cliente_produto_produto_id) {
        this.cliente_produto_produto_id = cliente_produto_produto_id;
    }

    public int getVenda_id() {
        return venda_id;
    }

    public void setVenda_id(int venda_id) {
        this.venda_id = venda_id;
    }

}
