package Entitati;

import java.util.ArrayList;
import java.util.Date;
import java.io.Serializable;
import java.util.List;

public class Comanda extends Entitate implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public List<Produs> Produs;
    public Date livrare;

    public Comanda(int ID, List<Produs> Produs, Date livrare) {
        super(ID);
        this.Produs = (Produs == null) ? new ArrayList<>() : Produs;
        this.livrare = livrare;
    }

    public List<Produs> getProdus() {
        return Produs;
    }

    public void setProdus(List<Produs> Produs) {
        this.Produs = Produs;
    }

    public Date getLivrare() {
        return livrare;
    }

    public void setLivrare(Date livrare) {
        this.livrare = livrare;
    }

    @Override
    public String toString() {
        return "Comanda{" +
                "ID=" + ID +
                ", Produs=" + Produs +
                ", livrare=" + livrare +
                '}';
    }
}