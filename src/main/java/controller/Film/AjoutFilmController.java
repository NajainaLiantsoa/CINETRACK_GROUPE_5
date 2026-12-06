package controller.Film;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Film;
import service.FilmService;

import java.time.ZoneId;
import java.sql.Date;

public class FilmController {

    private FilmService filmService;

    // Informations générales
    @FXML
    private TextField txtTitre;
    @FXML
    private ComboBox<String> cbFormGenre;
    @FXML
    private TextField txtDuree;
    @FXML
    private DatePicker dpDateSortie;
    @FXML
    private TextField txtAgeMinimum;
    @FXML
    private TextField txtLangue;
    @FXML
    private TextArea txtSynopsis;

    @FXML
    private TableView<Film> tableFilm;

    @FXML
    private TableColumn<Film, Integer> colId;

    @FXML
    private TableColumn<Film, String> colTitre;

    @FXML
    private TableColumn<Film, String> colGenre;

    @FXML
    private TableColumn<Film, Integer> colDuree;

    @FXML
    private TableColumn<Film, String> colLangue;


    public FilmController() {
        this.filmService = new FilmService();
    }

    @FXML
    public void initialize() {

        System.out.println("Bonjour,partie Film");

        cbFormGenre.setItems(FXCollections.observableArrayList(
                "Action",
                "Aventure",
                "Comédie",
                "Drame",
                "Science-fiction",
                "Horreur",
                "Romance",
                "Thriller",
                "Animation",
                "Fantastique",
                "Documentaire",
                "Policier",
                "Musical"
        ));

    }

    @FXML
    private void viderFormulaire() {
        txtTitre.clear();
        cbFormGenre.setValue(null); // Réinitialise la sélection de la ComboBox
        cbFormGenre.getSelectionModel().clearSelection();
        txtDuree.clear();
        dpDateSortie.setValue(null); // Réinitialise le DatePicker
        txtAgeMinimum.clear();
        txtLangue.clear();
        txtSynopsis.clear();

        // Remettre le focus sur le premier champ si besoin
        if (txtTitre != null) {
            txtTitre.requestFocus();
        }
    }

    @FXML
    public void ajouterFilm() {

        String titre = txtTitre.getText();
        String Genre = cbFormGenre.getValue();
        int duree;
        String synopsis = txtSynopsis.getText();
        Date dateSortie = Date.valueOf(dpDateSortie.getValue());
        int age;
        String langue = txtLangue.getText();
        Boolean etat;


        try {
            duree = Integer.parseInt(txtDuree.getText());
            age =  Integer.parseInt(txtAgeMinimum.getText());
            etat = true;


            Film film_ajouter = new Film(1,titre,Genre,duree,synopsis,dateSortie,age,langue,etat);
            filmService.ajouterFilm(film_ajouter);
            viderFormulaire();

        } catch (NumberFormatException e) {

            System.err.println("Erreur : La durée doit être un nombre entier valide.");
            return;

        }
    }

    @FXML
    public void supprimerFilm() {

    Film filmSelectionne = tableFilm.getSelectionModel().getSelectedItem();

    if (filmSelectionne != null) {

        filmService.supprimerFilm(
            filmSelectionne.getIdFilm()
        );

        tableFilm.setItems(
            FXCollections.observableArrayList(
                filmService.getAllFilms()
            )
        );

        System.out.println("Film supprimé");
    }
}

}