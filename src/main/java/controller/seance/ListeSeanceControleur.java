package controller.seance;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.Seance;
import service.SeanceService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ListeSeanceControleur {

    private final SeanceService seanceService = new SeanceService();

    @FXML
    private TableView<Seance> tableSeances;

    @FXML
    private TableColumn<Seance, String> colIdFilm;

    @FXML
    private TableColumn<Seance, String> colIdSalle;

    @FXML
    private TableColumn<Seance, LocalDateTime> colDateHeureDebut;

    @FXML
    private TableColumn<Seance, Void> colActions;

    @FXML
    public void initialize() {
        colIdFilm.setCellValueFactory(new PropertyValueFactory<>("titreFilm"));
        colIdSalle.setCellValueFactory(new PropertyValueFactory<>("nomSalle"));
        colDateHeureDebut.setCellValueFactory(new PropertyValueFactory<>("dateSeance"));

        colActions.setCellFactory(param -> new TableCell<Seance, Void>() {

            private final Button btnModifier = new Button("Modifier");
            private final Button btnSupprimer = new Button("Supprimer");
            private final HBox container = new HBox(10, btnModifier, btnSupprimer);

            {
                btnModifier.setOnAction(event -> {
                    Seance seanceSelectionnee = getTableView().getItems().get(getIndex());
                    afficherDialogSeanceModification(seanceSelectionnee);
                });

                btnSupprimer.setOnAction(event -> {
                    Seance seanceSelectionnee = getTableView().getItems().get(getIndex());
                    confirmerEtSupprimer(seanceSelectionnee);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : container);
            }
        });

        afficherSeances();
    }

    private void afficherDialogSeanceModification(Seance seanceSelectionnee) {
        if (seanceSelectionnee == null) {
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/seance/ModificationSeance.fxml")
            );
            Parent contenu = loader.load();

            ModifierSeanceControleur controller = loader.getController();
            controller.get_seance_table(seanceSelectionnee);

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Modification d'une séance");
            dialog.setHeaderText("Modifier les informations de la séance");
            dialog.getDialogPane().setContent(contenu);
            dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

            dialog.showAndWait();
            afficherSeances();

        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Impossible d'ouvrir le formulaire de modification.");
            alert.showAndWait();
        }
    }

    private void confirmerEtSupprimer(Seance seanceSelectionnee) {
        if (seanceSelectionnee == null) {
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText(null);
        confirmation.setContentText("Supprimer la séance N° " + seanceSelectionnee.getIdSeance() + " ?");

        Optional<ButtonType> choix = confirmation.showAndWait();
        if (choix.isPresent() && choix.get() == ButtonType.OK) {
            // À décommenter une fois supprimerSeance(int idSeance) ajouté dans SeanceService
            // seanceService.supprimerSeance(seanceSelectionnee.getIdSeance());
            afficherSeances();
        }
    }

    public void afficherSeances() {
        List<Seance> seances = seanceService.Recuperer_all_seance();
        tableSeances.setItems(FXCollections.observableArrayList(seances));
    }
}