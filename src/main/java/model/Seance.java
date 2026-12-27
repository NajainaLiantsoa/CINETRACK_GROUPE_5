package model;

import java.time.LocalDateTime;

public class Seance {
    private int idSeance;
    private int idFilm;
    private String titreFilm;
    private int idSalle;
    private String nomSalle;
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

    public String getTitreFilm(){return this.titreFilm; }

    public void setTitreFilm(String titre){ this.titreFilm = titre;}

    public int getIdSalle() {
        return this.idSalle;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
    }

    public String getNomSalle() {return this.nomSalle; }

    public void setNomSalle(String nom) { this.nomSalle = nom; }

    public LocalDateTime getDateSeance() {
        return this.datTimeSeance;
    }

    public void setDateSeance(LocalDateTime dateSeance) { this.datTimeSeance = dateSeance;}

    @Override
    public String toString(){
        return (this.titreFilm+" "+this.datTimeSeance);
    }
}
