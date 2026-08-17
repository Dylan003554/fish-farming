package DAO;

import Connexion.DatabaseConnection;
import Model.Poisson;
import Model.Race;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PoissonDAO {
    private RaceDAO raceDAO;

    public PoissonDAO() {
        this.raceDAO = new RaceDAO();
    }

    // CREATE
    public void insert(Poisson poisson) {
        String sql = "INSERT INTO Poisson (nom, raceId, poidsDepart, poidsActuel) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, poisson.getNom());
            pstmt.setInt(2, poisson.getRace().getId());
            if (poisson.getPoidsDepart() != null) {
                pstmt.setDouble(3, poisson.getPoidsDepart());
            } else {
                pstmt.setNull(3, java.sql.Types.DOUBLE);
            }
            if (poisson.getPoidsActuel() != null) {
                pstmt.setDouble(4, poisson.getPoidsActuel());
            } else {
                pstmt.setNull(4, java.sql.Types.DOUBLE);
            }
            pstmt.executeUpdate();
            System.out.println("Poisson inserted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Poisson> getAll() {
        List<Poisson> poissons = new ArrayList<>();
        String sql = "SELECT * FROM Poisson";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                int raceId = rs.getInt("raceId");
                Race race = raceDAO.getById(raceId);
                Poisson poisson = new Poisson(id, race, rs.getString("nom"));
                poisson.setPoidsDepart(rs.getDouble("poidsDepart"));
                poisson.setPoidsActuel(rs.getDouble("poidsActuel"));
                poisson.setEstDeplace(rs.getBoolean("estDeplace"));
                poissons.add(poisson);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return poissons;
    }

    // READ BY ID
    public Poisson getById(int id) {
        String sql = "SELECT * FROM Poisson WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int raceId = rs.getInt("raceId");
                    Race race = raceDAO.getById(raceId);
                    Poisson poisson = new Poisson(rs.getInt("id"), race, rs.getString("nom"));
                    poisson.setPoidsDepart(rs.getDouble("poidsDepart"));
                    poisson.setPoidsActuel(rs.getDouble("poidsActuel"));
                    poisson.setEstDeplace(rs.getBoolean("estDeplace"));
                    return poisson;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public void update(int id, Poisson poisson) {
        String sql = "UPDATE Poisson SET nom = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, poisson.getNom());
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("Poisson updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM Poisson WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Poisson deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Marque un poisson comme déplacé.
     * Un poisson déplacé ne peut plus être re-déplacé.
     * @param poissonId L'ID du poisson
     */
    public void marquerCommeDeplace(int poissonId) {
        String sql = "UPDATE Poisson SET estDeplace = TRUE WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, poissonId);
            pstmt.executeUpdate();
            System.out.println("Poisson " + poissonId + " marqué comme déplacé");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Vérifie si un poisson est déjà déplacé.
     * @param poissonId L'ID du poisson
     * @return true si le poisson est déplacé
     */
    public boolean isDeplace(int poissonId) {
        String sql = "SELECT estDeplace FROM Poisson WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, poissonId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean("estDeplace");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public double getPoidsTotalDansBassin(int bassinId) {
        String sql = "SELECT SUM(poidsActuel) AS poidsTotal FROM Poisson WHERE estDeplace AND bassinId = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            pstmt.setInt(1, bassinId);
            if (rs.next()) {
                return rs.getDouble("poidsTotal");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0.0;
    }
}
