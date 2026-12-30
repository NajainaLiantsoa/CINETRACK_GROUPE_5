package controller.Place;

import java.util.List;
import java.util.ResourceBundle;

import controller.Tarifs.SelectionTarifControleur;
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

    private int Id_Client;
    private int Id_Seance;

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
        RemplirComboBoxSeance();
    }

    /* ===========================
        Recevoir l'ID du client
     ============================*/
    public void getIdClient(int idClient) {

        this.Id_Client = idClient;
        afficherPlace();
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

    public void AfficheSelectionTarif(String NomDuPlace){
        try {
            FXMLLoader loading = new FXMLLoader(
                    getClass().getResource("/view/tarif/Select_Tarif.fxml")
            );
            Parent root = loading.load();

            SelectionTarifControleur ControllerSelection = loading.getController();

            ControllerSelection.getIdClient_IdSeance_NomPlace(this.Id_Client,this.Id_Seance,NomDuPlace);

            Stage stage = new Stage();
            stage.setTitle("Choisir Tarif de la place");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    // A ameliorer structure de code est l'affichage
    public void afficherPlace(){
        this.Id_Seance = ComboxSeance.getValue() != null
                ? ComboxSeance.getValue().getIdSeance() : 0;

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
                    String placeChoisi = place.getText();
                    AfficheSelectionTarif(placeChoisi);
                });

            } else {
                place.setStyle("-fx-background-color: red; -fx-text-fill: white;");
                place.setDisable(true);
            }

            gridPlaces.add(place, colonne, ligne);
        }
        }
}
