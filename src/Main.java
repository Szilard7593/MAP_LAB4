import Entitati.*;
import Exceptii.*;
import Repository.*;
import Servicii.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        // 1️⃣ Citim fișierul settings.properties
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("settings.properties")) {
            props.load(fis);
        } catch (IOException e) {
            System.out.println("⚠️ Nu s-a putut citi settings.properties. Se folosesc valori implicite.");
        }

        // 2️⃣ Preluăm valorile din fișier (sau fallback default)
        String fileProdus = props.getProperty("Products", "produse.txt");
        String fileComanda = props.getProperty("Orders", "comenzi.bin");

        // ⚡ Folosim explicit TextFileRepository pentru produse
        TextFileRepository repoProdus = new TextFileRepository(fileProdus);

        // ⚡ Folosim explicit BinaryFileRepository pentru comenzi
        BinaryFileRepository<Comanda> repoComanda = new BinaryFileRepository<>(fileComanda);

        // 3️⃣ Inițializăm serviciile
        ServiceProdus serviceProdus = new ServiceProdus(repoProdus);
        ServiceComanda serviceComanda = new ServiceComanda(repoComanda);

        // 4️⃣ Adăugăm 5 produse
        Produs p1 = new Produs(1, "Lactate", "Iaurt", 5);
        Produs p2 = new Produs(2, "Mezeluri", "Salam", 22);
        Produs p3 = new Produs(3, "Bauturi", "Cola", 6);
        Produs p4 = new Produs(4, "Fructe", "Mere", 3);
        Produs p5 = new Produs(5, "Electronice", "Casti", 150);

        try {
            serviceProdus.addElement(p1);
            serviceProdus.addElement(p2);
            serviceProdus.addElement(p3);
            serviceProdus.addElement(p4);
            serviceProdus.addElement(p5);
        } catch (IdDuplicatExceptie e) {
            System.out.println("⚠️ Produs duplicat: " + e.getMessage());
        }

        // 5️⃣ Creăm 5 comenzi diferite
        Date azi = new Date();
        List<Produs> list1 = Arrays.asList(p1, p3);
        List<Produs> list2 = Arrays.asList(p2, p4, p5);
        List<Produs> list3 = Arrays.asList(p1, p2, p3);
        List<Produs> list4 = Arrays.asList(p4, p5);
        List<Produs> list5 = Arrays.asList(p1, p2, p3, p4, p5);

        Comanda c1 = new Comanda(1, list1, azi);
        Comanda c2 = new Comanda(2, list2, azi);
        Comanda c3 = new Comanda(3, list3, azi);
        Comanda c4 = new Comanda(4, list4, azi);
        Comanda c5 = new Comanda(5, list5, azi);

        try {
            serviceComanda.addComanda(c1);
            serviceComanda.addComanda(c2);
            serviceComanda.addComanda(c3);
            serviceComanda.addComanda(c4);
            serviceComanda.addComanda(c5);
        } catch (IdDuplicatExceptie e) {
            System.out.println("Comandă duplicată: " + e.getMessage());
        }

        // 6️⃣ Afișăm datele pentru verificare
        System.out.println("=== PRODUSE (text) ===");
        for (Produs p : serviceProdus.getAllElements()) {
            System.out.println(p);
        }

        System.out.println("\n=== COMENZI (binar) ===");
        for (Comanda c : serviceComanda.getAllElements()) {
            System.out.println(c);
        }

        // 7️⃣ Pornește UI (opțional
    }}