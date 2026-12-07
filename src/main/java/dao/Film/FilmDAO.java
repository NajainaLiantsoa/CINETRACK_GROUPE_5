package dao.Film;

import java.util.List;

import model.Film;

public interface FilmDAO {

    boolean insererFilm(Film film);

    void modifierFilm(Film film);

    void supprimerFilm(int idFilm);

    Film getFilmById(int idFilm);

    List<Film> getAllFilms();
}
