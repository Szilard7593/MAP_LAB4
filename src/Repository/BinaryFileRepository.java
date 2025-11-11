package Repository;

import Entitati.Entitate;
import Exceptii.ExceptiiRepo;
import Exceptii.IdDuplicatExceptie;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class BinaryFileRepository<T extends Entitate> extends Repo<T> {

    private final Path path;

    public BinaryFileRepository(Path path) {
        this.path = path;
        load();
    }

    @SuppressWarnings("unchecked")
    private void load() {
        if (!Files.exists(path)) return; // fișierul va fi creat la prima salvare
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            var list = (ArrayList<T>) in.readObject();
            for (T e : list) super.addElement(e);
        } catch (IOException | ClassNotFoundException | IdDuplicatExceptie e) {
            throw new ExceptiiRepo("Eroare la încărcare binară din: " + path);
        }
    }

    private void persist() {
        try {
            // asigură directorul
            if (path.getParent() != null) Files.createDirectories(path.getParent());
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(
                    path, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING))) {
                out.writeObject(super.getAll()); // scriem întreaga listă
            }
        } catch (IOException e) {
            throw new ExceptiiRepo("Eroare la salvare binară în: " + path);
        }
    }

    // suprascriem toate operațiile ca să persiste automat
    @Override
    public void addElement(T element) throws IdDuplicatExceptie {
        super.addElement(element);
        persist();
    }

    @Override
    public void updateElement(T newElement) {
        super.updateElement(newElement);
        persist();
    }

    @Override
    public void deleteElementById(int id) {
        super.deleteElementById(id);
        persist();
    }

    @Override
    public void deleteElement(T element) {
        super.deleteElement(element);
        persist();
    }


}