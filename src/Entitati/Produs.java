package Entitati;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;
@Entity
@Table(name = "products")
public class Produs extends Entitate implements Serializable {

    private String nume;
    private String categorie;
    private int pret;

    public Produs(int ID, String nume, String categorie, int pret) {
        super(ID);
        this.nume = nume;
        this.categorie = categorie;
        this.pret = pret;
    }

    public Produs() {
        super();
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public int getPret() {
        return pret;
    }

    public void setPret(int pret) {
        this.pret = pret;
    }

    @Override
    public String toString() {
        return "Produs{" +
                "ID=" + ID +
                ", nume='" + nume + '\'' +
                ", categorie='" + categorie + '\'' +
                ", pret=" + pret +
                '}';
    }
}