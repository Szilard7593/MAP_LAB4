
package Servicii;

import Entitati.Comanda;
import Exceptii.IdDuplicatExceptie;
import Repository.Repo;
import Repository.SQLRepository_C;

import java.util.ArrayList;

public class ServiceComanda {
    public Repo<Comanda> repo;

    public ServiceComanda(Repo<Comanda> repo) {
        this.repo = repo;
    }

    public void addComanda(Comanda comanda) throws IdDuplicatExceptie {
        repo.addElement(comanda);
    }

    public ArrayList<Comanda> getAllElements()
    {
        return repo.getAll();
    }

    public void updateComanda(Comanda comanda)
    {
        repo.updateElement(comanda);
    }

    public void deleteComandaByid(int id)
    {
        repo.deleteElementById(id);
    }

    @Override
    public String toString() {
        return "ServiceComanda{" +
                "repo=" + repo +
                '}';
    }

    public Comanda findById(int id) {
        return repo.findById(id);
    }
    public void afiseazaRapoarteSQL() {
        // Verificam daca folosim baza de date
        if (!(repo instanceof SQLRepository_C)) {
            System.out.println("Rapoartele merg doar pe baza de date!");
            return;
        }

        SQLRepository_C sqlRepo = (SQLRepository_C) repo;

        System.out.println("\nCategorie");
        ArrayList<String> rap1 = sqlRepo.raportCategorii();
        for (String linie : rap1) {
            System.out.println(linie);
        }

        System.out.println("\nLuni Probitabile");
        ArrayList<String> rap2 = sqlRepo.raportLuni();
        for (String linie : rap2) {
            System.out.println(linie);
        }

        System.out.println("\nCele mai vandute produse");
        ArrayList<String> rap3 = sqlRepo.raportProduse();
        for (String linie : rap3) {
            System.out.println(linie);
        }
    }
}
