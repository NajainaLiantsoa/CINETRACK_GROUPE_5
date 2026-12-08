package service;

import dao.Tarifs.TarifsDAO;

public class TarifService {

    private final TarifsDAO tarifsDAO;

    public TarifService(TarifsDAO tarifsDAO) {
        this.tarifsDAO = tarifsDAO;
    }
}
