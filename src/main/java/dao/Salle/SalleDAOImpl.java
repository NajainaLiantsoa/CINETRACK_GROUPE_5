package dao.Salle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DatabaseConnection;
import model.Salle;

public class SalleDAOImpl implements SalleDAO {

    @Override
    public boolean ajouterSalle(Salle salle) {
        String Requete_ajout_salle = "INSERT INTO Salle (nom_salle,capacite_salle) VALUES (?,?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(Requete_ajout_salle)) {

            ps.setString(1, salle.getNomSalle());
            ps.setInt(2, salle.getCapaciteSalle());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


    @Override
    public boolean updateSalle(Salle salle) {
        // Requête UPDATE
        String Requete_Modif_Salle = "UPDATE Salle SET nom_salle = ? ,capacite_salle = ? WHERE id_salle = ?  ";
        boolean etat = false;

        try(Connection connexion = DatabaseConnection.getConnection();
        PreparedStatement prepare = connexion.prepareStatement(Requete_Modif_Salle)) {

            prepare.setString(1,salle.getNomSalle());
            prepare.setInt(2,salle.getCapaciteSalle());
            prepare.setInt(3,salle.getIdSalle());

            prepare.executeUpdate();
            etat = true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return etat;
    }

    @Override
    public void supprimerSalle(int idSalle) {
        // Requête DELETE
    }

    @Override
    public Salle getSalleById(int idSalle) {
        Salle SalleRecupId = null;

        String Requete_seletionner_salle = "SELECT id_salle,nom_salle,capacite_salle,statut_salle FROM Salle WHERE id_salle = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(Requete_seletionner_salle)) {

            ps.setInt(1,idSalle);
            ResultSet Salle_base = ps.executeQuery();

            if(Salle_base.next()){
                String nom_salle = Salle_base.getString("nom_salle");
                int capacite = Salle_base.getInt("capacite_salle");
                boolean status = Salle_base.getBoolean("statut_salle");

                SalleRecupId = new Salle(idSalle,nom_salle,capacite,status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return SalleRecupId;
    }

    @Override
    public boolean updateStatusSalle(Salle salle) {
        String Requete_Modif_Salle = "UPDATE Salle SET statut_salle = ? WHERE id_salle = ?  ";
        boolean etat = false;

        try(Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement prepare = connexion.prepareStatement(Requete_Modif_Salle)) {

            prepare.setBoolean(1,salle.getStatutSalle());
            prepare.setInt(2,salle.getIdSalle());

            prepare.executeUpdate();
            etat = true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return etat;
    }

    @Override
    public List<Salle> getAllSalles() {
        // Requête SELECT

        List<Salle> liste_salle = new ArrayList<>();

        String Requete_seletionner_salle = "SELECT id_salle,nom_salle,capacite_salle,statut_salle FROM Salle ORDER BY id_salle ASC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(Requete_seletionner_salle);
             ResultSet Salle_base = ps.executeQuery()) {

            while (Salle_base.next()){
                int id_salle = Salle_base.getInt("id_salle");
                String nom_salle = Salle_base.getString("nom_salle");
                int capacite = Salle_base.getInt("capacite_salle");
                boolean status = Salle_base.getBoolean("statut_salle");

                Salle salle_ajouter = new Salle(id_salle,nom_salle,capacite,status);
                liste_salle.add(salle_ajouter);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste_salle;
    }
}
