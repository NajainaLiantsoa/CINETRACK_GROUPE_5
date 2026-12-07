package service;

import dao.Avis.AvisDAO;

public class AvisService {

    private final AvisDAO avisDAO;

    public AvisService(AvisDAO avisDAO) {
        this.avisDAO = avisDAO;
    }
}
