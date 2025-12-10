package Entitati;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.io.Serializable;
import java.util.List;
@Entity
@Table(name = "orders")
public class Comanda extends Entitate implements Serializable {

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinTable(
            name = "order_items",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    public List<Produs> Produs;
    public Date livrare;

    public Comanda(int ID, List<Produs> Produs, Date livrare) {
        super(ID);
        this.Produs = (Produs == null) ? new ArrayList<>() : Produs;
        this.livrare = livrare;
    }
    //obligat de hibernate
    //TODO de ce?
    //Pentru Hibernate foloseste reflection, ceea ce cere un constructor fara argumente
    //
    public Comanda() {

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