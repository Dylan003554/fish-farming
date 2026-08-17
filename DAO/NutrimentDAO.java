package DAO;

import Connexion.DatabaseConnection;
import Model.Nutriment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NutrimentDAO {

    // CREATE
    public int insert(Nutriment nutriment) {
        String sql = "INSERT INTO nutriments (nutrimentNom) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, nutriment.getNutrimentNom());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                System.out.println("Nutriment inserted successfully with id: " + id);
                return id;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // READ ALL
    public List<Nutriment> getAll() {
        List<Nutriment> nutriments = new ArrayList<>();
        String sql = "SELECT * FROM nutriments";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                nutriments.add(new Nutriment(
                    rs.getInt("id"),
                    rs.getString("nutrimentNom")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nutriments;
    }

    // READ BY ID
    public Nutriment getById(int id) {
        String sql = "SELECT * FROM nutriments WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Nutriment(
                        rs.getInt("id"),
                        rs.getString("nutrimentNom")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM nutriments WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Nutriment deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
