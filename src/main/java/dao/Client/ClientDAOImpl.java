package dao.Client;

import database.DatabaseConnection;
import model.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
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
        List<Client> Liste_Client = new ArrayList<>();

        String requete_all_client = "SELECT * FROM Client";

        try(    Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(requete_all_client);
                ResultSet Les_Client = statement.executeQuery();
                ){
            while (Les_Client.next()){
                LocalDate date_creation = Les_Client.getDate("date_creation_client").toLocalDate();
                Client nouveau_client = new Client(Les_Client.getInt("id_client"),Les_Client.getString("nom_client"),
                        Les_Client.getString("email_client"),Les_Client.getString("telephone_client"),date_creation);

                Liste_Client.add(nouveau_client);
            }

        }catch (SQLException e){}
        return Liste_Client;
    }
}
