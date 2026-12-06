package controller.Salle;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import model.Salle;
import service.SalleResultat;
import service.SalleService;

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
            if(capacite_new.isEmpty()){
                this.salle.setNomSalle(nom_new);
            }
            else if(nom_new.isEmpty()) {

                try{
                    capacite_new_int = Integer.parseInt(capacite_new);
                    this.salle.setCapaciteSalle(capacite_new_int);

                }catch(NumberFormatException e){

                }

            } else {

                try{
                capacite_new_int = Integer.parseInt(capacite_new);
                this.salle.setNomSalle(nom_new);
                this.salle.setCapaciteSalle(capacite_new_int);

                }catch(NumberFormatException e){

                }
            }
            SalleResultat resultat_update = salleService.UpdateSalle(this.salle);

            switch (resultat_update) {

                case INSERTION_REUSSIE:
                    afficherMessage(
                            Alert.AlertType.INFORMATION,
                            "Modification réussie",
                            "Les informations de la salle ont été modifiées avec succès."
                    );
                    break;

                case SALLE_NULL:
                    afficherMessage(
                            Alert.AlertType.ERROR,
                            "Salle introuvable",
                            "Aucune salle valide n'a été sélectionnée pour la modification."
                    );
                    break;

                case NOM_EXISTANT:
                    afficherMessage(
                            Alert.AlertType.WARNING,
                            "Nom déjà utilisé",
                            "Une autre salle possède déjà ce nom. Veuillez choisir un nom différent."
                    );
                    break;

                case CAPACITE_INVALIDE:
                    afficherMessage(
                            Alert.AlertType.WARNING,
                            "Capacité invalide",
                            "La capacité de la salle doit être supérieure ou égale à 1."
                    );
                    break;

                case ERREUR_INSERTION:
                    afficherMessage(
                            Alert.AlertType.ERROR,
                            "Échec de la modification",
                            "Une erreur est survenue lors de la modification. Veuillez réessayer."
                    );
                    break;
            }

            Stage stage = (Stage) nomSalle.getScene().getWindow();
            stage.close();
        }
    }
}
