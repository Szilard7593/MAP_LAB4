package Entitati;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntitateTest {

    @Test
    void getID() {
        Produs p1 = new Produs(1,"test","test",10);
        assertEquals(1,p1.getID());

    }

    @Test
    void setID() {
        Produs p1 = new Produs(1,"test","test",10);
        p1.setID(2);
        assertEquals(2,p1.getID());

    }

    @Test
    void testToString() {
        Produs p1 = new Produs(1,"test","test",10);
        assertEquals("Produs{ID=1, nume='test', categorie='test', pret=10}",p1.toString());
    }

}