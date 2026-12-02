package controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import model.Film;
import service.FilmService;

public class FilmController {

    private FilmService filmService = new FilmService();

    @FXML 
    private TextField txtTitre;

    @FXML 
    private TextField txtGenre;
    @FXML 
    private TextField txtDuree;

    @FXML 
    private TextField txtSynopsis;

    @FXML 
    private TextField txtAgeMinimum;

    @FXML 
    private TextField txtLangue;

    @FXML 
    private DatePicker dpDateSortie;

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
    
    }
    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @FXML
    public void ajouterFilm() {

        Film film = new Film();

        film.setTitreFilm(txtTitre.getText());
        film.setGenreFilm(txtGenre.getText());
        try {
            int duree = Integer.parseInt(txtDuree.getText());
            film.setDureeFilm(duree);
        } catch (NumberFormatException e) {
            System.err.println("Erreur : La durée doit être un nombre entier valide.");
            return;
        }
        film.setSynopsisFilm(txtSynopsis.getText());
        film.setDateSortie(dpDateSortie.getValue());
        film.setAgeMinimum(Integer.parseInt(txtAgeMinimum.getText()));
        film.setLangue(txtLangue.getText());

        filmService.ajouterFilm(film);

        System.out.println("Film ajouté");
    }

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("idFilm"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titreFilm"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("genreFilm"));
        colDuree.setCellValueFactory(new PropertyValueFactory<>("dureeFilm"));
        colLangue.setCellValueFactory(new PropertyValueFactory<>("langue"));

        tableFilm.setItems(
            FXCollections.observableArrayList(
                filmService.getAllFilms()
            )
        );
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