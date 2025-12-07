

import Entitati.Comanda;
import Entitati.Produs;
import Repository.*;
import Servicii.ServiceComanda;
import Servicii.ServiceProdus;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class GUI extends Application {

    private ServiceProdus serviceProdus;
    private ServiceComanda serviceComanda;

    // Tabelele grafice
    private TableView<Produs> tableProduse = new TableView<>();
    private TableView<Comanda> tableComenzi = new TableView<>();
    private TextArea textRapoarte = new TextArea();

    @Override
    public void start(Stage stage) {
        // 1. Inițializăm serviciile (la fel ca in Main, dar pentru GUI)
        initServices();

        // 2. Construim Tab-urile
        TabPane tabPane = new TabPane();

        Tab tab1 = new Tab("Produse", createProduseLayout());
        tab1.setClosable(false);

        Tab tab2 = new Tab("Comenzi", createComenziLayout());
        tab2.setClosable(false);

        Tab tab3 = new Tab("Rapoarte", createRapoarteLayout());
        tab3.setClosable(false);

        tabPane.getTabs().addAll(tab1, tab2, tab3);

        // 3. Scena principală
        Scene scene = new Scene(tabPane, 900, 600);
        stage.setTitle("Magazin Management (JavaFX)");
        stage.setScene(scene);
        stage.show();
    }

    // --- TAB 1: PRODUSE ---
    private VBox createProduseLayout() {
        // Coloane Tabel
        TableColumn<Produs, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("ID"));

        TableColumn<Produs, String> colNume = new TableColumn<>("Nume");
        colNume.setCellValueFactory(new PropertyValueFactory<>("nume"));

        TableColumn<Produs, String> colCat = new TableColumn<>("Categorie");
        colCat.setCellValueFactory(new PropertyValueFactory<>("categorie"));

        TableColumn<Produs, Integer> colPret = new TableColumn<>("Pret");
        colPret.setCellValueFactory(new PropertyValueFactory<>("pret"));

        tableProduse.getColumns().addAll(colId, colNume, colCat, colPret);
        refreshProduse();

        // Formular Adaugare
        TextField txtId = new TextField(); txtId.setPromptText("ID");
        TextField txtNume = new TextField(); txtNume.setPromptText("Nume");
        TextField txtCat = new TextField(); txtCat.setPromptText("Categorie");
        TextField txtPret = new TextField(); txtPret.setPromptText("Pret");

        Button btnAdd = new Button("Adauga");
        btnAdd.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                int pret = Integer.parseInt(txtPret.getText());
                serviceProdus.addElement(new Produs(id, txtNume.getText(), txtCat.getText(), pret));
                refreshProduse();
                clearFields(txtId, txtNume, txtCat, txtPret);
            } catch (Exception ex) {
                showAlert("Eroare", "Date invalide: " + ex.getMessage());
            }
        });

        Button btnDelete = new Button("Sterge Selectia");
        btnDelete.setOnAction(e -> {
            Produs selected = tableProduse.getSelectionModel().getSelectedItem();
            if (selected != null) {
                serviceProdus.deletebyID(selected.getID());
                refreshProduse();
            }
        });

        HBox controls = new HBox(10, txtId, txtNume, txtCat, txtPret, btnAdd, btnDelete);
        controls.setPadding(new Insets(10));

        VBox layout = new VBox(10, tableProduse, controls);
        layout.setPadding(new Insets(10));
        return layout;
    }

    // --- TAB 2: COMENZI ---
    private VBox createComenziLayout() {
        TableColumn<Comanda, Integer> colId = new TableColumn<>("ID Comanda");
        colId.setCellValueFactory(new PropertyValueFactory<>("ID"));

        TableColumn<Comanda, String> colData = new TableColumn<>("Data");
        colData.setCellValueFactory(new PropertyValueFactory<>("livrare"));

        // Coloana speciala pentru a arata produsele din comanda
        TableColumn<Comanda, String> colProduse = new TableColumn<>("Produse");
        colProduse.setCellValueFactory(cellData -> {
            Comanda c = cellData.getValue();
            return new SimpleStringProperty(c.getProdus().size() + " produse");
        });

        tableComenzi.getColumns().addAll(colId, colData, colProduse);
        refreshComenzi();

        // Controale
        TextField txtId = new TextField(); txtId.setPromptText("ID Comanda");
        TextField txtProduseIds = new TextField();
        txtProduseIds.setPromptText("ID-uri Produse (ex: 1,5,10)");
        txtProduseIds.setMinWidth(200);

        Button btnAdd = new Button("Adauga Comanda");
        btnAdd.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String[] ids = txtProduseIds.getText().split(",");
                List<Produs> produseComanda = new ArrayList<>();

                for (String sId : ids) {
                    Produs p = serviceProdus.findById(Integer.parseInt(sId.trim()));
                    if (p != null) produseComanda.add(p);
                }

                if (produseComanda.isEmpty()) {
                    showAlert("Eroare", "Niciun produs valid gasit!");
                    return;
                }

                serviceComanda.addComanda(new Comanda(id, produseComanda, new java.util.Date()));
                refreshComenzi();
                txtId.clear();
                txtProduseIds.clear();
            } catch (Exception ex) {
                showAlert("Eroare", "Date invalide: " + ex.getMessage());
            }
        });

        HBox controls = new HBox(10, txtId, txtProduseIds, btnAdd);
        controls.setPadding(new Insets(10));

        VBox layout = new VBox(10, tableComenzi, controls);
        layout.setPadding(new Insets(10));
        return layout;
    }

    // --- TAB 3: RAPOARTE ---
    private VBox createRapoarteLayout() {
        textRapoarte.setEditable(false);
        textRapoarte.setStyle("-fx-font-family: 'monospaced';");

        Button btnRap1 = new Button("Raport Categorii");
        btnRap1.setOnAction(e -> afiseazaRaport(1));

        Button btnRap2 = new Button("Luni Profitabile");
        btnRap2.setOnAction(e -> afiseazaRaport(2));

        Button btnRap3 = new Button("Top Produse");
        btnRap3.setOnAction(e -> afiseazaRaport(3));

        HBox menu = new HBox(10, btnRap1, btnRap2, btnRap3);
        menu.setPadding(new Insets(10));

        return new VBox(10, menu, textRapoarte);
    }

    private void afiseazaRaport(int tip) {
        textRapoarte.clear();
        if (serviceComanda.repo instanceof SQLRepository_C) {
            SQLRepository_C sqlRepo = (SQLRepository_C) serviceComanda.repo;
            ArrayList<String> linii = switch (tip) {
                case 1 -> sqlRepo.raportCategorii();
                case 2 -> sqlRepo.raportLuni();
                case 3 -> sqlRepo.raportProduse();
                default -> new ArrayList<>();
            };
            linii.forEach(l -> textRapoarte.appendText(l + "\n"));
        } else {
            textRapoarte.setText("Rapoartele sunt disponibile doar in modul Database (SQL)!");
        }
    }

    // --- UTILS ---
    private void refreshProduse() {
        ObservableList<Produs> data = FXCollections.observableArrayList(serviceProdus.getAllElements());
        tableProduse.setItems(data);
    }

    private void refreshComenzi() {
        ObservableList<Comanda> data = FXCollections.observableArrayList(serviceComanda.getAllElements());
        tableComenzi.setItems(data);
    }

    private void clearFields(TextInputControl... fields) {
        for (TextInputControl f : fields) f.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    // Această metodă duplică logica din Main.java pentru a asigura că GUI-ul funcționează independent
    private void initServices() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("settings.properties")) {
            props.load(fis);
        } catch (IOException e) {
            System.out.println("Eroare properties: " + e.getMessage());
        }

        String fileProdus = props.getProperty("Products", "produse.db");
        String repoType = props.getProperty("RepositoryProdus", "text").toLowerCase();

        // 1. Repo Produse
        Repo<Produs> produsRepo;
        if (repoType.contains("database") || repoType.contains("sql")) {
            produsRepo = new SQLRepository(fileProdus);
            if (produsRepo.size() == 0) utils.DataGenerator.generateRandomProducts(100, produsRepo);
        } else if (repoType.equals("binary")) {
            produsRepo = new BinaryFileRepository<>(Path.of(fileProdus));
        }else if (repoType.equals("hibernate")) {
            produsRepo = new HibernateRepo<>(Produs.class);
        }
        else {
            produsRepo = new TextFileRepository(fileProdus);
        }

        // 2. Repo Comenzi
        Repo<Comanda> comandaRepo;
        if (repoType.contains("database") || repoType.contains("sql")) {
            comandaRepo = new Repository.SQLRepository_C(fileProdus);
            // Populare automata daca e gol
            if (comandaRepo.size() == 0) utils.DataGenerator.generateRandomOrders(50, comandaRepo, produsRepo);
        } else if (repoType.equals("binary")) {
            comandaRepo = new BinaryFileRepository<>(Path.of("comenzi.bin"));
        }else if (repoType.equals("hibernate")) {
            comandaRepo = new HibernateRepo<>(Comanda.class);
        } else {
            comandaRepo = new Repo<>();
        }

        this.serviceProdus = new ServiceProdus(produsRepo);
        this.serviceComanda = new ServiceComanda(comandaRepo);
    }
}