package controller.Avis;

import service.AvisService;

public class AvisController {

    private final AvisService avisService;

    public AvisController(AvisService avisService) {
        this.avisService = avisService;
    }
}
