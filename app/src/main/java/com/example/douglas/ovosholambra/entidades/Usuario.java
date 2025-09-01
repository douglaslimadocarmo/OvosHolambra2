package com.example.douglas.ovosholambra.entidades;

public class Usuario {

    private int id;
    private String login;
    private String senha;
    private String tipoAcesso;

    public Usuario(){}

    public Usuario(String login, String senha, String tipoAcesso) {
        this.login = login;
        this.senha = senha;
        this.tipoAcesso = tipoAcesso;
    }

    public Usuario(int id, String login, String senha, String tipoAcesso) {
        this.id = id;
        this.login = login;
        this.senha = senha;
        this.tipoAcesso = tipoAcesso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipoAcesso() {
        return tipoAcesso;
    }

    public void setTipoAcesso(String tipoAcesso) {
        this.tipoAcesso = tipoAcesso;
    }
}
