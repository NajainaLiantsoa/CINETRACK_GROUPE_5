package controller.Tarifs;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import model.Tarifs;
import service.TarifsService;

import java.util.List;

public class SelectionTarifControleur {

    @FXML
    ComboBox<Tarifs> cbTarif;

    TarifsService ServiceTarif = new TarifsService();
    @FXML
    public void initialize(){
        RemplirListeComboBox();
    }

    public void RemplirListeComboBox(){
        List<Tarifs> All_Tarifs = ServiceTarif.getAllTarifs();

        cbTarif.getItems().clear();

        for (Tarifs tarifs : All_Tarifs){
            cbTarif.getItems().add(tarifs);
        }
    }
}
