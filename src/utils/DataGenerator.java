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
        if (repo.size() >= count) {
            System.out.println("Baza de date contine deja date (" + repo.size() + " produse). Se omite generarea.");
            return;
        }

        Faker faker = new Faker();
        System.out.println("Se genereaza " + count + " produse folosind JavaFaker...");

        for (int i = 1; i <= count; i++) {
            String nume = faker.commerce().productName();
            String categorie = faker.commerce().department();

            int pret = faker.number().numberBetween(10, 5000);

            try {
                int id = repo.size() + 1;

                Produs p = new Produs(id, nume, categorie, pret);
                repo.addElement(p);

            } catch (IdDuplicatExceptie e) {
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
                int idComanda = repoComanda.size() + 1;

                java.util.Date dataLivrare = faker.date().past(360, TimeUnit.DAYS);

                List<Produs> produseComanda = new ArrayList<>();
                int nrProduse = faker.number().numberBetween(1, 6);

                for (int j = 0; j < nrProduse; j++) {
                    int indexProdus = faker.number().numberBetween(0, toateProdusele.size());
                    produseComanda.add(toateProdusele.get(indexProdus));
                }

                Comanda comanda = new Comanda(idComanda, produseComanda, dataLivrare);
                repoComanda.addElement(comanda);

            } catch (IdDuplicatExceptie e) {
                System.out.println("Eroare la generare comanda: " + e.getMessage());
            }
        }
        System.out.println("Generare comenzi completa!");
    }
}
