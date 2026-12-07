package controller.seance;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import model.Film;
import model.Salle;
import service.SeanceService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class AjoutSeanceControleur {
    @FXML
    private ComboBox<Salle> cbSalle;
    @FXML
    private ComboBox<Film> cbFilm;
    @FXML
    private DatePicker dpDateSeance;
    @FXML
    private TextField txtHeureDebut;

    private SeanceService seanceService = new SeanceService();

    @FXML
    public void initialize(){
        recupererListefilm();
        recupererListeSalle();
    }

    public void Clear_champ_formulaire(){
        dpDateSeance.setValue(null);
        txtHeureDebut.clear();
        cbSalle.setValue(null);
        cbFilm.setValue(null);
    }
     public void recupererListeSalle(){
         List<Salle> liste_des_salles = seanceService.Salle_disponible();
         cbSalle.getItems().clear();
         for (Salle salle : liste_des_salles) {
             cbSalle.getItems().add(salle);
         }
     }

     public void recupererListefilm() {
        List<Film> liste_des_films = seanceService.Film_disponible();
        if(liste_des_films.isEmpty()){
            System.out.println("Film empty");
        }
         cbFilm.getItems().clear();
         for (Film film : liste_des_films){
             cbFilm.getItems().add(film);
         }
     }

     public void Enregistrer_seance() {
        int idFilm =  cbFilm.getValue().getIdFilm();
        int idSalle = cbSalle.getValue().getIdSalle();
        LocalDate dateseance = dpDateSeance.getValue();
        LocalTime heureseance = LocalTime.parse(txtHeureDebut.getText());
        boolean is_ajouter = seanceService.Insertion_Seance(idFilm,idSalle,dateseance,heureseance);
         Clear_champ_formulaire();
     }
}
