
package Servicii;

import Entitati.Comanda;
import Exceptii.IdDuplicatExceptie;
import Repository.Repo;

import java.util.ArrayList;

public class ServiceComanda {
    public Repo<Comanda> repo;

    public ServiceComanda(Repo<Comanda> repo) {
        this.repo = repo;
    }

    public void addComanda(Comanda comanda) throws IdDuplicatExceptie {
        repo.addElement(comanda);
    }

    public void deleteComanda(Comanda comanda)
    {
        repo.deleteElement(comanda);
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
}
