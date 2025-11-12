package edu.upc.dsa.models;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;

public class User {
    private Integer idUsuari;
    private String nom;
    private String cognom;
    private String email;
    private String password;

    @ApiModelProperty(value = "Exemplars disponibles (només lectura)", readOnly = true)
    private Integer idRol;
    public User() {
    }

    public User(String nom, String cognom, String email, String password,  Integer idRol) {
        this.nom = nom;
        this.cognom = cognom;
        this.email = email;
        this.password = password;
        this.idRol = idRol;
    }

    public Integer GetIdUsuari() {
        return idUsuari;
    }

    public String getNom() {
        return nom;
    }

    public String getCognom() {
        return cognom;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    public Integer getIdRol() {return idRol;}

    public void setIdUsuari(int idUsuari) {
        this.idUsuari = idUsuari;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setCognom(String cognom) {
        this.cognom = cognom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void setIdRol(Integer idRol) {this.idRol = idRol;}
    @Override
    public String toString() { return "User { "+ idUsuari+" - "+ nom +" - "+cognom+" - "+email+" }";
    }
}

