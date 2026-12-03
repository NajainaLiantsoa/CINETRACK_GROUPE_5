package dao.Salle;

import java.util.List;

import model.Salle;

public interface SalleDAO {

    boolean ajouterSalle(Salle salle);

    boolean updateSalle(Salle salle);

    boolean updateStatusSalle(Salle salle);

    void supprimerSalle(int idSalle);

    Salle rechercherSalle(int idSalle);

    List<Salle> getAllSalles();
}
