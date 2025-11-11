package Repository;

import Entitati.Entitate;
import Exceptii.IdDuplicatExceptie;

import java.util.List;

public interface RepoAbs<T extends Entitate> {
    void addElement(T element) throws IdDuplicatExceptie;
    void deleteElement(T element);
    void deleteElementById(int id);
    void updateElement(T element);
    T findById(int id);
    List<T> getAll();
    void size();

}