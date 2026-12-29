package controller.Place;

import java.util.List;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import java.net.URL;


import javafx.stage.Stage;
import model.Seance;
import service.SalleService;
import service.SeanceService;

public class PlaceController implements Initializable {
    @FXML
    Label lblCapacite;
    @FXML
    ComboBox<Seance> ComboxSeance;
    @FXML
    private GridPane gridPlaces;

    private SeanceService serviceSeance = new SeanceService();
    private SalleService serviceSalle = new SalleService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        afficherPlace();
        RemplirComboBoxSeance();
    }

    /* =======================
    Pour afficher les Seance existant dans la table
    ========================   */
    public void RemplirComboBoxSeance(){
        List<Seance> Liste_Seance = serviceSeance.Recuperer_all_seance();
        if(Liste_Seance.isEmpty()){

        } else {
            ComboxSeance.getItems().clear();
            for(Seance a : Liste_Seance){
                ComboxSeance.getItems().add(a);
            }
        }
    }

    /* =======================
    Pour presenter l'affichage pour le choix de tarif
    ========================   */

    public void AfficheSelectionTarif(){
        try {
            FXMLLoader loading = new FXMLLoader(
                    getClass().getResource("/view/tarif/Select_Tarif.fxml")
            );
            Parent root = loading.load();

            Stage stage = new Stage();
            stage.setTitle("Choisir Tarif de la place");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e)
        {

        }
    }

    // A ameliorer structure de code est l'affichage
    public void afficherPlace(){

        int id_salle = ComboxSeance.getValue() != null
                ? ComboxSeance.getValue().getIdSalle()
                : 0;
        int capacite = 0;

        if (id_salle == 0){
            capacite = 0;
        }
        else {
            capacite = serviceSalle.RecupererSallebyId(id_salle).getCapaciteSalle();
        }
        int colonnes = 10;

        lblCapacite.setText(String.valueOf(capacite));

        for (int i = 0; i < capacite; i++) {

            int ligne = i / colonnes;
            int colonne = i % colonnes;

            Button place = new Button("P" + (i + 1));
            place.setPrefSize(60, 50);

            boolean disponible = Math.random() > 0.3;

            if (disponible) {
                place.setStyle("-fx-background-color: blue; -fx-text-fill: white;");

                place.setOnAction(event -> {
                    place.setStyle("-fx-background-color: red; -fx-text-fill: white;");
                    place.setDisable(true);
                    AfficheSelectionTarif();
                });

            } else {
                place.setStyle("-fx-background-color: red; -fx-text-fill: white;");
                place.setDisable(true);
            }

            gridPlaces.add(place, colonne, ligne);
        }
        }
}
