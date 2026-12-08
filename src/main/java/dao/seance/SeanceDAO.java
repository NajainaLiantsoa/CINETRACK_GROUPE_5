package dao.seance;

import java.util.List;

import model.Seance;

public interface SeanceDAO {

    boolean insererSeance(Seance seance);

    void modifierSeance(Seance seance);

    void supprimerSeance(int idSeance);

    Seance rechercherSeance(int idSeance);

    List<Seance> getAllSeances();
}
