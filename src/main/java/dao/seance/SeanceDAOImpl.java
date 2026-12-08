package dao.seance;

import model.Seance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import database.DatabaseConnection;
import java.sql.Timestamp;

public class SeanceDAOImpl implements SeanceDAO {

    @Override
    public boolean insererSeance(Seance seance) {
        boolean is_insert = false;
        String requete_ajout_seance = "INSERT INTO seance (id_film,id_salle,date_heure_debut) VALUES (?,?,?)";

        try(Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement statement = connexion.prepareStatement(requete_ajout_seance)) {

            statement.setInt(1, seance.getIdFilm());
            statement.setInt(2, seance.getIdSalle());
            statement.setObject(3, seance.getDateSeance());

            statement.executeUpdate();
            is_insert = true;

        } catch(SQLException e){
            e.printStackTrace();

        }

        return is_insert;

    }

    @Override
    public void modifierSeance(Seance seance) {
        if (seance == null) {
            return;
        }

        String requete_update = "UPDATE Seance SET id_film = ?, id_salle = ?, date_heure_debut = ?, is_delete = ? WHERE id_seance = ?";
        try (Connection connexion = DatabaseConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(requete_update)) {

            statement.setInt(1, seance.getIdFilm());
            statement.setInt(2, seance.getIdSalle());
            statement.setTimestamp(3, seance.getDateSeance() != null ? Timestamp.valueOf(seance.getDateSeance()) : null);
            statement.setBoolean(4, false); // ou seance.isDelete() si vous avez ce champ dans Seance
            statement.setInt(5, seance.getIdSeance());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimerSeance(int idSeance) {

    }

    @Override
    public Seance rechercherSeance(int idSeance) {
        return null;
    }

    @Override
    public List<Seance> getAllSeances() {
        List<Seance> Liste_seance = new ArrayList<>();

        String requete_recuperation_seance = "SELECT * FROM seance";

        try(Connection connexion = DatabaseConnection.getConnection();
        PreparedStatement statement = connexion.prepareStatement(requete_recuperation_seance);
        ResultSet requete_resultat = statement.executeQuery();
        ){
            while (requete_resultat.next()){
                int seance_id = requete_resultat.getInt("id_seance");
                int film_id = requete_resultat.getInt("id_film");
                int salle_id = requete_resultat.getInt("id_salle");
                LocalDateTime datetime = requete_resultat.getTimestamp("date_heure_debut").toLocalDateTime();

                Seance ligne_seance = new Seance(seance_id,film_id,salle_id,datetime);
                Liste_seance.add(ligne_seance);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Liste_seance;
    }
}
