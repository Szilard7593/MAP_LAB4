package Repository;

import Entitati.Entitate;
import Exceptii.ExceptiiRepo;
import Exceptii.IdDuplicatExceptie;

import java.io.*;
import java.util.ArrayList;

/**
 * Repository generic care salvează entitățile într-un fișier binar,
 * folosind serializarea obiectelor Java.
 */
public class BinaryFileRepository<T extends Entitate> extends Repo<T> {
    private final String fileName;

    public BinaryFileRepository(String fileName) {
        this.fileName = fileName;
        try {
            loadFile();
        } catch (FileNotFoundException e) {
            System.out.println("Initializam un repository binar nou (fisier inexistent): " + fileName);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Eroare la incarcare fisierului binar: " + fileName);
        }
    }

    @Override
    public void addElement(T element) throws IdDuplicatExceptie {
        super.addElement(element);
        try {
            saveFile();
        } catch (IOException e) {
            System.out.println("Eroare la salvarea fișierului binar: " + fileName);
        }
    }

    @Override
    public void deleteElementById(int id) {
        super.deleteElementById(id);
        try {
            saveFile();
        } catch (IOException e) {
            throw new ExceptiiRepo("Eroare la salvarea fișierului binar: " + fileName);
        }
    }

    @Override
    public void updateElement(T element) {
        super.updateElement(element);
        try {
            saveFile();
        } catch (IOException e) {
            throw new ExceptiiRepo("Eroare la salvarea fișierului binar: " + fileName);
        }
    }

    private void loadFile() throws IOException, ClassNotFoundException {
        File file = new File(fileName);
        if (!file.exists()) throw new FileNotFoundException();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            this.elements = (ArrayList<T>) ois.readObject();
        }
    }

    private void saveFile() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.elements);
        }
    }
}
