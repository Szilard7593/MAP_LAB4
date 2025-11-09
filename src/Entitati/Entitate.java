package Entitati;

public abstract class Entitate {
    public int ID;

    public Entitate(int ID) {
        if  (ID < 0) {
            throw new IllegalArgumentException("ID negativ");
        }
        this.ID = ID;
    }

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