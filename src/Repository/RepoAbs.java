package Repository;

import Exceptii.IdDuplicatExceptie;

import java.util.List;

public abstract class RepoAbs<T> {
    abstract void addElement(T element) throws IdDuplicatExceptie;
    abstract    void deleteElement(T element);
    abstract void deleteElementById(int id);
    abstract void updateElement(T element);
    abstract T findById(int id);
    abstract List<T> getAll();

}