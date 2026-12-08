package dao.Tarifs;

import database.DatabaseConnection;
import model.Tarifs;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TarifsDAOImpl implements TarifsDAO {

    @Override
    public boolean insertTarif(Tarifs tarif) {
        String requeteInsertTarif =
                "INSERT INTO Tarif (nom_tarif, description_tarif, prix_tarif) VALUES (?, ?, ?)";

        try (Connection connexion = DatabaseConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(requeteInsertTarif)) {

            statement.setString(1, tarif.getNomTarif());
            statement.setString(2, tarif.getDescriptionTarifs());
            statement.setBigDecimal(3, BigDecimal.valueOf(tarif.getPrixTarifs()));

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void modifierTarif(Tarifs tarif) {
    }

    @Override
    public void supprimerTarif(int idTarif) {
    }

    @Override
    public Tarifs rechercherTarif(int idTarif) {
        return null;
    }

    @Override
    public List<Tarifs> getAllTarifs() {
        List<Tarifs> tarifsList = new ArrayList<>();
        String requeteSelectAll =
                "SELECT id_tarif, nom_tarif, description_tarif, prix_tarif, statut_tarif FROM Tarif ORDER BY id_tarif ASC";

        try (Connection connexion = DatabaseConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(requeteSelectAll);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                Tarifs tarif = new Tarifs(
                        rs.getInt("id_tarif"),
                        rs.getString("nom_tarif"),
                        rs.getString("description_tarif"),
                        rs.getInt("prix_tarif"),
                        rs.getBoolean("statut_tarif")
                );
                tarifsList.add(tarif);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tarifsList;
    }
}