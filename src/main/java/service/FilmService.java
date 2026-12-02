package service;

import java.util.List;

import dao.FilmDAO;
import dao.FilmDAOImpl;
import model.Film;

public class FilmService {

    private FilmDAO filmDAO;

    public FilmService() {
        this.filmDAO = new FilmDAOImpl();
    }

    public void ajouterFilm(Film film) {
        filmDAO.insererFilm(film);
    }

    public List<Film> getAllFilms() {
        return filmDAO.getAllFilms();
    }

    public void supprimerFilm(int idFilm){
        filmDAO.supprimerFilm(idFilm);
    }
}