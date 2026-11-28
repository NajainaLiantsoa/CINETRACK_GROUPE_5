package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import service.SalleResultat;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import model.Salle;
import service.SalleService;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import static java.lang.Boolean.TRUE;


public class SalleControleur {
    @FXML
    private TextField nomSalle;
    @FXML
    private TextField CapaciteSalle;
    @FXML
    private TableView<Salle> tableau_salle;
    @FXML
    private TableColumn<Salle, String> colType;

    @FXML
    private TableColumn<Salle, Integer> colCapacite;

    @FXML
    private TableColumn<Salle, String> colStatut;

    private final SalleService salleService = new SalleService();

    @FXML
    public void initialize() {
        System.out.println("SalleControleur initialise !");

        colType.setCellValueFactory(
                new PropertyValueFactory<>("nomSalle")
        );

        colCapacite.setCellValueFactory(
                new PropertyValueFactory<>("capaciteSalle")
        );

        colStatut.setCellValueFactory(
                new PropertyValueFactory<>("statutSalle")
        );

        AfficherSalle();
    }

    private void afficherMessage(Alert.AlertType type, String titre, String message) {

        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public void ajouter_Salle(){

        String nom = nomSalle.getText();
        String nombre_en_String = CapaciteSalle.getText();
        int capacite;

        if (nom.isEmpty() || nombre_en_String.isEmpty()) {
            afficherMessage(Alert.AlertType.ERROR, "Erreur",
                    "Aucun donner inserer dans les champs !");
        } else {

            try {
                capacite = Integer.parseInt(CapaciteSalle.getText());

                Salle salle = new Salle(0, nom, capacite, TRUE);
                SalleResultat resultat = salleService.InsertionSalle(salle);

                switch(resultat) {
                    case INSERTION_REUSSIE:
                        afficherMessage(Alert.AlertType.INFORMATION,
                            "Message Succès", "Salle ajoutée avec succès ! Salle disponible par défaut");
                    break;

                    case ERREUR_INSERTION:
                        afficherMessage(Alert.AlertType.ERROR,
                                "Erreur dans l'ajout du salle", "Veuillez contactez le responsable informatique");
                        break;

                    case NOM_VIDE,SALLE_NULL:
                        afficherMessage(Alert.AlertType.ERROR,
                                "Erreur sur les donnees envoyer", "Les donnees envoyer ne sont pas conforme");
                        break;

                    case CAPACITE_INVALIDE:
                        afficherMessage(Alert.AlertType.INFORMATION,
                                "Capacité Negatives", "Une salle doit avoir une 1 place au moins");
                        break;
                }

            } catch (NumberFormatException e) {

                afficherMessage(Alert.AlertType.ERROR, "Error",
                        "Probleme lors du convertion!");

                nomSalle.clear();

            }
        }
    }

    private void AfficherSalle() {
        List<Salle> les_salles = salleService.listerTouteSalle();
        if (les_salles.isEmpty()){
            afficherMessage(Alert.AlertType.INFORMATION,
                    "Message Information", "Il y a aucune salle enregistrer dans la base de données");
        } else {
            ObservableList<Salle> observableListSalle = FXCollections.observableArrayList(les_salles);
            tableau_salle.setItems(observableListSalle);
        }
    }

}
