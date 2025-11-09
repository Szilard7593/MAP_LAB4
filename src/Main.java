
import Entitati.Comanda;
import Entitati.Produs;
import Exceptii.ExceptiiUI;
import Exceptii.IdDuplicatExceptie;
import Interfata.UI;
import Repository.Repo;
import Servicii.ServiceComanda;
import Servicii.ServiceProdus;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IdDuplicatExceptie, ExceptiiUI {
        Repo<Produs> repoProdus = new Repo<>();
        Repo<Comanda> repoComanda = new Repo<>();

        ServiceProdus SP = new ServiceProdus(repoProdus);
        ServiceComanda SC =  new ServiceComanda(repoComanda);

        Produs p1 = new Produs(1 , "Lactate", "Iaurt" , 4);
        Produs p2 = new Produs(2 , "Mezeluri", "Salam" , 24);
        Produs p3 = new Produs(3,"Sucuri", "Coca-cola" , 5);
        Produs p4 = new Produs(4,"Proteine" , "Pudra proteica", 180);
        Produs p5 = new Produs(5, "Electronice" , "Iphone",3300);

        repoProdus.addElement(p1);
        repoProdus.addElement(p2);
        repoProdus.addElement(p3);
        repoProdus.addElement(p4);
        repoProdus.addElement(p5);

        List<Produs> produseComanda1 = new ArrayList<>();
        produseComanda1.add(p1);
        produseComanda1.add(p3);
        produseComanda1.add(p5);

        List<Produs> produseComanda2 = new ArrayList<>();
        produseComanda2.add(p1);
        produseComanda2.add(p1);
        produseComanda2.add(p1);
        produseComanda2.add(p2);
        produseComanda2.add(p3);

        List<Produs> produseComanda3 = new ArrayList<>();
        produseComanda3.add(p1);
        produseComanda3.add(p2);
        produseComanda3.add(p5);
        produseComanda3.add(p3);
        produseComanda3.add(p4);

        List<Produs> produseComanda4 = new ArrayList<>();
        produseComanda4.add(p1);
        produseComanda4.add(p3);
        produseComanda4.add(p4);
        produseComanda4.add(p5);

        List<Produs> produseComanda5 = new ArrayList<>();
        produseComanda5.add(p1);
        produseComanda5.add(p2);
        produseComanda5.add(p3);
        produseComanda5.add(p1);
        produseComanda5.add(p2);
        produseComanda5.add(p3);

        Date dataLivrare = new Date();

        Comanda c1 = new Comanda(1,produseComanda1,dataLivrare);
        Comanda c2 = new Comanda(2,produseComanda2,dataLivrare);
        Comanda c3 = new Comanda(3,produseComanda3,dataLivrare);
        Comanda c4 = new Comanda(4,produseComanda4,dataLivrare);
        Comanda c5 = new Comanda(5,produseComanda5,dataLivrare);

        repoComanda.addElement(c1);
        repoComanda.addElement(c2);
        repoComanda.addElement(c3);
        repoComanda.addElement(c4);
        repoComanda.addElement(c5);

        UI ui = new UI(SC, SP);
        ui.start();

    }

}
