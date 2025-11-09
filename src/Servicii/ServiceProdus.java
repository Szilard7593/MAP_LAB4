package Servicii;

import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import Repository.Repo;

import java.util.ArrayList;

public class ServiceProdus {
    public Repo<Produs> repo;
    public ServiceProdus(Repo<Produs> repo) {
        this.repo = repo;
    }

    public void addElement(Produs p) throws IdDuplicatExceptie {
        repo.addElement(p);
    }
    public void deleteElement(Produs p) {
        repo.deleteElement(p);
    }

    public void updateElement(Produs p) {
        repo.updateElement(p);
    }

    public ArrayList<Produs> getAllElements() {
        return repo.getAll();
    }

    public void deletebyID(int id) {
        repo.deleteElementById(id);
    }
    public Produs findById(int id) {
        return repo.findById(id);
    }

    @Override
    public String toString() {
        return "ServiceProdus{" +
                "repo=" + repo +
                '}';
    }
}