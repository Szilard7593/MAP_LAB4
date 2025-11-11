package Servicii;

import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import Repository.Repo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceProdusTest {

    @Test
    void addElement() throws IdDuplicatExceptie {
        ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        serviceProdus.addElement(p1);
        assertEquals(1,serviceProdus.repo.size());
    }

    @Test
    void deleteElement() throws IdDuplicatExceptie {
        ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        serviceProdus.addElement(p1);
        serviceProdus.deleteElement(p1);
        assertEquals(0,serviceProdus.repo.size());

    }

    @Test
    void updateElement() throws IdDuplicatExceptie {ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        Produs p2 = new Produs(2 , "dawd2" , "dawd2" , 2);
        serviceProdus.addElement(p1);
        p2.setNume("Laid");
        serviceProdus.updateElement(p1);
        assertEquals(p1,serviceProdus.findById(1));

    }

    @Test
    void getAllElements() throws IdDuplicatExceptie {
        ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        serviceProdus.addElement(p1);
        assertEquals(1,serviceProdus.getAllElements().size());


    }

    @Test
    void deletebyID() throws IdDuplicatExceptie {
        ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        serviceProdus.addElement(p1);
        serviceProdus.deletebyID(1);
        assertEquals(0,serviceProdus.repo.size());

    }

    @Test
    void findById() throws IdDuplicatExceptie {
        ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        Produs p2 = new Produs(2 , "dawd2" , "dawd2" , 2);
        serviceProdus.addElement(p1);
        assertEquals(p1,serviceProdus.findById(1));
    }
    @Test
    void toStringTest() throws IdDuplicatExceptie {
        ServiceProdus serviceProdus = new ServiceProdus(new Repo<Produs>());
        Produs p1 = new Produs(1 , "dawd" , "dawd" , 1);
        serviceProdus.addElement(p1);
        assertEquals("ServiceProdus{repo=repository{elements=[Produs{ID=1, nume='dawd', categorie='dawd', pret=1}]}}",serviceProdus.toString());


    }
}