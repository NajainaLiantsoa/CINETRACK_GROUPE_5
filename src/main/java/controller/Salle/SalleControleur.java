package controller.Salle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import java.io.IOException;
import java.util.List;
import static java.lang.Boolean.TRUE;

import service.SalleResultat;
import javafx.fxml.FXML;
import model.Salle;
import service.SalleService;

public class SalleControleur {
    // Creation des Variable et mise en relation avec l'id dans le FXM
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

    // Sans injection de dependance
    private final SalleService salleService = new SalleService();

    // Cette initialize sert a prepare et initialiser l'interface graphique apres l'execution du FXML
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

    // Pour afficher des message dans une dialogue
    private void afficherMessage(Alert.AlertType type, String titre, String message) {

        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public void ajouter_Salle() {

        String nom = nomSalle.getText();
        String nombre_en_String = CapaciteSalle.getText();
        int capacite;

        if (nom.isEmpty() || nombre_en_String.isEmpty()) {
            afficherMessage(Alert.AlertType.ERROR, "Champs obligatoires",
                    "Veuillez renseigner le nom et la capacité de la salle.");
        } else {

            try {
                capacite = Integer.parseInt(CapaciteSalle.getText());

                Salle salle = new Salle(0, nom, capacite, TRUE);
                SalleResultat resultat = salleService.InsertionSalle(salle);

                switch (resultat) {
                    case INSERTION_REUSSIE:
                        afficherMessage(Alert.AlertType.INFORMATION,
                                "Salle ajoutée", "La salle a été ajoutée avec succès et est disponible par défaut.");
                        AfficherSalle();
                        break;

                    case ERREUR_INSERTION:
                        afficherMessage(Alert.AlertType.ERROR,
                                "Erreur dans l'ajout du salle", "Veuillez contactez le responsable informatique");
                        break;

                    case NOM_EXISTANT:
                        afficherMessage(Alert.AlertType.ERROR,
                                "Salle déjà existante", "Une salle portant ce nom existe déjà.");
                        break;

                    case SALLE_NULL:
                        afficherMessage(Alert.AlertType.ERROR,
                                "Champs obligatoires", "Veuillez renseigner le nom et la capacité de la salle.");
                        break;

                    case CAPACITE_INVALIDE:
                        afficherMessage(Alert.AlertType.INFORMATION,
                                "Capacité invalide", "La capacité doit être un nombre entier valide.");
                        break;
                }

            } catch (NumberFormatException e) {

                afficherMessage(Alert.AlertType.ERROR, "Échec de l'enregistrement",
                        "Impossible d'enregistrer la salle. Veuillez réessayer ultérieurement.");

                nomSalle.clear();

            }
            nomSalle.clear();
            CapaciteSalle.clear();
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

            // Récupérer le controleur du formulaire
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
