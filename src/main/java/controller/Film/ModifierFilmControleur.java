package controller.Film;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Film;
import service.FilmService;

import java.sql.Date;

public class ModifierFilmControleur {

    @FXML
    private TextField txtTitre;
    @FXML
    private TextField txtGenre;
    @FXML
    private TextField txtDuree;
    @FXML
    private TextArea txtSynopsis;
    @FXML
    private TextField txtAgeMin;
    @FXML
    private TextField txtLangue;
    @FXML
    private CheckBox chkEtat;
    @FXML
    private Label lblIdFilm;

    private Film film;
    private final FilmService filmService = new FilmService();

    public void initialize() {
        // Initialisation si nécessaire
    }

    private void afficherMessage(Alert.AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void get_film_table(Film filmTable) {
        this.film = filmTable;
        lblIdFilm.setText("Modifier le film N° " + film.getIdFilm());

        txtTitre.setText(film.getTitreFilm());
        txtGenre.setText(film.getGenreFilm());
        txtDuree.setText(String.valueOf(film.getDureeFilm()));
        txtSynopsis.setText(film.getSynopsisFilm());
        txtAgeMin.setText(String.valueOf(film.getAgeMinimum()));
        txtLangue.setText(film.getLangue());
        chkEtat.setSelected(film.getEtat());
    }

    public void modifierFilm() {
        String titreNew = txtTitre.getText();
        String genreNew = txtGenre.getText();
        String dureeStr = txtDuree.getText();
        String synopsisNew = txtSynopsis.getText();
        String ageMinStr = txtAgeMin.getText();
        String langueNew = txtLangue.getText();
        boolean etatNew = chkEtat.isSelected();

        if (titreNew.isEmpty() || genreNew.isEmpty() || dureeStr.isEmpty()) {
            afficherMessage(Alert.AlertType.ERROR, "Manque d'information", "Veuillez remplir les champs obligatoires !");
        } else {
            try {
                int dureeNew = Integer.parseInt(dureeStr);
                int ageMinNew = Integer.parseInt(ageMinStr);

                this.film.setTitreFilm(titreNew);
                this.film.setGenreFilm(genreNew);
                this.film.setDureeFilm(dureeNew);
                this.film.setSynopsisFilm(synopsisNew);
                this.film.setAgeMinimum(ageMinNew);
                this.film.setLangue(langueNew);
                this.film.setEtat(etatNew);

                // Appeler le service pour mettre à jour en base
                filmService.modifierFilm(this.film);

                // Fermer la fenêtre / le dialog
                Stage stage = (Stage) txtTitre.getScene().getWindow();
                stage.close();

            } catch (NumberFormatException e) {
                afficherMessage(Alert.AlertType.ERROR, "Erreur de format", "La durée et l'âge minimum doivent être des nombres valides !");
            }
        }
    }
}