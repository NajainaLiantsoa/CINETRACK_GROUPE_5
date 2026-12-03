package model;

import java.time.LocalDateTime;

public class Seance {
      private int idSeance;
    private int idFilm;
    private int idSalle;
    private LocalDateTime datTimeSeance;


    public Seance(int idSeance, int idFilm, int idSalle, LocalDateTime dateSeance) {
        this.idSeance = idSeance;
        this.idFilm = idFilm;
        this.idSalle = idSalle;
        this.datTimeSeance = dateSeance;
    }


    public int getIdSeance() {
        return this.idSeance;
    }

    public void setIdSeance(int idSeance) {
        this.idSeance = idSeance;
    }

    public int getIdFilm() {
        return this.idFilm;
    }

    public void setIdFilm(int idFilm) {
        this.idFilm = idFilm;
    }

    public int getIdSalle() {
        return this.idSalle;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
    }

    public LocalDateTime getDateSeance() {
        return this.datTimeSeance;
    }

    public void setDateSeance(LocalDateTime dateSeance) { this.datTimeSeance = dateSeance;}


}
