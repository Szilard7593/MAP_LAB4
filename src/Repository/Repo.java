package Repository;

import Entitati.Entitate;
import Exceptii.IdDuplicatExceptie;

import java.util.ArrayList;

public abstract class Repo<T extends Entitate> extends RepoAbs<T> {
    public ArrayList<T> elements;

    public Repo() {
        this.elements = new ArrayList<>();
    }

    public void addElement(T element) throws IdDuplicatExceptie {
        for (T e : elements) {
            if (e.getID() == element.getID()) {
                throw new IdDuplicatExceptie("Elementul deja exista");
            }
        }
        elements.add(element);
    }


    public void deleteElement(Integer id) {
        for (int i = 0; i < elements.size(); i++) {
            if (elements.get(i).getID() == id) {
                elements.remove(i);
                i--;
            }
        }
    }

    public void deleteElement(T element) {
        elements.remove(element);
    }

    public void deleteElementById(int id) {
        for (int i = 0; i < elements.size(); i++) {
            if (elements.get(i).getID() == id) {
                elements.remove(i);
            }
        }
    }

    public T findById(int id) {
        for (T element : elements) {
            if (element.getID() == id) {
                return element;
            }
        }
        return null;
    }

    public void updateElement(T newElement) {
        for (int i = 0; i < elements.size(); i++) {
            if (elements.get(i).getID() == newElement.getID()) {
                elements.set(i, newElement);
                return;
            }
        }
    }

    public ArrayList<T> getAll() {
        return new ArrayList<>(elements);
    }

    @Override
    public String toString() {
        return "repository{" +
                "elements=" + elements +
                '}';
    }

}