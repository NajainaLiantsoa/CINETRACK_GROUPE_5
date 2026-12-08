package controller.seance;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.Film;
import model.Salle;
import model.Seance;
import service.FilmService;
import service.SalleService;
import service.SeanceService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ModifierSeanceControleur {

    @FXML
    private ComboBox<Salle> cbSalle;
    @FXML
    private ComboBox<Film> cbFilm;
    @FXML
    private DatePicker dpDateSeance;
    @FXML
    private TextField txtHeureDebut;
    @FXML
    private Label lblIdSeanc;

    private Seance seance;
    private final SeanceService seanceService = new SeanceService();
    private final SalleService salleService = new SalleService();
    private final FilmService filmService = new FilmService();

    private static final DateTimeFormatter HEURE_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    public void initialize() {
        cbSalle.setItems(FXCollections.observableArrayList(salleService.listerTouteSalle()));
        cbFilm.setItems(FXCollections.observableArrayList(filmService.getAllFilms()));

        cbSalle.setConverter(new StringConverter<>() {
            @Override
            public String toString(Salle salle) {
                return salle == null ? "" : salle.getNomSalle(); // À adapter si la méthode s'appelle getNom()
            }

            @Override
            public Salle fromString(String string) {
                return null;
            }
        });

        cbFilm.setConverter(new StringConverter<>() {
            @Override
            public String toString(Film film) {
                return film == null ? "" : film.getTitreFilm();
            }

            @Override
            public Film fromString(String string) {
                return null;
            }
        });
    }

    private void afficherMessage(Alert.AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void get_seance_table(Seance seanceTable) {
        this.seance = seanceTable;
        lblIdSeanc.setText("Modifier la séance N° " + seance.getIdSeance());

        for (Salle s : cbSalle.getItems()) {
            if (s.getIdSalle() == seance.getIdSalle()) { // À adapter si getId()
                cbSalle.setValue(s);
                break;
            }
        }

        for (Film f : cbFilm.getItems()) {
            if (f.getIdFilm() == seance.getIdFilm()) {
                cbFilm.setValue(f);
                break;
            }
        }

        LocalDateTime dateTime = seance.getDateSeance();
        if (dateTime != null) {
            dpDateSeance.setValue(dateTime.toLocalDate());
            txtHeureDebut.setText(dateTime.toLocalTime().format(HEURE_FORMAT));
        }
    }

    public void modifierSeance() {
        Salle salleNew = cbSalle.getValue();
        Film filmNew = cbFilm.getValue();
        LocalDate dateNew = dpDateSeance.getValue();
        String heureStr = txtHeureDebut.getText();

        if (salleNew == null || filmNew == null || dateNew == null || heureStr == null || heureStr.trim().isEmpty()) {
            afficherMessage(Alert.AlertType.ERROR, "Manque d'information", "Veuillez remplir les champs obligatoires !");
        } else {
            try {
                LocalTime heureNew = LocalTime.parse(heureStr.trim());
                LocalDateTime dateTimeNew = LocalDateTime.of(dateNew, heureNew);

                this.seance.setIdSalle(salleNew.getIdSalle()); // À adapter si getId()
                this.seance.setNomSalle(salleNew.getNomSalle()); // À adapter si getNom()
                this.seance.setIdFilm(filmNew.getIdFilm());
                this.seance.setTitreFilm(filmNew.getTitreFilm());
                this.seance.setDateSeance(dateTimeNew);

                seanceService.modifierSeance(this.seance);

                Stage stage = (Stage) txtHeureDebut.getScene().getWindow();
                stage.close();

            } catch (DateTimeParseException e) {
                afficherMessage(Alert.AlertType.ERROR, "Erreur de format", "L'heure de début doit être valide (ex. 14:30 ou 14:30:00) !");
            }
        }
    }
}