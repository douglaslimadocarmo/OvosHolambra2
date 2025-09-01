package com.example.douglas.ovosholambra.entidades;

public class Cliente {

    private int id;
    private String nome;
    private String razaoSocial;
    private int cnpj_cpf;
    private String endereco;
    private int telefone;

    public Cliente(){}

    public Cliente(String nome, String razaoSocial, int cnpj_cpf, String endereco, int telefone) {
        this.nome = nome;
        this.razaoSocial = razaoSocial;
        this.cnpj_cpf = cnpj_cpf;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public Cliente(int id, String nome, String razaoSocial, int cnpj_cpf, String endereco, int telefone) {
        this.id = id;
        this.nome = nome;
        this.razaoSocial = razaoSocial;
        this.cnpj_cpf = cnpj_cpf;
        this.endereco = endereco;
        this.telefone = telefone;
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

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public int getCnpj_cpf() {
        return cnpj_cpf;
    }

    public void setCnpj_cpf(int cnpj_cpf) {
        this.cnpj_cpf = cnpj_cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }
}
