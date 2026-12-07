package FilmTest;

import dao.Film.FilmDAO;
import dao.Film.FilmDAOImpl;
import model.Film;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeneralTestFilm {

    private final FilmDAO repository = new FilmDAOImpl();

    @Test
    public void testGetAllSeances() {

        int film = repository.getFilmById(4).getDureeFilm();

        assertEquals(106, film);
    }

}
