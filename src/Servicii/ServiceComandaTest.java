package Servicii;

import Entitati.Comanda;
import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import Repository.Repo;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServiceComandaTest {

    @Test
    void addComanda() throws IdDuplicatExceptie {
        ServiceComanda serviceComanda = new ServiceComanda( new Repo<Comanda>());
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        Comanda c1 = new Comanda(1,produse,null);
        serviceComanda.addComanda(c1);
        assertEquals(1,serviceComanda.repo.size());
    }

    @Test
    void getAllElements() throws IdDuplicatExceptie {
        ServiceComanda serviceComanda = new ServiceComanda( new Repo<Comanda>());
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        Comanda c1 = new Comanda(1,produse,null);
        serviceComanda.addComanda(c1);
        assertEquals(1,serviceComanda.getAllElements().size());
    }

    @Test
    void updateComanda() throws IdDuplicatExceptie {
        ServiceComanda serviceComanda = new ServiceComanda( new Repo<Comanda>());
        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        Comanda c1 = new Comanda(1,produse,null);

        serviceComanda.addComanda(c1);
        c1.setID(3);
        serviceComanda.updateComanda(c1);
        assertEquals(3,serviceComanda.findById(3).getID());

    }

    @Test
    void deleteComandaByid() throws IdDuplicatExceptie {
        ServiceComanda serviceComanda = new ServiceComanda( new Repo<Comanda>());

        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        Comanda c1 = new Comanda(1,produse,null);

        serviceComanda.addComanda(c1);
        serviceComanda.deleteComandaByid(1);
        assertEquals(0,serviceComanda.repo.size());
    }

    @Test
    void findById() throws IdDuplicatExceptie {
        ServiceComanda serviceComanda = new ServiceComanda( new Repo<Comanda>());

        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        Comanda c1 = new Comanda(1,produse,null);

        serviceComanda.addComanda(c1);
        assertEquals(c1,serviceComanda.findById(1));
    }

    @Test
    void tocomString(){
        ServiceComanda serviceComanda = new ServiceComanda( new Repo<Comanda>());

        Produs p1 = new Produs(1,"test","test",10);
        Produs p2 = new Produs(2,"test2","test2",11);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        produse.add(p2);
        Comanda c1 = new Comanda(1,produse,null);

        assertEquals("ServiceComanda{repo=repository{elements=[]}}",serviceComanda.toString());


    }
}