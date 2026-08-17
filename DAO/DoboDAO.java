package DAO;

import Connexion.DatabaseConnection;
import Model.Dobo;
import Model.Poisson;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoboDAO {
    private DoboPoissonDAO doboPoissonDAO;
    private PoissonDAO poissonDAO;

    public DoboDAO() {
        this.doboPoissonDAO = new DoboPoissonDAO();
        this.poissonDAO = new PoissonDAO();
    }

    // CREATE
    public int insert(Dobo dobo) {
        String sql = "INSERT INTO Dobo (nomDobo, tailleMax) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, dobo.getNomDobo());
            pstmt.setInt(2, dobo.getTailleMax());
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                System.out.println("Dobo inserted successfully with id: " + generatedId);
                return generatedId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // READ ALL
    public List<Dobo> getAll() {
        List<Dobo> dobos = new ArrayList<>();
        String sql = "SELECT * FROM Dobo";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int doboId = rs.getInt("id");
                List<Poisson> poissons = getPoissonsByDoboId(doboId);
                int tailleMax = rs.getInt("tailleMax");
                if (tailleMax == 0) tailleMax = 15; // Valeur par défaut
                Dobo dobo = new Dobo(doboId, rs.getString("nomDobo"), poissons, tailleMax);
                dobos.add(dobo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dobos;
    }

    // READ BY ID
    public Dobo getById(int id) {
        String sql = "SELECT * FROM Dobo WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    List<Poisson> poissons = getPoissonsByDoboId(id);
                    int tailleMax = rs.getInt("tailleMax");
                    if (tailleMax == 0) tailleMax = 15; // Valeur par défaut
                    return new Dobo(rs.getInt("id"), rs.getString("nomDobo"), poissons, tailleMax);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // GET POISSONS BY DOBO ID
    private List<Poisson> getPoissonsByDoboId(int doboId) {
        List<Poisson> poissons = new ArrayList<>();
        List<Integer> poissonIds = doboPoissonDAO.getPoissonsByDobo(doboId);
        for (Integer poissonId : poissonIds) {
            Poisson poisson = poissonDAO.getById(poissonId);
            if (poisson != null) {
                poissons.add(poisson);
            }
        }
        return poissons;
    }

    // UPDATE
    public void update(int id, Dobo dobo) {
        String sql = "UPDATE Dobo SET nomDobo = ?, tailleMax = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dobo.getNomDobo());
            pstmt.setInt(2, dobo.getTailleMax());
            pstmt.setInt(3, id);
            pstmt.executeUpdate();
            System.out.println("Dobo updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM Dobo WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Dobo deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Trouve un bassin qui:
     * - A de la place pour accueillir des poissons
     * - Est vide OU ne contient QUE des poissons déjà déplacés
     * Exclut le bassin source du déplacement.
     * @param excludeDoboId ID du bassin à exclure
     * @return Le premier bassin disponible ou null
     */
    public Dobo findBassinAvecPlace(int excludeDoboId) {
        // Cette requête trouve les bassins qui:
        // 1. Ne sont pas le bassin source
        // 2. Ont de la place (nbPoissons < tailleMax)
        // 3. Sont vides OU ne contiennent que des poissons déplacés (aucun poisson non déplacé)
        String sql = "SELECT d.id, d.nomDobo, d.tailleMax, " +
                     "COUNT(dp.poissonId) as nbPoissons, " +
                     "SUM(CASE WHEN p.estDeplace = FALSE OR p.estDeplace IS NULL THEN 1 ELSE 0 END) as nbNonDeplaces " +
                     "FROM Dobo d " +
                     "LEFT JOIN Dobo_Poisson dp ON d.id = dp.doboId " +
                     "LEFT JOIN Poisson p ON dp.poissonId = p.id " +
                     "WHERE d.id != ? " +
                     "GROUP BY d.id, d.nomDobo, d.tailleMax " +
                     "HAVING COUNT(dp.poissonId) < d.tailleMax " +
                     "AND (COUNT(dp.poissonId) = 0 OR SUM(CASE WHEN p.estDeplace = FALSE OR p.estDeplace IS NULL THEN 1 ELSE 0 END) = 0) " +
                     "ORDER BY (d.tailleMax - COUNT(dp.poissonId)) DESC " +
                     "LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, excludeDoboId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int doboId = rs.getInt("id");
                    List<Poisson> poissons = getPoissonsByDoboId(doboId);
                    int tailleMax = rs.getInt("tailleMax");
                    if (tailleMax == 0) tailleMax = 15;
                    return new Dobo(doboId, rs.getString("nomDobo"), poissons, tailleMax);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Crée un nouveau bassin avec une taille max de 15 pour accueillir les poissons déplacés.
     * @param baseName Nom de base pour le nouveau bassin
     * @return L'ID du nouveau bassin créé
     */
    public int creerBassinPourDeplacement(String baseName) {
        Dobo nouveauDobo = new Dobo(null);
        nouveauDobo.setNomDobo(baseName);
        nouveauDobo.setTailleMax(15);
        return insert(nouveauDobo);
    }
}
