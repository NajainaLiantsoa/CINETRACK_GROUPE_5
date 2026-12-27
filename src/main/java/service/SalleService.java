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

        boolean isExist = Verify_salle_existant(salle_ajouter);

        // Vérification avant DAO
        if (salle_ajouter == null) {
            return SalleResultat.SALLE_NULL;
        }
        else if (isExist) {
            return SalleResultat.NOM_EXISTANT;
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

    public Salle RecupererSallebyId(int idSalle){return salleDAO.getSalleById(idSalle); }

    public SalleResultat UpdateSalle(Salle salle_update) {

        SalleResultat Resultat_action = SalleResultat.INSERTION_REUSSIE;

        boolean isExist = Verify_salle_existant(salle_update);
        boolean isEgale = Verify_salle_capacite(salle_update);
        if (salle_update == null) {
            Resultat_action = SalleResultat.SALLE_NULL;
        }
        else if(isExist){
            if(isEgale){
                Resultat_action = SalleResultat.NOM_EXISTANT;
            }
        }
        else if (salle_update.getCapaciteSalle() <= 0){
            Resultat_action = SalleResultat.CAPACITE_INVALIDE;
        } else {
            boolean resultat = salleDAO.updateSalle(salle_update);

            Resultat_action = resultat
                    ? SalleResultat.INSERTION_REUSSIE
                    : SalleResultat.ERREUR_INSERTION;
        }
        return Resultat_action;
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

    public boolean Verify_salle_existant(Salle salle_a_verifie){

        List<Salle> liste_salle_existant = listerTouteSalle();
        boolean isExist = false;
        for (Salle salle_existant : liste_salle_existant){
            if (salle_existant.getNomSalle().equals(salle_a_verifie.getNomSalle())){
                isExist = true;
                break;
            }
        }
        return isExist;
    }

    public boolean Verify_salle_capacite(Salle salle_verifier_capacite){
        boolean isEgale = false;
        List<Salle> liste_salle_avec_capacite = listerTouteSalle();
        for (Salle salle_existant : liste_salle_avec_capacite){
            if (salle_existant.getCapaciteSalle() == salle_verifier_capacite.getCapaciteSalle()){
                isEgale = true;
                break;
            }
        }
        return isEgale;
    }
}

    
