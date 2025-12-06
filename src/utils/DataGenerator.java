package utils;

import Entitati.Comanda;
import Entitati.Produs;
import Repository.Repo;
import Exceptii.IdDuplicatExceptie;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class DataGenerator {

    public static void generateRandomProducts(int count, Repo<Produs> repo) {
        // Dacă baza de date are deja date suficiente, nu mai generăm altele
        if (repo.size() >= count) {
            System.out.println("Baza de date contine deja date (" + repo.size() + " produse). Se omite generarea.");
            return;
        }

        Faker faker = new Faker();
        System.out.println("Se genereaza " + count + " produse folosind JavaFaker...");

        for (int i = 1; i <= count; i++) {
            // Generăm date realiste
            String nume = faker.commerce().productName();
            String categorie = faker.commerce().department();

            // Faker generează prețul ca String, deci îl convertim, sau folosim numberBetween
            int pret = faker.number().numberBetween(10, 5000);

            try {
                // Presupunem că ID-urile sunt secvențiale pentru simplitate
                // Într-un scenariu real, am căuta max(id) din baza de date + 1
                int id = repo.size() + 1;

                Produs p = new Produs(id, nume, categorie, pret);
                repo.addElement(p);

            } catch (IdDuplicatExceptie e) {
                // Dacă generăm un ID care există (puțin probabil cu logica de sus), îl ignorăm
                System.out.println("Conflict ID la generare: " + e.getMessage());
            }
        }
        System.out.println("Generare completa!");
    }
    public static void generateRandomOrders(int count, Repo<Comanda> repoComanda, Repo<Produs> repoProdus) {
        if (repoComanda.size() >= count) {
            System.out.println("Comenzile exista deja in baza de date. Se omite generarea.");
            return;
        }

        List<Produs> toateProdusele = repoProdus.getAll();
        if (toateProdusele.isEmpty()) {
            System.out.println("Nu exista produse pentru a crea comenzi! Generati intai produse.");
            return;
        }

        Faker faker = new Faker();
        System.out.println("Se genereaza " + count + " comenzi...");

        for (int i = 1; i <= count; i++) {
            try {
                // 1. Generam un ID secvential
                int idComanda = repoComanda.size() + 1;

                // 2. Generam o data aleatorie in trecut (ex: ultimele 30 zile)
                java.util.Date dataLivrare = faker.date().past(90, TimeUnit.DAYS);

                // 3. Alegem produse aleatorii pentru aceasta comanda
                List<Produs> produseComanda = new ArrayList<>();
                // Fiecare comanda va avea intre 1 si 5 produse
                int nrProduse = faker.number().numberBetween(1, 6);

                for (int j = 0; j < nrProduse; j++) {
                    // Alegem un index random din lista de produse existente
                    int indexProdus = faker.number().numberBetween(0, toateProdusele.size());
                    produseComanda.add(toateProdusele.get(indexProdus));
                }

                // 4. Cream si salvam comanda
                Comanda comanda = new Comanda(idComanda, produseComanda, dataLivrare);
                repoComanda.addElement(comanda);

            } catch (IdDuplicatExceptie e) {
                System.out.println("Eroare la generare comanda: " + e.getMessage());
            }
        }
        System.out.println("Generare comenzi completa!");
    }
}
