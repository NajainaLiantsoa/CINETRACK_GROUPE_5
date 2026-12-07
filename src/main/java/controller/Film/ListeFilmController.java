package controller.Film;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.fxml.FXML;
import model.Film;
import service.FilmService; // Assurez-vous d'avoir votre service

import java.io.IOException;
import java.util.Date;
import java.util.List;

public class ListeFilmController {

    private final FilmService filmService = new FilmService();

    @FXML
    private TextField txtRecherche;
    @FXML
    private Button btnRechercher;
    @FXML
    private Button btnActualiser;
    @FXML
    private TableView<Film> tableFilms;
    @FXML
    private TableColumn<Film, Integer> colId;
    @FXML
    private TableColumn<Film, String> colTitre;
    @FXML
    private TableColumn<Film, String> colGenre;
    @FXML
    private TableColumn<Film, Integer> colDuree;
    @FXML
    private TableColumn<Film, String> colSynopsis;
    @FXML
    private TableColumn<Film, Date> colDateSortie;
    @FXML
    private TableColumn<Film, Integer> colAgeMin;
    @FXML
    private TableColumn<Film, String> colLangue;
    @FXML
    private TableColumn<Film, Boolean> colEtat;
    @FXML
    private TableColumn<Film, Void> colActions;

    @FXML
    public void initialize() {
        System.out.println("ListeFilmController initialisé !");

        colId.setCellValueFactory(new PropertyValueFactory<>("idFilm"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titreFilm"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("genreFilm"));
        colDuree.setCellValueFactory(new PropertyValueFactory<>("dureeFilm"));
        colSynopsis.setCellValueFactory(new PropertyValueFactory<>("synopsisFilm"));
        colDateSortie.setCellValueFactory(new PropertyValueFactory<>("dateSortie"));
        colAgeMin.setCellValueFactory(new PropertyValueFactory<>("ageMinimum"));
        colLangue.setCellValueFactory(new PropertyValueFactory<>("langue"));
        colEtat.setCellValueFactory(new PropertyValueFactory<>("etat"));

        // Configuration de la colonne d'actions avec les boutons Modifier et Supprimer (ou autre)
        colActions.setCellFactory(param -> new TableCell<Film, Void>() {

            private final Button btn_modifier = new Button("Modifier");
            private final Button btn_supprimer = new Button("Supprimer");
            private final HBox container = new HBox(10, btn_modifier, btn_supprimer);

            {
                btn_modifier.setOnAction(event -> {
                    Film film = getTableView().getItems().get(getIndex());
                    afficherDialogFilmModification(film);
                });

                btn_supprimer.setOnAction(event -> {
                    Film film = getTableView().getItems().get(getIndex());
                    filmService.supprimerFilm(film.getIdFilm());
                    afficherAllFilm();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : container);
            }
        });

        afficherAllFilm();
    }

    private void afficherMessage(Alert.AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void afficherAllFilm() {
        List<Film> les_films = filmService.getAllFilms();
        if (les_films.isEmpty()) {
            afficherMessage(Alert.AlertType.INFORMATION,
                    "Message Information", "Aucun film enregistré dans la base de données");
        } else {
            ObservableList<Film> observableListFilm = FXCollections.observableArrayList(les_films);
            tableFilms.setItems(observableListFilm);
        }
    }

    @FXML
    private void afficherDialogFilmModification(Film film) {
        try {
            // Charger le fichier FXML du formulaire de modification
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/Film/ModificationFilm.fxml")
            );

            Parent contenu = loader.load();

            // Récupérer le contrôleur du formulaire
            ModifierFilmControleur controller = loader.getController();

            // Transmettre l'objet Film
            controller.get_film_table(film);

            // Créer le Dialog
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Modification d'un film");
            dialog.setHeaderText("Modifier les informations du film");

            // Ajouter le contenu FXML au DialogPane
            dialog.getDialogPane().setContent(contenu);
            dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

            // Afficher et attendre la fermeture
            dialog.showAndWait();

            // Rafraîchir le tableau après fermeture de la boîte de dialogue
            afficherAllFilm();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}