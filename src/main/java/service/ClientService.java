package service;

import dao.Client.ClientDAO;
import dao.Client.ClientDAOImpl;
import model.Client;

import java.util.List;

public class ClientService {

    private final ClientDAO clientDAO;

    public ClientService() {
        this.clientDAO = new ClientDAOImpl();
    }

    public void EnregistrerClient(Client nouveauClient){
        clientDAO.ajouterClient(nouveauClient);
    }

    public List<Client> Lister_Client(){ return clientDAO.getAllClients(); }
}
