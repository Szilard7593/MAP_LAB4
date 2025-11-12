package Repository;

import Entitati.Comanda;
import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletionService;

import static org.junit.jupiter.api.Assertions.*;

class BinaryFileRepositoryTest {

    @Test
    void addElement() throws IdDuplicatExceptie {
        String fileName = "test.bin";
        BinaryFileRepository<Comanda> bc = new BinaryFileRepository<>(Path.of(fileName));
        Produs p1 = new Produs(1, "d", "d" , 1);
        Produs p2 = new Produs(2, "d", "d" , 1);
        List<Produs> produs = new ArrayList<>();
        produs.add(p1);
        produs.add(p2);
        Comanda c1 = new Comanda(1 , produs, null);
        Comanda c2 = new Comanda(2 , produs, null);
        bc.addElement(c1);
        bc.addElement(c2);
        List<Comanda> allComenzi = bc.getAll();
        assertEquals(2, allComenzi.size());
    }

    @Test
    void updateElement() throws IdDuplicatExceptie {
        String fileName = "test.bin";
        BinaryFileRepository<Comanda> bc = new BinaryFileRepository<>(Path.of(fileName));

        Produs p1 = new Produs(3, "A", "desc", 10);
        List<Produs> produse = new ArrayList<>();
        produse.add(p1);
        Comanda c1 = new Comanda(1, produse, null);

        Produs p2 = new Produs(4, "B", "updated", 20);
        List<Produs> produseNoi = new ArrayList<>();
        produseNoi.add(p2);
        Comanda c1Updated = new Comanda(1, produseNoi, null);

        bc.updateElement(c1Updated);

        List<Comanda> allComenzi = bc.getAll();
        assertEquals(2, allComenzi.size());

        Comanda updated = allComenzi.get(0);
        assertEquals(1, updated.getID());
        assertEquals("B", updated.getProdus().get(0).getNume());
    }

    @Test
    void deleteElementById() throws IdDuplicatExceptie {

        String fileName = "test2.bin";
        BinaryFileRepository<Comanda> b1c = new BinaryFileRepository<>(Path.of(fileName));
        Comanda c100 = new Comanda(100, null, null);
        Comanda c200 = new Comanda(200, null, null);
        b1c.addElement(c100);
        b1c.addElement(c200);
        b1c.deleteElementById(c100.getID());
        List<Comanda> allComenzi = b1c.getAll();
        assertEquals(1, allComenzi.size());
    }

    @Test
    void deleteElement() throws IdDuplicatExceptie {
        String fileName = "test1.bin";
        BinaryFileRepository<Comanda> nm = new BinaryFileRepository<>(Path.of(fileName));
        Comanda c1000 = new Comanda(1000, null, null);
        nm.addElement(c1000);
        nm.deleteElement(c1000);
        assertEquals(0, nm.getAll().size());
    }
}