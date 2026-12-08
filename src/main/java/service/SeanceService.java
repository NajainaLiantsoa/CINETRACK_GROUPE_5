package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import dao.Film.FilmDAO;
import dao.Film.FilmDAOImpl;
import dao.Salle.SalleDAO;
import dao.Salle.SalleDAOImpl;
import dao.seance.SeanceDAO;
import dao.seance.SeanceDAOImpl;
import model.Film;
import model.Salle;
import model.Seance;

public class SeanceService {
    private final SeanceDAO seanceDAO;
    private final SalleDAO salleDAO = new SalleDAOImpl();
    private final FilmDAO filmDAO = new FilmDAOImpl();

    public SeanceService() {
        this.seanceDAO = new SeanceDAOImpl();
    }

    public List<Salle> Salle_disponible() {
        return salleDAO.getAllSalles();
    }

    public List<Film> Film_disponible() {
        return filmDAO.getAllFilms();
    }

    public boolean Insertion_Seance(int idFilm, int idSalle, LocalDate date_sceance, LocalTime heure) {
        LocalDateTime dateheure = LocalDateTime.of(date_sceance, heure);
        Seance seance_Aouter = new Seance(1, idFilm, idSalle, dateheure);
        return seanceDAO.insererSeance(seance_Aouter);
    }

    public List<Seance> Recuperer_all_seance() {
        List<Seance> Les_seances = seanceDAO.getAllSeances();

        for (Seance ligne : Les_seances) {
            String nomSalle = salleDAO.getSalleById(ligne.getIdSalle()).getNomSalle();
            String nomFilm = filmDAO.getFilmById(ligne.getIdFilm()).getTitreFilm();

            ligne.setTitreFilm(nomFilm);
            ligne.setNomSalle(nomSalle);
        }

        return Les_seances;
    }

    public void modifierSeance(Seance seance) {
        if (seance == null) {
            return;
        }

        Salle salle = salleDAO.getSalleById(seance.getIdSalle());
        Film film = filmDAO.getFilmById(seance.getIdFilm());

        if (salle != null) {
            seance.setNomSalle(salle.getNomSalle());
        }
        if (film != null) {
            seance.setTitreFilm(film.getTitreFilm());
        }

        seanceDAO.modifierSeance(seance);
    }

    public void modifierSeance(int idSeance, int idFilm, int idSalle, LocalDate dateSeance, LocalTime heure) {
        LocalDateTime dateHeure = LocalDateTime.of(dateSeance, heure);
        Seance seanceModifiee = new Seance(idSeance, idFilm, idSalle, dateHeure);
        modifierSeance(seanceModifiee);
    }
}