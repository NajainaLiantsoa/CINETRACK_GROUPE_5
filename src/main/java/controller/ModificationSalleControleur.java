package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import model.Salle;
import service.SalleService;

import java.awt.*;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ModificationSalleControleur {

    @FXML
    private TextField nomSalle;
    @FXML
    private TextField capaciteSalle;
    @FXML
    private Label lblIdSalle;

    private Salle salle;
    private final SalleService salleService = new SalleService();

    public void initialize(){

    }

    private void afficherMessage(Alert.AlertType type, String titre, String message) {

        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public void get_salle_table(Salle salleTable){
        this.salle = salleTable;
        lblIdSalle.setText("Modifier la salle N° " + salle.getIdSalle());
    }

    public void modifierSalle(){
        String nom_new = nomSalle.getText();
        String capacite_new = capaciteSalle.getText();

        int capacite_new_int;

        if (nom_new.isEmpty() && capacite_new.isEmpty()){
            afficherMessage(Alert.AlertType.ERROR,"Manque d'information","vous n'avez rien rempli");
        }
        else {
            try{
                capacite_new_int = Integer.parseInt(capacite_new);
                this.salle.setNomSalle(nom_new);
                this.salle.setCapaciteSalle(capacite_new_int);

                salleService.UpdateSalle(this.salle);

                Stage stage = (Stage) nomSalle.getScene().getWindow();
                stage.close();

            }catch(NumberFormatException e){

            }
        }
    }
}
