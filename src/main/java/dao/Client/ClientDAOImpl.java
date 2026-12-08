package dao.Client;

import database.DatabaseConnection;
import model.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class ClientDAOImpl implements ClientDAO{

    @Override
    public void ajouterClient(Client client) {
        String requete_ajout_client = "INSERT INTO client (nom_client,telephone_client,email_client) VALUES (?,?,?)";

        try(Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement statement = connexion.prepareStatement(requete_ajout_client)){

            statement.setString(1, client.getNomClient());
            statement.setString(2, client.getTelephoneClient());
            statement.setString(3, client.getEmailClient());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Client recupererInfo(int idClient) {
        return null;
    }

    @Override
    public void modifierClient(Client client) {

    }

    @Override
    public void supprimerClient(int idClient) {

    }

    @Override
    public List<Client> getAllClients() {
        return List.of();
    }
}
