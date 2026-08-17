package DAO;

import Connexion.DatabaseConnection;
import Model.Seuil;
import java.sql.*;

/**
 * DAO pour gérer le seuil de poids global.
 * Le seuil est unique (un seul enregistrement dans la table).
 */
public class SeuilDAO {

    /**
     * Récupère le seuil actuel.
     * @return Le seuil ou null si non défini
     */
    public Seuil getSeuil() {
        String sql = "SELECT * FROM Seuil LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return new Seuil(
                    rs.getInt("id"),
                    rs.getDouble("poidsSeuil"),
                    rs.getString("description")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Récupère uniquement la valeur du seuil de poids.
     * @return Le poids seuil en grammes, ou 0 si non défini
     */
    public Double getPoidsSeuil() {
        Seuil seuil = getSeuil();
        return seuil != null ? seuil.getPoidsSeuil() : 0.0;
    }

    /**
     * Met à jour le seuil de poids.
     * @param poidsSeuil Nouveau seuil en grammes
     */
    public void updateSeuil(Double poidsSeuil) {
        String sql = "UPDATE Seuil SET poidsSeuil = ? WHERE id = (SELECT MIN(id) FROM (SELECT id FROM Seuil) AS t)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, poidsSeuil);
            int affected = pstmt.executeUpdate();
            if (affected == 0) {
                // Si aucun seuil n'existe, on en crée un
                insertSeuil(poidsSeuil, "Seuil de poids pour déplacement");
            }
            System.out.println("Seuil mis à jour: " + poidsSeuil + "g");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Insère un nouveau seuil.
     * @param poidsSeuil Le poids seuil en grammes
     * @param description Description du seuil
     */
    public void insertSeuil(Double poidsSeuil, String description) {
        String sql = "INSERT INTO Seuil (poidsSeuil, description) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, poidsSeuil);
            pstmt.setString(2, description);
            pstmt.executeUpdate();
            System.out.println("Seuil créé: " + poidsSeuil + "g");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
