package controller.Tarifs;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import model.Tarifs;
import service.TarifsService;

import java.io.IOException;
import java.util.List;

public class ListeTarifControleur {

    private final TarifsService tarifService = new TarifsService();

    @FXML
    private TextField txtRecherche;
    @FXML
    private Button btnRechercher;
    @FXML
    private Button btnActualiser;
    @FXML
    private TableView<Tarifs> tableTarifs;
    @FXML
    private TableColumn<Tarifs, Integer> colIdTarif;
    @FXML
    private TableColumn<Tarifs, String> colNomTarif;
    @FXML
    private TableColumn<Tarifs, String> colDescTarif;
    @FXML
    private TableColumn<Tarifs, Number> colPrixTarif;
    @FXML
    private TableColumn<Tarifs, Boolean> colStatutTarif;
    @FXML
    private TableColumn<Tarifs, Void> colActions;

    @FXML
    public void initialize() {
        System.out.println("ListeTarifControleur initialisé !");

        colIdTarif.setCellValueFactory(new PropertyValueFactory<>("idTarif"));
        colNomTarif.setCellValueFactory(new PropertyValueFactory<>("nomTarif"));
        colDescTarif.setCellValueFactory(new PropertyValueFactory<>("descriptionTarif"));
        colPrixTarif.setCellValueFactory(new PropertyValueFactory<>("prixTarif"));
        colStatutTarif.setCellValueFactory(new PropertyValueFactory<>("statutTarif"));

        colActions.setCellFactory(param -> new TableCell<Tarifs, Void>() {

            private final Button btnModifier = new Button("Modifier");
            private final Button btnSupprimer = new Button("Supprimer");
            private final HBox container = new HBox(10, btnModifier, btnSupprimer);

           /* {
                btnModifier.setOnAction(event -> {
                    Tarifs tarif = getTableView().getItems().get(getIndex());
                    afficherDialogTarifModification(tarif);
                });

                btnSupprimer.setOnAction(event -> {
                    Tarifs tarif = getTableView().getItems().get(getIndex());
                    tarifService.supprimerTarif(tarif.getIdTarif());
                    afficherAllTarifs();
                });
            }*/

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : container);
            }
        });

        afficherAllTarifs();
    }

    @FXML
    public void afficherAllTarifs() {
        List<Tarifs> lesTarifs = tarifService.getAllTarifs();
        if (lesTarifs.isEmpty()) {
            tableTarifs.getItems().clear();
            afficherMessage(Alert.AlertType.INFORMATION,
                    "Message Information", "Aucun tarif enregistré dans la base de données");
        } else {
            ObservableList<Tarifs> observableListTarifs = FXCollections.observableArrayList(lesTarifs);
            tableTarifs.setItems(observableListTarifs);
        }
    }

    private void afficherMessage(Alert.AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /*@FXML
    private void afficherDialogTarifModification(Tarifs tarif) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/Tarifs/ModificationTarif.fxml")
            );

            Parent contenu = loader.load();

            // Adapter selon le nom de ton contrôleur et de sa méthode de réception
            ModifierTarifControleur controller = loader.getController();
            controller.get_tarif_table(tarif);

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Modification d'un tarif");
            dialog.setHeaderText("Modifier les informations du tarif");

            dialog.getDialogPane().setContent(contenu);
            dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

            dialog.showAndWait();

            afficherAllTarifs();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/
}