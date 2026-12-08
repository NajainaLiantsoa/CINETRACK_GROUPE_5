package service;

import dao.Client.ClientDAO;
import dao.Client.ClientDAOImpl;
import model.Client;

public class ClientService {

    private final ClientDAO clientDAO;

    public ClientService() {
        this.clientDAO = new ClientDAOImpl();
    }

    public void EnregistrerClient(Client nouveauClient){
        clientDAO.ajouterClient(nouveauClient);
    }
}
