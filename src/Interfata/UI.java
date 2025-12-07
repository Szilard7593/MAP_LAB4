package Interfata;

import Entitati.Comanda;
import Entitati.Produs;
import Exceptii.ExceptiiUI;
import Exceptii.IdDuplicatExceptie;
import Servicii.ServiceComanda;
import Servicii.ServiceProdus;

import java.util.*;

public class UI {
    public ServiceComanda serviceComanda;
    public ServiceProdus serviceProdus;
    public Scanner scanner;

    public UI(ServiceComanda serviceComanda, ServiceProdus serviceProdus) {
        this.serviceComanda = serviceComanda;
        this.serviceProdus = serviceProdus;
        this.scanner = new Scanner(System.in);
    }

    public void start() throws ExceptiiUI, IdDuplicatExceptie {

        boolean running = true;

        while (running) {
            printMeniu();
            int optiune;
            try {
                optiune = scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.nextLine();
                throw new ExceptiiUI("Trebuie introduse numai numere");

            }
            scanner.nextLine();
            switch (optiune) {
                case 1 -> showAllProdus();
                case 2 -> showAllComenzi();
                case 3 -> addProdus();
                case 4 -> addComanda();
                case 5 -> updateProdus();
                case 6 -> updateComanda();
                case 7 -> deleteProdus();
                case 8 -> deleteComanda();
                case 9 -> serviceComanda.afiseazaRapoarteSQL();

                case 0 -> running = false;
                default -> System.out.println("Optiune invalida");
            }

        }
    }

    private void deleteProdus() throws InputMismatchException {
        try {
            System.out.println("Introduceti id-ul produsului pe care doriti sa-l stergeti:");
            int id = scanner.nextInt();
            Produs produs = serviceProdus.findById(id);
            if (produs == null) {
                System.out.println("Produsul nu exista");
                return;
            }

            serviceProdus.deletebyID(id);


        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println(e.getMessage());
        }

    }

    private void deleteComanda() {
        try {
            System.out.println("Introduceti id-ul comencii pe care doriti sa o stergeti:");
            int id = scanner.nextInt();
            if (id <= 0) {
                throw new ExceptiiUI("Id-ul nu poate fi negativ");
            }
            Comanda comanda = serviceComanda.findById(id);
            if (comanda == null) {
                throw new ExceptiiUI("Comanda cu id-ul" + id + "nu exista");
            }
            serviceComanda.deleteComandaByid(id);
        } catch (ExceptiiUI e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Introduceti un numar");
        } catch (Exception e) {
            System.out.println("Eroare la introducerea id-ului");
        }
    }

    private void updateProdus() {
        System.out.println("Id produsului cautat:");
        int id = scanner.nextInt();
        scanner.nextLine();
        Produs produs = serviceProdus.findById(id);
        if (produs == null) {
            System.out.println("Produsul nu exista");
            return;
        }
        System.out.println("Nume produsului:");
        String nume = scanner.nextLine();
        produs.setNume(nume);

        System.out.println("Categorie produsului:");
        String categorie = scanner.nextLine();
        produs.setCategorie(categorie);

        System.out.println("Pret produsului:");
        int pret = scanner.nextInt();
        produs.setPret(pret);

        serviceProdus.updateElement(produs);
        System.out.println("Produsul a fost modificat cu succes!");

    }

    /**
     * Mai pe scurt incercam sa cream mai intai listai de produse,
     * care mai apoi o folosim ca sa cream un obiect nou de tip Comanda, id-ul
     * fiind furnizat din consola
     * Folosim un while, ca sa dam posibilitatea utilizatorului sa adauge cate produse vrea,
     * oprindul print optiune fortata de 0
     */
    private void addComanda() throws ExceptiiUI, IdDuplicatExceptie {
        System.out.println("Introduceti un id-ul pentru comanda:");
        int id;
        try {
            id = scanner.nextInt();
            if (id <= 0) {
                throw new ExceptiiUI("Id-ul nu poate fi negativ");
            }
        } catch (InputMismatchException e) {
            scanner.nextLine();
            throw new ExceptiiUI("Id-ul nu poate fi un string");
        }
        List<Produs> produs = new ArrayList<>();

        Date date = new Date();
        boolean optiune = true;

        while (optiune) {
            System.out.println("Introduceti produsele pe care doriti sa le cumparati:");
            System.out.println("0, Daca produsele sunt finalizate");
            int produsele;
            try {
                produsele = scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.nextLine();
                throw new ExceptiiUI("Introduceti un numar");
            }

            if (produsele == 0) {
                optiune = false;
            }

            Produs produsGasit = serviceProdus.findById(produsele);

            if (produsGasit != null) {
                produs.add(produsGasit);
            }

            if (produs.isEmpty()) {
                return;
            }
        }
        try {
            serviceComanda.addComanda(new Comanda(id, produs, date));
        } catch (IdDuplicatExceptie e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Comanda a fost adauga cu succes! Yuppppppy");

    }


    private void addProdus() throws ExceptiiUI {
        try {
            System.out.println("Introduceti un id:");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Introduceti un nume:");
            String nume = scanner.nextLine();

            System.out.println("Introduceti categoria:");
            String categorie = scanner.nextLine();

            System.out.println("Introduceti pretul:");
            int pret = scanner.nextInt();
            scanner.nextLine();

            serviceProdus.addElement(new Produs(id, nume, categorie, pret));
        } catch (IdDuplicatExceptie e) {
            System.out.println(e.getMessage());

        }

    }

    private void showAllComenzi() {
        serviceComanda.getAllElements().forEach(System.out::println);
    }

    private void showAllProdus() {
        serviceProdus.getAllElements().forEach(System.out::println);
    }

    private void printMeniu() {
        System.out.println("1.Toate produsele");
        System.out.println("2.Toate comenzile");
        System.out.println("3.Adaugare produs");
        System.out.println("4.Adaugare comanda");
        System.out.println("5.Update la un produs");
        System.out.println("6.Update la o comanda");
        System.out.println("7.Stergere produs");
        System.out.println("8.Stergere comanda");
        System.out.println("9.Rapoarte Sql");
    }

    private void updateComanda() {
        try {
            System.out.println("Introduceti ID-ul comenzii pe care doriti sa o modificati:");
            int id = scanner.nextInt();
            scanner.nextLine();

            Comanda comanda = serviceComanda.findById(id);
            if (comanda == null) {
                System.out.println("Comanda nu exista!");
                return;
            }

            // Display existing products in the order
            System.out.println("Produsele actuale din comanda:");
            comanda.getProdus().forEach(System.out::println);

            // Ask if user wants to modify products
            System.out.println("Doriti sa modificati lista de produse? (da/nu)");
            String raspuns = scanner.nextLine().trim().toLowerCase();

            if (raspuns.equals("da")) {
                List<Produs> produseNoi = new ArrayList<>();

                boolean adaugare = true;
                while (adaugare) {
                    System.out.println("Introduceti ID-ul produsului dorit (0 pentru a opri):");
                    int idProdus = scanner.nextInt();
                    scanner.nextLine();

                    if (idProdus == 0) {
                        adaugare = false;
                    } else {
                        Produs produsGasit = serviceProdus.findById(idProdus);
                        if (produsGasit != null) {
                            produseNoi.add(produsGasit);
                            System.out.println("Produs adaugat: " + produsGasit.getNume());
                        } else {
                            System.out.println("Produsul cu acest ID nu exista!");
                        }
                    }
                }

                if (!produseNoi.isEmpty()) {
                    comanda.setProdus(produseNoi);
                    serviceComanda.updateComanda(comanda);

                }}} catch (Exception e) {
            System.out.println(e.getMessage());
        }

            }
    }



