package service;

import dao.Salle.SalleDAO;
import dao.Salle.SalleDAOImpl;
import model.Salle;

import java.util.List;

public class SalleService {
    private final SalleDAO salleDAO;
    

    public SalleService() {
        this.salleDAO = new SalleDAOImpl();
    }

    public SalleResultat InsertionSalle(Salle salle_ajouter){

        // Vérification avant DAO
        if (salle_ajouter == null) {
            return SalleResultat.SALLE_NULL;
        }
        else if (salle_ajouter.getNomSalle() == null) {
            return SalleResultat.NOM_VIDE;
        }
        else if (salle_ajouter.getCapaciteSalle() <= 0){
            return SalleResultat.CAPACITE_INVALIDE;
        } else {
            boolean resultat = salleDAO.ajouterSalle(salle_ajouter);

            return resultat
                    ? SalleResultat.INSERTION_REUSSIE
                    : SalleResultat.ERREUR_INSERTION;
        }
    }

    public List<Salle> listerTouteSalle(){
        return salleDAO.getAllSalles();
    }

    public SalleResultat UpdateSalle(Salle salle_update) {

        if (salle_update == null) {
            return SalleResultat.SALLE_NULL;
        }
        else if (salle_update.getNomSalle() == null) {
            return SalleResultat.NOM_VIDE;
        }
        else if (salle_update.getCapaciteSalle() <= 0){
            return SalleResultat.CAPACITE_INVALIDE;
        } else {
            boolean resultat = salleDAO.updateSalle(salle_update);

            return resultat
                    ? SalleResultat.INSERTION_REUSSIE
                    : SalleResultat.ERREUR_INSERTION;
        }

    }

    public SalleResultat update_disponibilite(Salle salle_changer_status){

        if(salle_changer_status.getStatutSalle() == true){
            salle_changer_status.setStatutSalle(false);
        } else {
            salle_changer_status.setStatutSalle(true);
        }

        boolean resultat = salleDAO.updateStatusSalle(salle_changer_status);
        return resultat ? SalleResultat.INSERTION_REUSSIE : SalleResultat.ERREUR_INSERTION;
    }

}

    
