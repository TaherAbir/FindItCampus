package tn.univ.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "objet")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {
        "id", "nom", "categorie", "lieu", "dateDeclaration",
        "statut", "description"
})
public class Objet {

    private int id;
    private String nom;
    private String categorie;
    private String lieu;
    private String dateDeclaration;
    private String statut;
    private String description;

    public Objet() {
    }

    public Objet(int id, String nom, String categorie, String lieu,
                 String dateDeclaration, String statut, String description) {
        this.id = id;
        this.nom = nom;
        this.categorie = categorie;
        this.lieu = lieu;
        this.dateDeclaration = dateDeclaration;
        this.statut = statut;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public String getDateDeclaration() {
        return dateDeclaration;
    }

    public void setDateDeclaration(String dateDeclaration) {
        this.dateDeclaration = dateDeclaration;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
