package controller.Reservation;

import controller.Place.PlaceController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Client;
import service.ClientService;

import java.util.List;

public class ReservationControleur {

    @FXML
    private TableView<Client> dataTable;
    @FXML
    TableColumn<Client, Integer> colId;
    @FXML
    TableColumn<Client, String> colNom;
    @FXML
    TableColumn<Client, String> colPrenom;
    @FXML
    TableColumn<Client, String> colStatut;
    @FXML
    TableColumn<Client, Void> ColAction;


    ClientService ServiceClient = new ClientService();

    @FXML
    public void initialize() {
        RemplirTableau();
    }

    public void AfficherChoixPlace(int idClient) {
        try {
            FXMLLoader loading = new FXMLLoader(getClass().getResource("/view/place/gestion_places.fxml"));

            Parent contenaire = loading.load();

            PlaceController ControlleurPlace = loading.getController();

            ControlleurPlace.getIdClient(idClient);

            Dialog<ButtonType> dialog = new Dialog<>();

            dialog.getDialogPane().setContent(contenaire);
            dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

            // Afficher et attendre la fermeture
            dialog.showAndWait();
        } catch(Exception e){

        }
    }

    public void RemplirTableau() {
        List<Client> Liste_Client = ServiceClient.Lister_Client();
        ObservableList<Client> observableListFilm = FXCollections.observableArrayList(Liste_Client);

        colId.setCellValueFactory(new PropertyValueFactory<>("idClient"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("NomClient"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("EmailClient"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("telephoneClient"));
        ColAction.setCellFactory(param -> new TableCell<Client, Void>() {
            private final Button boutton_reservation = new Button("Reserver");

            {
                boutton_reservation.setOnAction(event -> {
                    Client C = getTableView().getItems().get(getIndex());
                    int idClient = C.getIdClient();
                    AfficherChoixPlace(idClient);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : boutton_reservation);
            }
        });

        dataTable.setItems(observableListFilm);

    }
}
