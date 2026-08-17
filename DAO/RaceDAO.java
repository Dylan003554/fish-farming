package DAO;

import Connexion.DatabaseConnection;
import Model.Race;
import Model.RaceNutriment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RaceDAO {
    private RaceNutrimentDAO raceNutrimentDAO;

    public RaceDAO() {
        this.raceNutrimentDAO = new RaceNutrimentDAO();
    }

    // CREATE
    public int insert(Race race) {
        String sql = "INSERT INTO Race (nom, prixAchat, prixVente, poidsMax, CapaciteAugmentation) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, race.getNom());
            pstmt.setDouble(2, race.getPrixAchat());
            pstmt.setDouble(3, race.getPrixVente());
            pstmt.setDouble(4, race.getPoidsMax());
            pstmt.setDouble(5, race.getCapaciteAugmentation());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                race.setId(id);
                // Insérer les nutriments de la race
                for (RaceNutriment rn : race.getNutriments()) {
                    rn.setRaceId(id);
                    raceNutrimentDAO.insert(rn);
                }
                System.out.println("Race inserted successfully with id: " + id);
                return id;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // READ ALL
    public List<Race> getAll() {
        List<Race> races = new ArrayList<>();
        String sql = "SELECT * FROM Race";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Race race = new Race(
                    id,
                    rs.getString("nom"),
                    rs.getDouble("prixAchat"),
                    rs.getDouble("prixVente"),
                    rs.getDouble("poidsMax"),
                    rs.getDouble("CapaciteAugmentation")
                );
                race.setNutriments(raceNutrimentDAO.getByRaceId(id));
                races.add(race);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return races;
    }

    // READ BY ID
    public Race getById(int id) {
        String sql = "SELECT * FROM Race WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Race race = new Race(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getDouble("prixAchat"),
                        rs.getDouble("prixVente"),
                        rs.getDouble("poidsMax"),
                        rs.getDouble("CapaciteAugmentation")
                    );
                    race.setNutriments(raceNutrimentDAO.getByRaceId(id));
                    return race;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public void update(int id, Race race) {
        String sql = "UPDATE Race SET nom = ?, prixAchat = ?, prixVente = ?, poidsMax = ?, CapaciteAugmentation = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, race.getNom());
            pstmt.setDouble(2, race.getPrixAchat());
            pstmt.setDouble(3, race.getPrixVente());
            pstmt.setDouble(4, race.getPoidsMax());
            pstmt.setDouble(5, race.getCapaciteAugmentation());
            pstmt.setInt(6, id);
            pstmt.executeUpdate();
            // Mettre à jour les nutriments : supprimer les anciens puis réinsérer
            raceNutrimentDAO.deleteByRaceId(id);
            for (RaceNutriment rn : race.getNutriments()) {
                rn.setRaceId(id);
                raceNutrimentDAO.insert(rn);
            }
            System.out.println("Race updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        // Supprimer les nutriments associés d'abord
        raceNutrimentDAO.deleteByRaceId(id);
        String sql = "DELETE FROM Race WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Race deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
