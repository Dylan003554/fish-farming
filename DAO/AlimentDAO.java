package DAO;

import Connexion.DatabaseConnection;
import Model.Aliment;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlimentDAO {

    // CREATE - insère l'aliment puis ses taux de nutriments
    public int insert(Aliment aliment) {
        String sql = "INSERT INTO Aliment (nom, prixParKilo) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, aliment.getNomAliment());
            pstmt.setDouble(2, aliment.getPrixParKilos());
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                aliment.setId(id);
                // Insérer les taux de nutriments
                insertAlimentNutriments(conn, id, aliment.getTauxNutriments());
                System.out.println("Aliment inserted successfully with id: " + id);
                return id;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    private void insertAlimentNutriments(Connection conn, int alimentId, Map<Integer, Double> tauxNutriments) throws SQLException {
        String sql = "INSERT INTO alimentNutriments (alimentId, nutrimentId, taux) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Map.Entry<Integer, Double> entry : tauxNutriments.entrySet()) {
                pstmt.setInt(1, alimentId);
                pstmt.setInt(2, entry.getKey());
                pstmt.setDouble(3, entry.getValue());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        }
    }

    private Map<Integer, Double> loadAlimentNutriments(Connection conn, int alimentId) throws SQLException {
        Map<Integer, Double> taux = new HashMap<>();
        String sql = "SELECT nutrimentId, taux FROM alimentNutriments WHERE alimentId = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, alimentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    taux.put(rs.getInt("nutrimentId"), rs.getDouble("taux"));
                }
            }
        }
        return taux;
    }

    // READ ALL
    public List<Aliment> getAll() {
        List<Aliment> aliments = new ArrayList<>();
        String sql = "SELECT * FROM Aliment";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Aliment aliment = new Aliment(
                    id,
                    rs.getString("nom"),
                    rs.getDouble("prixParKilo")
                );
                aliment.setTauxNutriments(loadAlimentNutriments(conn, id));
                aliments.add(aliment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return aliments;
    }

    // READ BY ID
    public Aliment getById(int id) {
        String sql = "SELECT * FROM Aliment WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Aliment aliment = new Aliment(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getDouble("prixParKilo")
                    );
                    aliment.setTauxNutriments(loadAlimentNutriments(conn, id));
                    return aliment;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public void update(int id, Aliment aliment) {
        String sql = "UPDATE Aliment SET nom = ?, prixParKilo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, aliment.getNomAliment());
            pstmt.setDouble(2, aliment.getPrixParKilos());
            pstmt.setInt(3, id);
            pstmt.executeUpdate();
            // Supprimer les anciens taux puis réinsérer
            try (PreparedStatement del = conn.prepareStatement("DELETE FROM alimentNutriments WHERE alimentId = ?")) {
                del.setInt(1, id);
                del.executeUpdate();
            }
            insertAlimentNutriments(conn, id, aliment.getTauxNutriments());
            System.out.println("Aliment updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Supprimer les nutriments associés d'abord
            try (PreparedStatement del = conn.prepareStatement("DELETE FROM alimentNutriments WHERE alimentId = ?")) {
                del.setInt(1, id);
                del.executeUpdate();
            }
            String sql = "DELETE FROM Aliment WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
                System.out.println("Aliment deleted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
