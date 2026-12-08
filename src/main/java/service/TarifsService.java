package service;

import dao.Tarifs.TarifsDAO;
import dao.Tarifs.TarifsDAOImpl;
import model.Tarifs;

import java.util.List;

public class TarifsService {
    private TarifsDAO tarifsDAO;
    public TarifsService(){
        this.tarifsDAO = new TarifsDAOImpl();
    }

    public void ajouteTarifs(Tarifs tarifs){
        boolean is_ajout = tarifsDAO.insertTarif(tarifs);
    }

    public List<Tarifs> getAllTarifs(){ return tarifsDAO.getAllTarifs();}

}
