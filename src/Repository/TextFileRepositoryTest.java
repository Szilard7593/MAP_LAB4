package Repository;

import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextFileRepositoryTest {

    @Test
    void addElement() throws IdDuplicatExceptie {
        String fileName = "test.txt";
        TextFileRepository  textFileRepository = new TextFileRepository(fileName);
        Produs p1 = new Produs(1,"dawd","dawd",1);
        Produs p2 = new Produs(2,"dawd","dawd",2);
        textFileRepository.addElement(p1);
        textFileRepository.addElement(p2);
        List<Produs> l1 = textFileRepository.getAll();
        assertEquals(2, l1.size());
    }

    @Test
    void deleteElementById() throws IdDuplicatExceptie {
        String fileName = "test2.txt";
        TextFileRepository  textFileRepository2 = new TextFileRepository(fileName);
        Produs p1 = new Produs(1,"dawd","dawd",1);
        Produs p2 = new Produs(2,"dawd","dawd",2);
        textFileRepository2.addElement(p1);
        textFileRepository2.addElement(p2);
        List<Produs> l1 = textFileRepository2.getAll();
        assertEquals(2, l1.size());
        textFileRepository2.deleteElementById(1);
        List<Produs> l2 = textFileRepository2.getAll();
        assertEquals(1, l2.size());
    }

    @Test
    void updateElement() throws IdDuplicatExceptie {
        String fileName = "test3.txt";
        TextFileRepository  textFileRepository3 = new TextFileRepository(fileName);
        Produs p1 = new Produs(1,"dawd","dawd",1);
        Produs p2 = new Produs(2,"dawd","dawd",2);
        Produs p3 = new Produs(3,"dawd","dawd",3);
        textFileRepository3.addElement(p1);
        textFileRepository3.addElement(p2);
        textFileRepository3.addElement(p3);
        List<Produs> l1 = textFileRepository3.getAll();
        assertEquals(3, l1.size());
        p3.setNume("John");
        textFileRepository3.updateElement(p3);
        assertEquals("John", p3.getNume());
    }
    //@AfterAll
    //static void deleteFile() throws IOException {
    //    File.
    //}
}