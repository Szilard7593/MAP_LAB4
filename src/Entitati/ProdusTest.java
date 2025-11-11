package Entitati;

import static org.junit.jupiter.api.Assertions.*;

class ProdusTest {

    @org.junit.jupiter.api.Test
    void getNume() {
        Produs produs = new Produs(1,"test","test",10);
        assertEquals("test",produs.getNume());
    }

    @org.junit.jupiter.api.Test
    void setNume() {
        Produs produs = new Produs(1,"test","test",10);
        produs.setNume("test2");
        assertEquals("test2",produs.getNume());
    }

    @org.junit.jupiter.api.Test
    void getCategorie() {
        Produs produs = new Produs(1,"test","test",10);
        assertEquals("test",produs.getCategorie());
    }

    @org.junit.jupiter.api.Test
    void setCategorie() {
        Produs produs = new Produs(1,"test","test",10);
        produs.setCategorie("test2");
        assertEquals("test2",produs.getCategorie());
    }

    @org.junit.jupiter.api.Test
    void getPret() {
        Produs produs = new Produs(1,"test","test",10);
        assertEquals(10,produs.getPret());
    }

    @org.junit.jupiter.api.Test
    void setPret() {
        Produs produs = new Produs(1,"test","test",10);
        produs.setPret(11);
        assertEquals(11,produs.getPret());
    }

    @org.junit.jupiter.api.Test
    void testToString() {
        Produs produs = new Produs(1,"test","test",10);
        assertEquals("Produs{ID=1, nume='test', categorie='test', pret=10}",produs.toString());
    }
}