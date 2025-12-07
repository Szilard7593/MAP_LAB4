package Entitati;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.io.Serializable;

@MappedSuperclass
public abstract class Entitate implements Serializable {
    @Id
    public int ID;

    public Entitate(int ID) {
        if  (ID < 0) {
            throw new IllegalArgumentException("ID negativ");
        }
        this.ID = ID;
    }
    public Entitate() {}

    public int getID() {
        return ID;
    }
    
    public void setID(int ID) {
        this.ID = ID;
    }

    @Override
    public String toString() {
        return "Entitate{" +
                "ID=" + ID +
                '}';
    }
}