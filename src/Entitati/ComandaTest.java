package Entitati;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ComandaTest {

    @Test
    void getProdus() {
        Produs p1 = new Produs(1 , "Lactate", "Iaurt" , 4);
        Produs p2 = new Produs(2 , "Mezeluri", "Salam" , 24);
        Produs p3 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        produse.add(p3);
        Comanda comanda = new Comanda(1,produse,null);
        assertEquals(produse,comanda.getProdus());

    }

    @Test
    void setProdus() {
        Produs p1 = new Produs(1 , "Lactate", "Iaurt" , 4);
        Produs p2 = new Produs(2 , "Mezeluri", "Salam" , 24);
        Produs p3 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse = new ArrayList<>();
        Produs p4 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse2 = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        produse.add(p3);
        Comanda comanda = new Comanda(1,produse,null);
        comanda.setProdus(produse2);
        assertEquals(produse2,comanda.getProdus());

    }

    @Test
    void getLivrare() {
        Produs p1 = new Produs(1 , "Lactate", "Iaurt" , 4);
        Produs p2 = new Produs(2 , "Mezeluri", "Salam" , 24);
        Produs p3 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse = new ArrayList<>();
        Produs p4 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse2 = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        produse.add(p3);
        Comanda comanda = new Comanda(1,produse,null);
        assertNull(comanda.getLivrare());

    }

    @Test
    void setLivrare() {
        Produs p1 = new Produs(1 , "Lactate", "Iaurt" , 4);
        Produs p2 = new Produs(2 , "Mezeluri", "Salam" , 24);
        Produs p3 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse = new ArrayList<>();
        Produs p4 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse2 = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        produse.add(p3);
        Comanda comanda = new Comanda(1,produse,null);

        comanda.setLivrare(new Date());
        assertEquals(new Date(),comanda.getLivrare());

    }

    @Test
    void testToString() {
        Produs p1 = new Produs(1 , "Lactate", "Iaurt" , 4);
        Produs p2 = new Produs(2 , "Mezeluri", "Salam" , 24);
        Produs p3 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse = new ArrayList<>();
        Produs p4 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        List<Produs> produse2 = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        produse.add(p3);
        Comanda comanda = new Comanda(1,produse,null);
        assertEquals("Comanda{ID=1, Produs=[Produs{ID=1, nume='Lactate', categorie='Iaurt', pret=4}, Produs{ID=2, nume='Mezeluri', categorie='Salam', pret=24}, Produs{ID=3, nume='Sucuri', categorie='Coca-cola', pret=5}], livrare=null}",comanda.toString());




    }
}