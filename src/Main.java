import Entitati.*;
import Exceptii.*;
import Interfata.UI;
import Repository.*;
import Servicii.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        // 1️⃣ Citim fișierul settings.properties
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("settings.properties")) {
            props.load(fis);
        } catch (IOException e) {
            System.out.println(" Nu s-a putut citi settings.properties. Se folosesc valori implicite.");
        }

        // 2️⃣ Nume fișiere pentru repo-uri
        String fileProdus = props.getProperty("Products", "produse.txt");
        String fileComanda = props.getProperty("Orders", "comenzi.bin");

        // 3️⃣ Creăm repo-urile
        // Produse în fișier text
        TextFileRepository repoProdus = new TextFileRepository((fileProdus));
        // Comenzi în fișier binar
        BinaryFileRepository<Comanda> repoComanda = new BinaryFileRepository<>(Path.of(fileComanda));

        // 4️⃣ Creăm serviciile
        ServiceProdus serviceProdus = new ServiceProdus(repoProdus);
        ServiceComanda serviceComanda = new ServiceComanda(repoComanda);

        // 5️⃣ Populăm repo-urile doar dacă sunt goale (altfel nu putem porni UI-ul din cauza ID-urilor duplicate)
        for (Produs p : repoProdus.getAll()) {
            System.out.println(p);
        }

        for (Comanda c : repoComanda.getAll()) {
            System.out.println(c);
        }

        // 6️⃣ Pornim UI-ul
        UI ui = new UI(serviceComanda, serviceProdus);
        ui.start();  // <-- acum funcționează perfect
    }
}