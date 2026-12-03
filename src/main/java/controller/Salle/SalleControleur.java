package controller.Salle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import service.SalleResultat;
import javafx.fxml.FXML;
import model.Salle;
import service.SalleService;

import java.io.IOException;
import java.util.List;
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
    @FXML
    private  TableColumn<Salle, Void> colAction;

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
        colAction.setCellFactory(param -> new TableCell<Salle, Void>() {

            private final Button btn_modifier = new Button("Modifier");
            private final Button btn_status = new Button("Changer Status");

            private final HBox container = new HBox(10, btn_modifier, btn_status);

            {
                btn_modifier.setOnAction(event -> {

                    Salle salle = getTableView()
                            .getItems()
                            .get(getIndex());

                    afficherDialogSalleModification(salle);
                });

                btn_status.setOnAction(event -> {
                    Salle salle = getTableView()
                            .getItems()
                            .get(getIndex());
                    Salle salle_changer_status = getTableView().getItems().get(getIndex());
                    changer_disponibility(salle);
                    AfficherSalle();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                setGraphic(empty ? null : container);
            }
        });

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

    private void changer_disponibility(Salle salle_dispo) {
        salleService.update_disponibilite(salle_dispo);
    }

    @FXML
    private void afficherDialogSalleModification(Salle salle) {

        try {
            // Charger le fichier FXML
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/Salle/ModificationSalle.fxml")
            );

            Parent contenu = loader.load();

            // Récupérer le contrôleur du formulaire
            ModificationSalleControleur controller = loader.getController();

            // Transmettre l'objet Salle
            controller.get_salle_table(salle);

            // Creation le Dialog
            Dialog<ButtonType> dialog = new Dialog<>();

            dialog.setTitle("Modification d'une salle");
            dialog.setHeaderText("Modifier les informations");

            // Ajouter le contenu FXML
            dialog.getDialogPane().setContent(contenu);

            // Afficher
            dialog.showAndWait();
            AfficherSalle();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
