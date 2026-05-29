package com.boubeidev;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class ResponsableFormation {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String prenom;
    private String fonction;
    public String email;

    public ResponsableFormation() {
  }

  public ResponsableFormation(Integer id, String nom, String prenom, String fonction, String email) {
    this.id = id;
    this.nom = nom;
    this.prenom = prenom ;
    this.fonction = fonction;
    this.email = email;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getNom() {
    return nom;
  }

  public void setNom(String nom) {
    this.nom = nom;
  }

  public String getPrenom() {
    return prenom;
  }

  public void setPrenom(String prenom) {
    this.prenom = prenom;
  }

  public String getFonction() {
    return fonction;
  }

  public void setFonction(String fonction) {
    this.fonction = fonction;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    ResponsableFormation that = (ResponsableFormation) o;
    return Objects.equals(nom, that.nom) && Objects.equals(prenom, that.prenom) && Objects.equals(fonction, that.fonction) && Objects.equals(email, that.email);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nom, prenom, fonction, email);
  }

}
