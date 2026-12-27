package dao.Film;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

import database.DatabaseConnection;
import model.Film;

public class FilmDAOImpl implements FilmDAO {

    @Override
    public boolean insererFilm(Film film) {
        boolean is_insert = false;
        String requete_insert_Film = "INSERT INTO film (titre_film,genre_film,duree_film,synopsis_film,date_sortie,age_minimum,langue) VALUES" +
                "(?,?,?,?,?,?,?) ";

        try(Connection connexion = DatabaseConnection.getConnection();
        PreparedStatement statement = connexion.prepareStatement(requete_insert_Film)) {

            statement.setString(1,film.getTitreFilm());
            statement.setString(2,film.getGenreFilm());
            statement.setInt(3,film.getDureeFilm());
            statement.setString(4,film.getSynopsisFilm());
            statement.setDate(5,film.getDateSortie());
            statement.setInt(6,film.getAgeMinimum());
            statement.setString(7,film.getLangue());

            statement.executeUpdate();
            is_insert = true;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return is_insert;
    }

    @Override
    public void modifierFilm(Film film) {
        String requete_update = "UPDATE film SET titre_film = ?, genre_film = ?, duree_film = ?, synopsis_film = ?, date_sortie = ?, age_minimum = ?, langue = ?, etat = ? WHERE id_film = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(requete_update)) {

            statement.setString(1, film.getTitreFilm());
            statement.setString(2, film.getGenreFilm());
            statement.setInt(3, film.getDureeFilm());
            statement.setString(4, film.getSynopsisFilm());
            statement.setDate(5, film.getDateSortie());
            statement.setInt(6, film.getAgeMinimum());
            statement.setString(7, film.getLangue());
            statement.setBoolean(8, film.getEtat());
            statement.setInt(9, film.getIdFilm());

            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimerFilm(int idFilm) {
        // Code SQL DELETE
    }

    @Override
    public Film getFilmById(int idFilm) {
        Film filmRecupId = null;
        String requete_select_All = "SELECT * FROM film WHERE id_film = ?";

        try(Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement statement = connexion.prepareStatement(requete_select_All)){

            statement.setInt(1,idFilm);
            ResultSet film_base = statement.executeQuery();

            if(film_base.next()){
                String titre = film_base.getString("titre_film");
                String genre = film_base.getString("genre_film");
                int duree = film_base.getInt("duree_film");
                String synopsis = film_base.getString("synopsis_film");
                Date date_sortie = film_base.getDate("date_sortie");
                int age_min = film_base.getInt("age_minimum");
                String langue = film_base.getString("langue");
                Boolean etat = film_base.getBoolean("is_delete");

                filmRecupId = new Film(idFilm,titre,genre,duree,synopsis,date_sortie,age_min,langue,etat);
            }

        }catch (SQLException e){}
        // Code SQL SELECT
        
        return filmRecupId;
    }

    @Override
    public List<Film> getAllFilms() {

        List<Film> list_film = new ArrayList<>();
        String requete_select_All = "SELECT * FROM film";

        try(Connection connexion = DatabaseConnection.getConnection();
        PreparedStatement statement = connexion.prepareStatement(requete_select_All);
        ResultSet film_base = statement.executeQuery()){

            while (film_base.next()){
                //  |  |  |  ||  |  | langu
                int id = film_base.getInt("id_film");
                String titre = film_base.getString("titre_film");
                String genre = film_base.getString("genre_film");
                int duree = film_base.getInt("duree_film");
                String synopsis = film_base.getString("synopsis_film");
                Date date_sortie = film_base.getDate("date_sortie");
                int age_min = film_base.getInt("age_minimum");
                String langue = film_base.getString("langue");
                Boolean etat = film_base.getBoolean("is_delete");

                Film a_recuperer = new Film(id,titre,genre,duree,synopsis,date_sortie,age_min,langue,etat);
                list_film.add(a_recuperer);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        // Code SQL SELECT
        return list_film;
    }
}