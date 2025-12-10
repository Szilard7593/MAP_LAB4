import Entitati.*;
import Exceptii.*;
import Interfata.UI;
import Repository.*;
import Servicii.*;
import javafx.application.Application;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("settings.properties")) {
            props.load(fis);
        } catch (IOException e) {
            System.out.println(" Nu s-a putut citi settings.properties. Se folosesc valori implicite.");
        }

        String fileProdus = props.getProperty("Products", "produse.txt");
        String fileComanda = props.getProperty("Orders", "comenzi.bin");
        String repoType = props.getProperty("RepositoryComanda", "memory").toLowerCase();
        String repoType2 = props.getProperty("RepositoryProdus", "text").toLowerCase();

        String appMode = props.getProperty("AppMode", "console").toLowerCase();

        if (appMode.equals("console")) {

            Repo<Produs> produsRepo = switch (repoType2) {
                case "memory" -> new Repo<>();
                case "binary" -> new BinaryFileRepository<>(Path.of(fileProdus));
                case "text" -> new TextFileRepository(fileProdus);
                case "database", "sql" -> new SQLRepository(fileProdus);
                case "hibernate" -> new HibernateRepo<>(Produs.class);
                case "nosql", "redis" -> new RedisRepository<>(Produs.class);
                default -> throw new IllegalArgumentException("Tip repo necunoscut pentru produse: " + repoType2);
            };

            Repo<Comanda> comandaRepo = switch (repoType) {
                case "memory" -> new Repo<>();
                case "binary" -> new BinaryFileRepository<>(Path.of(fileComanda));
                case "database", "sql" -> new SQLRepository_C(fileProdus);
                case "hibernate" -> new HibernateRepo<>(Comanda.class);
                case "nosql", "redis" -> new RedisRepository<>(Comanda.class);
                default -> throw new IllegalArgumentException("Tip repo necunoscut pentru comenzi: " + repoType);
            };

            if (produsRepo.size() < 100) {
                utils.DataGenerator.generateRandomProducts(100, produsRepo);
            }

            if (comandaRepo.size() < 100) {
                utils.DataGenerator.generateRandomOrders(100, comandaRepo, produsRepo);
            }



            ServiceComanda serviceComanda = new ServiceComanda(comandaRepo);
            ServiceProdus serviceProdus = new ServiceProdus(produsRepo);

            UI ui = new UI(serviceComanda, serviceProdus);
            ui.start();
        }
        else {
            Application.launch(GUI.class);
        }


        //Application.launch(GUI.class, args);

        /*
        TextFileRepository repoProdus = new TextFileRepository((fileProdus));
        BinaryFileRepository<Comanda> repoComanda = new BinaryFileRepository<>(Path.of(fileComanda));

        ServiceComanda serviceComanda = new ServiceComanda(repoComanda);
        ServiceProdus serviceProdus = new ServiceProdus(repoProdus);

        UI ui = new UI(serviceComanda, serviceProdus);
        ui.start();

         */
    }
}