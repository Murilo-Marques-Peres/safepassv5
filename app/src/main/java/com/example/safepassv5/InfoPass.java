package com.example.safepassv5;

public class InfoPass {
    private String plataforma1;
    private String usuario1;
    private String senha1;

    public InfoPass(String plataforma1, String usuario1, String senha1){
        this.plataforma1 = plataforma1;
        this.usuario1 = usuario1;
        this.senha1 = senha1;
    }

    public String getPlataforma1() {
        return plataforma1;
    }

    public void setPlataforma1(String plataforma1) {
        this.plataforma1 = plataforma1;
    }

    public String getUsuario1() {
        return usuario1;
    }

    public void setUsuario1(String usuario1) {
        this.usuario1 = usuario1;
    }

    public String getSenha1() {
        return senha1;
    }

    public void setSenha1(String senha1) {
        this.senha1 = senha1;
    }
}
