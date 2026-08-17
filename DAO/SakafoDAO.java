package DAO;

import Connexion.DatabaseConnection;
import Model.Sakafo;
import Model.Aliment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SakafoDAO {
    private AlimentDAO alimentDAO;

    public SakafoDAO() {
        this.alimentDAO = new AlimentDAO();
    }

    // CREATE
    public int insert(Sakafo sakafo) {
        String sql = "INSERT INTO Sakafo (alimentId, quantite) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, sakafo.getAliment().getId());
            pstmt.setDouble(2, sakafo.getQuantite());
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                System.out.println("Sakafo inserted successfully with id: " + generatedId);
                return generatedId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // READ ALL
    public List<Sakafo> getAll() {
        List<Sakafo> sakafos = new ArrayList<>();
        String sql = "SELECT * FROM Sakafo";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                int alimentId = rs.getInt("alimentId");
                Aliment aliment = alimentDAO.getById(alimentId);
                Sakafo sakafo = new Sakafo(id, aliment, rs.getDouble("quantite"));
                sakafos.add(sakafo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sakafos;
    }

    // READ BY ID
    public Sakafo getById(int id) {
        String sql = "SELECT * FROM Sakafo WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int alimentId = rs.getInt("alimentId");
                    Aliment aliment = alimentDAO.getById(alimentId);
                    return new Sakafo(rs.getInt("id"), aliment, rs.getDouble("quantite"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public void update(int id, Sakafo sakafo) {
        String sql = "UPDATE Sakafo SET quantite = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, sakafo.getQuantite());
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("Sakafo updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM Sakafo WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Sakafo deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
