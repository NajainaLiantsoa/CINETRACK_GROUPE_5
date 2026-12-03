package dao.seance;

import model.Seance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import database.DatabaseConnection;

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
        return List.of();
    }
}
