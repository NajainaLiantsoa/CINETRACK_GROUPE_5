package controller.Film;

import dao.Film.FilmDAO;
import dao.Film.FilmDAOImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Film;
import model.Salle;

import java.util.Date;
import java.util.List;

public class ListeFilmController {

    FilmDAO filmdao = new FilmDAOImpl();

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
    public void initialize() {
        System.out.println("Interface Liste des films chargée avec succès !");


        colId.setCellValueFactory(
                new PropertyValueFactory<>("idFilm")
        );
        colTitre.setCellValueFactory(
                new PropertyValueFactory<>("titreFilm")
        );

        colGenre.setCellValueFactory(
                new PropertyValueFactory<>("genreFilm")
        );

        colDuree.setCellValueFactory(
                new PropertyValueFactory<>("dureeFilm")
        );

        colSynopsis.setCellValueFactory(
                new PropertyValueFactory<>("synopsisFilm")
        );

        colDateSortie.setCellValueFactory(
                new PropertyValueFactory<>("dateSortie")
        );

        colAgeMin.setCellValueFactory(
                new PropertyValueFactory<>("ageMinimum")
        );

        colLangue.setCellValueFactory(
                new PropertyValueFactory<>("langue")
        );
        afficherAllFilm();
    }

    public void afficherAllFilm(){
        List<Film> les_films = filmdao.getAllFilms();
        if (les_films.isEmpty()){
            System.out.println("Aucun donnees recu");
        } else {
            ObservableList<Film> observableListFilm = FXCollections.observableArrayList(les_films);
            tableFilms.setItems(observableListFilm);
        }
    }
}
