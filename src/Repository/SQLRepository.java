package Repository;

import Entitati.Produs;
import Exceptii.IdDuplicatExceptie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLRepository extends Repo<Produs> {
    private final String dbUrl;

    public SQLRepository(String dbFilePath) {
        this.dbUrl = "jdbc:sqlite:" + dbFilePath;
        initTable();
    }

    private void initTable() {
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement()) {
            // Create table if it doesn't exist
            String sql = "CREATE TABLE IF NOT EXISTS products (" +
                    "id INTEGER PRIMARY KEY, " +
                    "nume TEXT, " +
                    "categorie TEXT, " +
                    "pret INTEGER)";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addElement(Produs p) throws IdDuplicatExceptie {
        String sql = "INSERT INTO products(id, nume, categorie, pret) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, p.getID());
            pstmt.setString(2, p.getNume());
            pstmt.setString(3, p.getCategorie());
            pstmt.setInt(4, p.getPret());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            // Check for primary key constraint violation (duplicate ID)
            if (e.getMessage().contains("UNIQUE constraint failed") ||
                    e.getMessage().contains("PRIMARY KEY constraint failed")) {
                throw new IdDuplicatExceptie("Produs cu acest ID exista deja in baza de date.");
            }
            e.printStackTrace();
        }
    }

    @Override
    public void deleteElementById(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateElement(Produs p) {
        String sql = "UPDATE products SET nume = ?, categorie = ?, pret = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, p.getNume());
            pstmt.setString(2, p.getCategorie());
            pstmt.setInt(3, p.getPret());
            pstmt.setInt(4, p.getID());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Produs findById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractProdusFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public ArrayList<Produs> getAll() {
        ArrayList<Produs> list = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(extractProdusFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int size() {
        String sql = "SELECT COUNT(*) FROM products";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Produs extractProdusFromResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nume = rs.getString("nume");
        String categorie = rs.getString("categorie");
        int pret = rs.getInt("pret");
        return new Produs(id, nume, categorie, pret);
    }
}