package tn.univ.dao;

import tn.univ.model.Objet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ObjetDAO {

    public boolean ajouter(Objet objet) {
        String sql = """
                INSERT INTO objets
                (nom, categorie, lieu, dateDeclaration, statut, description)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, objet.getNom());
            ps.setString(2, objet.getCategorie());
            ps.setString(3, objet.getLieu());
            ps.setString(4, objet.getDateDeclaration());
            ps.setString(5, objet.getStatut());
            ps.setString(6, objet.getDescription());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur ajout : " + e.getMessage());
            return false;
        }
    }

    public List<Objet> listerTous() {
        List<Objet> objets = new ArrayList<>();
        String sql = "SELECT * FROM objets ORDER BY id DESC";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                objets.add(new Objet(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("categorie"),
                        rs.getString("lieu"),
                        rs.getString("dateDeclaration"),
                        rs.getString("statut"),
                        rs.getString("description")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Erreur lecture : " + e.getMessage());
        }

        return objets;
    }

    public boolean supprimer(int id) {
        String sql = "DELETE FROM objets WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur suppression : " + e.getMessage());
            return false;
        }
    }
}
