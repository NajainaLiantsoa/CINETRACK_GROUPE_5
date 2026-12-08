package dao.Tarifs;

import java.util.List;

import model.Tarifs;

public interface TarifsDAO {

    boolean insertTarif(Tarifs tarifs);

    void modifierTarif(Tarifs tarif);

    void supprimerTarif(int idTarif);

    Tarifs rechercherTarif(int idTarif);

    List<Tarifs> getAllTarifs();
}
