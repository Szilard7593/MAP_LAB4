package Repository;

import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepoTest {

    @Test
    void addElement() throws IdDuplicatExceptie {
        Repo<Produs> r = new Repo<>();
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        r.addElement(p1);
        r.addElement(p2);
        assertEquals(2,r.size());

        assertThrows(IdDuplicatExceptie.class,()->r.addElement(p1));}

    @Test
    void deleteElement() throws IdDuplicatExceptie {
        Repo<Produs> r = new Repo<>();
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        r.addElement(p1);
        r.addElement(p2);
        r.deleteElement(p1);
        assertEquals(1,r.size());

    }

    @Test
    void deleteElementById() throws IdDuplicatExceptie {Repo<Produs> r = new Repo<>();
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        r.addElement(p1);
        r.addElement(p2);
        r.deleteElementById(2);
        assertEquals(1,r.size());

    }

    @Test
    void findById() throws IdDuplicatExceptie {
        Repo<Produs> r = new Repo<>();
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        r.addElement(p1);
        r.addElement(p2);
        assertEquals(p2,r.findById(2));

        assertNull(r.findById(3));
    }

    @Test
    void updateElement() throws IdDuplicatExceptie {
        Repo<Produs> r = new Repo<>();
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        r.addElement(p1);
        r.addElement(p2);
        p2.setNume("test3");
        r.updateElement(p2);
        assertEquals("test3",r.findById(2).getNume());

    }

    @Test
    void getAll() throws IdDuplicatExceptie {
        Repo<Produs> r = new Repo<>();
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        r.addElement(p1);
        r.addElement(p2);
        assertEquals(2,r.getAll().size());

    }

    @Test
    void testToString() {
        Repo<Produs> r = new Repo<>();
        assertEquals("repository{elements=[]}",r.toString());
    }

    @Test
    void size() {
        Repo<Produs> r = new Repo<>();
        assertEquals(0,r.size());
    }
}