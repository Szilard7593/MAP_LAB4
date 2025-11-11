package Entitati;

import java.io.Serializable;

public class Produs extends Entitate implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String nume;
    private String categorie;
    private int pret;

    public Produs(int ID, String nume, String categorie, int pret) {
        super(ID);
        this.nume = nume;
        this.categorie = categorie;
        this.pret = pret;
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