package DAO;

import Connexion.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoboPoissonDAO {

    // CREATE
    public void insert(int doboId, int poissonId) {
        String sql = "INSERT INTO Dobo_Poisson (doboId, poissonId, dateAjout) VALUES (?, ?, NOW())";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            pstmt.setInt(2, poissonId);
            pstmt.executeUpdate();
            System.out.println("Dobo_Poisson inserted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Integer[]> getAll() {
        List<Integer[]> relations = new ArrayList<>();
        String sql = "SELECT doboId, poissonId FROM Dobo_Poisson";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Integer[] relation = {rs.getInt("doboId"), rs.getInt("poissonId")};
                relations.add(relation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return relations;
    }

    // READ BY DOBO ID
    public List<Integer> getPoissonsByDobo(int doboId) {
        List<Integer> poissons = new ArrayList<>();
        String sql = "SELECT poissonId FROM Dobo_Poisson WHERE doboId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    poissons.add(rs.getInt("poissonId"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return poissons;
    }

    // UPDATE
    public void update(int doboPoissonId, int newDoboId, int newPoissonId) {
        String sql = "UPDATE Dobo_Poisson SET doboId = ?, poissonId = ? WHERE Dobo_Poisson_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newDoboId);
            pstmt.setInt(2, newPoissonId);
            pstmt.setInt(3, doboPoissonId);
            pstmt.executeUpdate();
            System.out.println("Dobo_Poisson updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int doboPoissonId) {
        String sql = "DELETE FROM Dobo_Poisson WHERE Dobo_Poisson_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboPoissonId);
            pstmt.executeUpdate();
            System.out.println("Dobo_Poisson deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE BY DOBO ID
    public void deleteByDobo(int doboId) {
        String sql = "DELETE FROM Dobo_Poisson WHERE doboId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            pstmt.executeUpdate();
            System.out.println("All Dobo_Poisson for Dobo deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Déplace un poisson d'un bassin vers un autre.
     * @param poissonId L'ID du poisson à déplacer
     * @param nouveauDoboId L'ID du nouveau bassin
     */
    public void deplacerPoisson(int poissonId, int nouveauDoboId) {
        String sql = "UPDATE Dobo_Poisson SET doboId = ?, dateAjout = NOW() WHERE poissonId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, nouveauDoboId);
            pstmt.setInt(2, poissonId);
            pstmt.executeUpdate();
            System.out.println("Poisson " + poissonId + " déplacé vers le bassin " + nouveauDoboId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Récupère l'ID du bassin actuel d'un poisson.
     * @param poissonId L'ID du poisson
     * @return L'ID du bassin ou -1 si non trouvé
     */
    public int getDoboIdByPoisson(int poissonId) {
        String sql = "SELECT doboId FROM Dobo_Poisson WHERE poissonId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, poissonId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("doboId");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
