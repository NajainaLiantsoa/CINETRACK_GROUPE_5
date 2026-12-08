package controller.Tarifs;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import model.Tarifs;
import service.TarifsService;

public class TarifsController {

    private TarifsService tarifService;

    @FXML
    private TextField txtnomtarifs;

    @FXML
    private TextField txtdsctarifs;

    @FXML
    private TextField txtprxtarifs;

    public TarifsController() {
        this.tarifService = new TarifsService();
    }

    public TarifsController(TarifsService tarifService) {
        this.tarifService = tarifService;
    }

    @FXML
    private void handleAjouterTarif() {
        String nomtarifs = txtnomtarifs.getText().trim();
        String descitarifs = txtdsctarifs.getText().trim();
        String prixText = txtprxtarifs.getText().trim();

        if (nomtarifs.isEmpty() || prixText.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champ manquant", "Veuillez saisir au moins le nom et le prix.");
            return;
        }

        try {
            int prctarifs = Integer.parseInt(prixText);
            boolean etat = true;

            Tarifs tarifsAjouter = new Tarifs(1, nomtarifs, descitarifs, prctarifs, etat);
            tarifService.ajouteTarifs(tarifsAjouter);

            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Tarif ajouté avec succès.");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Prix invalide", "Le prix doit être un nombre entier valide.");
        }
    }

    private void clearFields() {
        txtnomtarifs.clear();
        txtdsctarifs.clear();
        txtprxtarifs.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}