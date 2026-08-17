package DAO;

import Connexion.DatabaseConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DoboSakafoDAO {
    private DatabaseConnection dbConnection;

    public DoboSakafoDAO() {
        this.dbConnection = new DatabaseConnection();
    }

    // CREATE
    public void insert(int doboId, int sakafoId, int poissonId, double poidsAvantPoisson, double poidsPoisson) {
        insert(doboId, sakafoId, poissonId, poidsAvantPoisson, poidsPoisson, null);
    }

    public void insert(int doboId, int sakafoId, int poissonId, double poidsAvantPoisson, double poidsPoisson, LocalDateTime dateNourrissage) {
        String sql = "INSERT INTO Dobo_Sakafo (doboId, sakafoId, poissonId, poidsavantpoisson, poidspoisson, dateNourrissage) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            pstmt.setInt(2, sakafoId);
            pstmt.setInt(3, poissonId);
            pstmt.setDouble(4, poidsAvantPoisson);
            pstmt.setDouble(5, poidsPoisson);
            
            if (dateNourrissage != null) {
                pstmt.setString(6, dateNourrissage.toString());
            } else {
                pstmt.setNull(6, Types.TIMESTAMP);
            }
            
            pstmt.executeUpdate();
            System.out.println("Dobo_Sakafo inserted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Object[]> getAll() {
        List<Object[]> relations = new ArrayList<>();
        String sql = "SELECT * FROM Dobo_Sakafo";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] relation = {
                    rs.getInt("doboId"),
                    rs.getInt("sakafoId"),
                    rs.getInt("poissonId"),
                    rs.getDouble("poidsavantpoisson"),
                    rs.getDouble("poidspoisson"),
                    rs.getTimestamp("dateNourrissage")
                };
                relations.add(relation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return relations;
    }

    // READ BY DOBO ID
    public List<Integer> getSakafosByDobo(int doboId) {
        List<Integer> sakafos = new ArrayList<>();
        String sql = "SELECT sakafoId FROM Dobo_Sakafo WHERE doboId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    sakafos.add(rs.getInt("sakafoId"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sakafos;
    }

    // UPDATE
    public void update(int doboId, int sakafoId, int newPoissonId, double newPoidsAvantPoisson, double newPoidsPoisson) {
        String sql = "UPDATE Dobo_Sakafo SET poissonId = ?, poidsavantpoisson = ?, poidspoisson = ? WHERE doboId = ? AND sakafoId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newPoissonId);
            pstmt.setDouble(2, newPoidsAvantPoisson);
            pstmt.setDouble(3, newPoidsPoisson);
            pstmt.setInt(4, doboId);
            pstmt.setInt(5, sakafoId);
            pstmt.executeUpdate();
            System.out.println("Dobo_Sakafo updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int doboId, int sakafoId) {
        String sql = "DELETE FROM Dobo_Sakafo WHERE doboId = ? AND sakafoId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            pstmt.setInt(2, sakafoId);
            pstmt.executeUpdate();
            System.out.println("Dobo_Sakafo deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE BY DOBO ID
    public void deleteByDobo(int doboId) {
        String sql = "DELETE FROM Dobo_Sakafo WHERE doboId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            pstmt.executeUpdate();
            System.out.println("All Dobo_Sakafo for Dobo deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // GET POIDS ACTUEL D'UN POISSON (dernier poidspoisson enregistré)
    public Double getPoidsActuel(int poissonId) {
        String sql = "SELECT poidspoisson FROM Dobo_Sakafo WHERE poissonId = ? ORDER BY dateNourrissage DESC LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, poissonId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("poidspoisson");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0; // Poids initial si jamais nourri
    }

    // GET HISTORIQUE POIDS D'UN POISSON
    public List<Object[]> getHistoriquePoids(int poissonId) {
        List<Object[]> historique = new ArrayList<>();
        String sql = "SELECT poidsavantpoisson, poidspoisson, dateNourrissage FROM Dobo_Sakafo WHERE poissonId = ? ORDER BY dateNourrissage";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, poissonId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Object[] entry = {
                        rs.getDouble("poidsavantpoisson"),
                        rs.getDouble("poidspoisson"),
                        rs.getTimestamp("dateNourrissage")
                    };
                    historique.add(entry);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return historique;
    }

    // GET POIDS D'UN POISSON À UNE DATE DONNÉE
    public Double getPoidsAtDate(int poissonId, java.sql.Timestamp date) {
        String sql = "SELECT poidspoisson FROM Dobo_Sakafo WHERE poissonId = ? AND dateNourrissage <= ? ORDER BY dateNourrissage DESC LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, poissonId);
            pstmt.setTimestamp(2, date);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("poidspoisson");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    // GET SAKAFOS UTILISÉS À UNE DATE DONNÉE POUR UN DOBO
    public List<Integer> getSakafosByDoboAndDate(int doboId, java.sql.Timestamp date) {
        List<Integer> sakafoIds = new ArrayList<>();
        String sql = "SELECT DISTINCT sakafoId FROM Dobo_Sakafo WHERE doboId = ? AND DATE(dateNourrissage) = DATE(?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, doboId);
            pstmt.setTimestamp(2, date);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    sakafoIds.add(rs.getInt("sakafoId"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sakafoIds;
    }
    
}
