package Repository;

import Entitati.Produs;
import Exceptii.ExceptiiRepo;
import Exceptii.IdDuplicatExceptie;

import java.io.*;
import java.nio.file.Path;

/**
 * Repository care salvează produsele într-un fișier text (CSV).
 * Datele se încarcă la inițializare și se salvează la fiecare modificare.
 */
public class TextFileRepository extends Repo<Produs> {
    private final String fileName;

    public TextFileRepository(String fileName) {
        this.fileName = fileName;
        try {
            loadFile();
        } catch (FileNotFoundException e) {
            System.out.println("Pornim un repository nou (fisier inexistent): " + fileName);
        } catch (IOException e) {
            throw new ExceptiiRepo("Eroare la citirea fisierului: " + fileName);
        }
    }


    @Override
    public void addElement(Produs element) throws IdDuplicatExceptie {
        super.addElement(element);
        try {
            saveFile();
        } catch (IOException ex) {
            throw new ExceptiiRepo("Eroare la salvarea fisierului text: " + fileName);
        }
    }

    @Override
    public void deleteElementById(int id) {
        super.deleteElementById(id);
        try {
            saveFile();
        } catch (IOException ex) {
            throw new ExceptiiRepo("Eroare la salvarea fisierului text: " + fileName);
        }
    }

    @Override
    public void updateElement(Produs element) {
        super.updateElement(element);
        try {
            saveFile();
        } catch (IOException ex) {
            throw new ExceptiiRepo("Eroare la salvarea fisierului text: " + fileName);
        }
    }

    private void loadFile() throws IOException {
        try (FileReader fr = new FileReader(fileName);
             BufferedReader br = new BufferedReader(fr)) {

            String line = br.readLine();
            while (line != null) {
                var tokens = line.split(",");
                if (tokens.length == 4) {
                    int id = Integer.parseInt(tokens[0]);
                    String categorie = tokens[1];
                    String nume = tokens[2];
                    int pret = Integer.parseInt(tokens[3]);
                    try {
                        this.addElement(new Produs(id, categorie, nume, pret));
                    } catch (IdDuplicatExceptie e) {
                        System.out.println("Id-urile duplicate au fost ignorate, deoarece entitatile deja exista");
                    }
                }
                line = br.readLine();
            }
        }
    }

    private void saveFile() throws IOException {
        try (FileWriter fw = new FileWriter(fileName);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (Produs p : this.elements) {
                bw.write(p.getID() + "," + p.getNume() + "," + p.getCategorie() + "," + p.getPret() + "\r\n");
            }
        }
    }
}
