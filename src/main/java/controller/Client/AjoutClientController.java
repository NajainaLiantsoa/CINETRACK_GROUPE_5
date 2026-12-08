package controller.Client;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Client;
import service.ClientService;

public class AjoutClientController {

    @FXML
    private TextField nomClientField;

    @FXML
    private TextField telephoneClientField;

    @FXML
    private TextField emailClientField;

    @FXML
    private Button annulerButton;

    @FXML
    private Button enregistrerButton;

    private ClientService service = new ClientService();

    @FXML
    public void initialize() {
        annulerButton.setOnAction(event -> {
            nomClientField.clear();
            telephoneClientField.clear();
            emailClientField.clear();
        });
    }

    public void ClearFormulaire(){
        nomClientField.clear();
        telephoneClientField.clear();
        emailClientField.clear();
    }

    @FXML
    private void ajouterClient() {

        String nom = nomClientField.getText().trim();
        String telephone = telephoneClientField.getText().trim();
        String email = emailClientField.getText().trim();

        if (nom.isEmpty() || telephone.isEmpty()) {
            afficherMessage("Erreur",
                    "Veuillez remplir le nom et le téléphone.");
            return;
        }
        Client nouveau_client = new Client(1,nom,telephone,email,null);
        service.EnregistrerClient(nouveau_client);

        afficherMessage("Succès",
                "Les informations du client sont prêtes à être enregistrées.");

        ClearFormulaire();
    }

    private void afficherMessage(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
