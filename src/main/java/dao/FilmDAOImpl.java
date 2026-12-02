package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

import database.DatabaseConnection;
import model.Film;

public class FilmDAOImpl implements FilmDAO {

    @Override
    public void insererFilm(Film film) {
        String sql = "INSERT INTO film (titre_film, genre_film, duree_film, synopsis_film, date_sortie, age_minimum, langue) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
        try( Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){

                pstmt.setString(1, film.getTitreFilm());
                pstmt.setString(2, film.getGenreFilm());
                pstmt.setInt(3, film.getDureeFilm());
                pstmt.setString(4, film.getSynopsisFilm());
            if (film.getDateSortie() != null) {
                pstmt.setDate(5, Date.valueOf(film.getDateSortie()));
            } else {
                pstmt.setNull(5, java.sql.Types.DATE);
            }
                pstmt.setInt(6, film.getAgeMinimum());
                pstmt.setString(7, film.getLangue());


            pstmt.executeUpdate();


        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion du film : " + e.getMessage());
        }
    }

    @Override
    public void modifierFilm(Film film) {
        // Code SQL UPDATE
    }

    @Override
    public void supprimerFilm(int idFilm) {
        // Code SQL DELETE
    }

    @Override
    public Film rechercherFilm(int idFilm) {
        // Code SQL SELECT WHERE
        return null;
    }

    @Override
    public List<Film> getAllFilms() {

    List<Film> films = new ArrayList<>();
    String sql = "SELECT id_film,titre_film,genre_film,duree_film,synopsis_film,date_sortie,age_minimum,langue FROM film ORDER BY id_film ASC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            int idFilm = rs.getInt("id_film");
            String titrefilm = rs.getString("titre_film");
            String genrefilm = rs.getString("genre_film");
            int duree = rs.getInt("duree_film");
            String synopsis = rs.getString("synopsis_film");

            LocalDate dateSortie = null;
            if (rs.getDate("date_sortie") != null) {
                dateSortie = rs.getDate("date_sortie").toLocalDate();
            }

            int ageMinimum = rs.getInt("age_minimum");
            String langue = rs.getString("langue");

            Film film = new Film(
                idFilm,
                titrefilm,
                genrefilm,
                duree,
                synopsis,
                dateSortie,
                ageMinimum,
                langue
            );

            films.add(film);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return films;
}

}