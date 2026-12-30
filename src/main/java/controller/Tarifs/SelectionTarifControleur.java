package controller.Tarifs;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.stage.Stage;
import model.Reservation;
import model.Tarifs;
import service.TarifsService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SelectionTarifControleur {

    private int IdClient;
    private int IdSeance;
    private int IdTarif;
    private String NomPlace;
    static List<Reservation> ListeReservation = new ArrayList<>();

    @FXML
    ComboBox<Tarifs> cbTarif;

    TarifsService ServiceTarif = new TarifsService();

    @FXML
    public void initialize(){
        RemplirListeComboBox();
    }

    public void getIdClient_IdSeance_NomPlace(int idClient, int idSeance,String Place){
        this.IdClient = idClient;
        this.IdSeance = idSeance;
        this.NomPlace = Place;

        System.out.println(this.IdClient);
        System.out.println(this.IdSeance);
        System.out.println(NomPlace);

    }

    public void RemplirListeComboBox(){
        List<Tarifs> All_Tarifs = ServiceTarif.getAllTarifs();

        cbTarif.getItems().clear();

        for (Tarifs tarifs : All_Tarifs){
            cbTarif.getItems().add(tarifs);
        }
    }

    public void Choisirtarif(){
        this.IdTarif = cbTarif.getValue() != null
                ? cbTarif.getValue().getIdTarif() : 0;

        LocalDate date = LocalDate.of(2026, 12, 30);

        Reservation a_Ajouter = new Reservation(1,this.NomPlace,this.IdClient,this.IdSeance,1,this.IdTarif,date,"Annuler");
        ListeReservation.add(a_Ajouter);

        Stage stage = (Stage) cbTarif.getScene().getWindow();
        stage.close();

    }

    public void terminerChoix() {
        this.IdTarif = cbTarif.getValue() != null
                ? cbTarif.getValue().getIdTarif() : 0;
        LocalDate date = LocalDate.of(2026, 12, 30);
        Reservation a_Ajouter = new Reservation(1,this.NomPlace,this.IdClient,this.IdSeance,1,this.IdTarif,date,"Annuler");
        ListeReservation.add(a_Ajouter);

        for (Reservation reservation : ListeReservation) {

            System.out.println("ID Réservation : " + reservation.getIdReservation());
            System.out.println("Nom de la place : " + reservation.getNumeroBillet());
            System.out.println("ID Client : " + reservation.getIdClient());
            System.out.println("ID Séance : " + reservation.getIdSeance());
            System.out.println("ID Tarif : " + reservation.getIdTarif());
            System.out.println("Date : " + reservation.getDateReservation());

            System.out.println("------------------------------");
        }

        System.out.println("Nombre total de réservations : " + ListeReservation.size());
    }
}
