package controller.seance;

import dao.seance.SeanceDAOImpl;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Seance;
import service.SeanceService;

import java.time.LocalDateTime;
import java.util.List;

public class ListeSeanceControleur {

    SeanceService seance = new SeanceService();
    @FXML
    private TableView<Seance> tableSeances;

    @FXML
    private TableColumn<Seance, String> colIdFilm;

    @FXML
    private TableColumn<Seance, String> colIdSalle;

    @FXML
    private TableColumn<Seance, LocalDateTime> colDateHeureDebut;

    @FXML
    public void initialize() {

        colIdFilm.setCellValueFactory(
                new PropertyValueFactory<>("titreFilm"));

        colIdSalle.setCellValueFactory(
                new PropertyValueFactory<>("nomSalle"));

        colDateHeureDebut.setCellValueFactory(
                new PropertyValueFactory<>("dateSeance"));

        afficherSeances();
    }

    public void afficherSeances() {
        List<Seance> seances = seance.Recuperer_all_seance();

        tableSeances.setItems(
                FXCollections.observableArrayList(seances)
        );
    }
}
