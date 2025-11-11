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
        Entitate e1 = new Entitate(1) {
        };
        assertEquals("Entitate{ID=1}",e1.toString());
    }
    @Test
    void testEquals() {
        IllegalArgumentException ex = assertThrowsExactly(IllegalArgumentException.class, () -> {
            new Produs(-5, "Laptop", "d,",4);
        });
        assertEquals("ID negativ", ex.getMessage());
    }

}