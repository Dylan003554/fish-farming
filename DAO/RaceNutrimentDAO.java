package DAO;

import Connexion.DatabaseConnection;
import Model.Nutriment;
import Model.RaceNutriment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RaceNutrimentDAO {
    private NutrimentDAO nutrimentDAO;

    public RaceNutrimentDAO() {
        this.nutrimentDAO = new NutrimentDAO();
    }

    // CREATE
    public void insert(RaceNutriment rn) {
        String sql = "INSERT INTO raceNutriments (raceId, nutrimentId, quantite) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, rn.getRaceId());
            pstmt.setInt(2, rn.getNutriment().getId());
            pstmt.setDouble(3, rn.getQuantite());
            pstmt.executeUpdate();
            System.out.println("RaceNutriment inserted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // GET BY RACE ID - retourne tous les nutriments nécessaires pour une race
    public List<RaceNutriment> getByRaceId(int raceId) {
        List<RaceNutriment> list = new ArrayList<>();
        String sql = "SELECT * FROM raceNutriments WHERE raceId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, raceId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int nutrimentId = rs.getInt("nutrimentId");
                    Nutriment nutriment = nutrimentDAO.getById(nutrimentId);
                    RaceNutriment rn = new RaceNutriment(
                        rs.getInt("id"),
                        raceId,
                        nutriment,
                        rs.getDouble("quantite")
                    );
                    list.add(rn);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // DELETE BY RACE ID
    public void deleteByRaceId(int raceId) {
        String sql = "DELETE FROM raceNutriments WHERE raceId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, raceId);
            pstmt.executeUpdate();
            System.out.println("RaceNutriments deleted for race " + raceId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
