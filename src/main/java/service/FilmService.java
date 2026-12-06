package service;

import java.util.List;

import dao.Film.FilmDAO;
import dao.Film.FilmDAOImpl;
import model.Film;

public class FilmService {

    private FilmDAO filmDAO;

    public FilmService() {
        this.filmDAO = new FilmDAOImpl();
    }

    public void ajouterFilm(Film film) {
        boolean is_ajout = filmDAO.insererFilm(film);
    }

    public List<Film> getAllFilms() {
        return filmDAO.getAllFilms();
    }

    public void modifierFilm(Film film){ filmDAO.modifierFilm(film);}

    public void supprimerFilm(int idFilm){
        filmDAO.supprimerFilm(idFilm);
    }
}