package Repository;

import Entitati.Comanda;
import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;
import java.text.SimpleDateFormat;
import java.sql.*;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SQLRepository_C extends Repo<Comanda> {
    private final String dbUrl;

    public SQLRepository_C(String dbFilePath) {
        this.dbUrl = "jdbc:sqlite:" + dbFilePath;
        initTables();
    }

    private void initTables() {
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement()) {

            String sqlOrders = "CREATE TABLE IF NOT EXISTS orders (" +
                    "id INTEGER PRIMARY KEY, " +
                    "livrare INTEGER)";
            stmt.execute(sqlOrders);

            String sqlOrderItems = "CREATE TABLE IF NOT EXISTS order_items (" +
                    "order_id INTEGER, " +
                    "product_id INTEGER, " +
                    "FOREIGN KEY(order_id) REFERENCES orders(id), " +
                    "FOREIGN KEY(product_id) REFERENCES products(id))";
            stmt.execute(sqlOrderItems);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addElement(Comanda c) throws IdDuplicatExceptie {
        String insertOrder = "INSERT INTO orders(id, livrare) VALUES(?,?)";
        String insertItem = "INSERT INTO order_items(order_id, product_id) VALUES(?,?)";

        try (Connection conn = DriverManager.getConnection(dbUrl)) {
            if (exists(c.getID())) {
                throw new IdDuplicatExceptie("Comanda exista deja.");
            }

            conn.setAutoCommit(false);

            try (PreparedStatement pstmtOrder = conn.prepareStatement(insertOrder)) {
                pstmtOrder.setInt(1, c.getID());
                if (c.getLivrare() != null) {
                    pstmtOrder.setLong(2, c.getLivrare().getTime());
                } else {
                    pstmtOrder.setObject(2, null);
                }
                pstmtOrder.executeUpdate();
            }

            try (PreparedStatement pstmtItem = conn.prepareStatement(insertItem)) {
                for (Produs p : c.getProdus()) {
                    pstmtItem.setInt(1, c.getID());
                    pstmtItem.setInt(2, p.getID());
                    pstmtItem.addBatch();
                }
                pstmtItem.executeBatch();
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteElementById(int id) {
        String deleteItems = "DELETE FROM order_items WHERE order_id = ?";
        String deleteOrder = "DELETE FROM orders WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl)) {
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(deleteItems)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }

            try (PreparedStatement pstmt = conn.prepareStatement(deleteOrder)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateElement(Comanda c) {
        String updateOrder = "UPDATE orders SET livrare = ? WHERE id = ?";
        String deleteOldItems = "DELETE FROM order_items WHERE order_id = ?";
        String insertNewItem = "INSERT INTO order_items(order_id, product_id) VALUES(?,?)";

        try (Connection conn = DriverManager.getConnection(dbUrl)) {
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(updateOrder)) {
                if (c.getLivrare() != null) {
                    pstmt.setLong(1, c.getLivrare().getTime());
                } else {
                    pstmt.setObject(1, null);
                }
                pstmt.setInt(2, c.getID());
                pstmt.executeUpdate();
            }

            // 2. Delete old products linked to this order
            try (PreparedStatement pstmt = conn.prepareStatement(deleteOldItems)) {
                pstmt.setInt(1, c.getID());
                pstmt.executeUpdate();
            }

            // 3. Insert new products
            try (PreparedStatement pstmt = conn.prepareStatement(insertNewItem)) {
                for (Produs p : c.getProdus()) {
                    pstmt.setInt(1, c.getID());
                    pstmt.setInt(2, p.getID());
                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Comanda findById(int id) {
        String sqlOrder = "SELECT * FROM orders WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sqlOrder)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                long dateLong = rs.getLong("livrare");
                java.util.Date date = (rs.wasNull()) ? null : new java.util.Date(dateLong);

                // Fetch products for this order
                List<Produs> produse = getProductsForOrder(id, conn);

                return new Comanda(id, produse, date);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public ArrayList<Comanda> getAll() {
        ArrayList<Comanda> list = new ArrayList<>();
        String sql = "SELECT * FROM orders";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                long dateLong = rs.getLong("livrare");
                java.util.Date date = (rs.wasNull()) ? null : new java.util.Date(dateLong);

                List<Produs> produse = getProductsForOrder(id, conn);

                list.add(new Comanda(id, produse, date));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private List<Produs> getProductsForOrder(int orderId, Connection conn) throws SQLException {
        List<Produs> produse = new ArrayList<>();
        String sql = "SELECT p.* FROM products p " +
                "JOIN order_items oi ON p.id = oi.product_id " +
                "WHERE oi.order_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, orderId);
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()) {
                int pid = rs.getInt("id");
                String nume = rs.getString("nume");
                String cat = rs.getString("categorie");
                int pret = rs.getInt("pret");
                produse.add(new Produs(pid, nume, cat, pret));
            }
        }
        return produse;
    }

    private boolean exists(int id) {
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement("SELECT 1 FROM orders WHERE id=?")) {
            pstmt.setInt(1, id);
            return pstmt.executeQuery().next();
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public int size() {
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM orders")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // RAPORT 1: Produse pe categorii
    // Aceasta este deja cea mai simplă formă posibilă pentru Streams.
    public ArrayList<String> raportCategorii() {
        return getAll().stream()
                .flatMap(c -> c.getProdus().stream())
                .collect(Collectors.groupingBy(Produs::getCategorie, Collectors.counting()))
                .entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue())) // Sortăm după număr (descrescător)
                .map(e -> "Categoria " + e.getKey() + ": " + e.getValue() + " produse")
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // RAPORT 2: Luni profitabile (SIMPLIFICAT)
    public ArrayList<String> raportLuni() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM");

        return getAll().stream()
                .filter(c -> c.getLivrare() != null)
                // 1. Grupăm simplu: Luna -> Lista de Comenzi
                .collect(Collectors.groupingBy(c -> sdf.format(c.getLivrare())))
                .entrySet().stream()
                // 2. Sortăm direct cheile (lunile) calculând suma pe loc
                .sorted((e1, e2) -> {
                    int incasari1 = e1.getValue().stream().flatMap(c -> c.getProdus().stream()).mapToInt(Produs::getPret).sum();
                    int incasari2 = e2.getValue().stream().flatMap(c -> c.getProdus().stream()).mapToInt(Produs::getPret).sum();
                    return Integer.compare(incasari2, incasari1); // Descrescător
                })
                // 3. Construim textul final
                .map(e -> {
                    String luna = e.getKey();
                    int nrComenzi = e.getValue().size();
                    int total = e.getValue().stream().flatMap(c -> c.getProdus().stream()).mapToInt(Produs::getPret).sum();
                    return "Luna " + luna + ": " + nrComenzi + " comenzi, Incasari: " + total + " RON";
                })
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // RAPORT 3: Top Produse (SIMPLIFICAT)
    public ArrayList<String> raportProduse() {
        return getAll().stream()
                .flatMap(c -> c.getProdus().stream())
                // 1. Grupăm simplu: ID Produs -> Lista de apariții ale produsului
                .collect(Collectors.groupingBy(Produs::getID))
                .entrySet().stream()
                // 2. Sortăm calculând suma totală pe loc
                .sorted((e1, e2) -> {
                    int total1 = e1.getValue().stream().mapToInt(Produs::getPret).sum();
                    int total2 = e2.getValue().stream().mapToInt(Produs::getPret).sum();
                    return Integer.compare(total2, total1);
                })
                // 3. Afișăm (luăm numele din primul element al listei)
                .map(e -> {
                    String nume = e.getValue().get(0).getNume(); // Luăm numele de la prima apariție
                    int total = e.getValue().stream().mapToInt(Produs::getPret).sum();
                    return "Produs: " + nume + " -> Incasari: " + total + " RON";
                })
                .collect(Collectors.toCollection(ArrayList::new));
    }
    /*
     public ArrayList<String> raportCategorii() {
        ArrayList<String> linii = new ArrayList<>();
        String sql = "SELECT p.categorie, COUNT(oi.product_id) as nr " +
                "FROM order_items oi " +
                "JOIN products p ON oi.product_id = p.id " +
                "GROUP BY p.categorie " +
                "ORDER BY nr DESC";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Formatam direct aici textul: "Electronice: 5 comenzi"
                String linie = rs.getString("categorie") + ": " + rs.getInt("nr") + " produse comandate";
                linii.add(linie);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            linii.add("Eroare la baza de date: " + e.getMessage());
        }
        return linii;
    }

    // RAPORT 2: Luni profitabile
    public ArrayList<String> raportLuni() {
        ArrayList<String> linii = new ArrayList<>();
        // Extragem luna (01, 02...) si suma totala
        String sql = "SELECT strftime('%m', o.livrare / 1000, 'unixepoch') as luna, " +
                "SUM(p.pret) as total " +
                "FROM orders o " +
                "JOIN order_items oi ON o.id = oi.order_id " +
                "JOIN products p ON oi.product_id = p.id " +
                "WHERE o.livrare IS NOT NULL " +
                "GROUP BY luna " +
                "ORDER BY total DESC";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String luna = rs.getString("luna");
                int bani = rs.getInt("total");
                // Afisam simplu: "Luna 05: 1500 RON"
                linii.add("Luna " + luna + ": " + bani + " RON incasari");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return linii;
    }

    // RAPORT 3: Top Produse dupa bani
    public ArrayList<String> raportProduse() {
        ArrayList<String> linii = new ArrayList<>();
        String sql = "SELECT p.nume, SUM(p.pret) as total " +
                "FROM order_items oi " +
                "JOIN products p ON oi.product_id = p.id " +
                "GROUP BY p.id " +
                "ORDER BY total DESC";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nume = rs.getString("nume");
                int bani = rs.getInt("total");
                linii.add(nume + " -> Total generat: " + bani + " RON");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return linii;
    }
     */
}