package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Destillering implements Serializable {
    private final int newMakeNr;
    private final LocalDate startDato;
    private final LocalDate slutDato;
    private double mængdeLiter;
    private double alkoholprocent;
    private final String rygemateriale; //kan være null, hvis intet er røget
    private String kommentar;

    private final MaltBatch maltBatch;
    private final Medarbejder medarbejder;

    public Destillering(int newMakeNr, LocalDate startDato, LocalDate slutDato,
                        double mængdeLiter, double alkoholprocent, String rygemateriale,
                        String kommentar, MaltBatch maltBatch, Medarbejder medarbejder) {
        this.newMakeNr = newMakeNr;
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.mængdeLiter = mængdeLiter;
        this.alkoholprocent = alkoholprocent;
        this.rygemateriale = rygemateriale;
        this.kommentar = kommentar;
        this.maltBatch = maltBatch;
        this.medarbejder = medarbejder;
    }

    public int getNewMakeNr() {
        return newMakeNr;
    }

    public LocalDate getStartDato() {
        return startDato;
    }

    public LocalDate getSlutDato() {
        return slutDato;
    }

    public double getMængdeLiter() {
        return mængdeLiter;
    }

    public double getAlkoholprocent() {
        return alkoholprocent;
    }

    public String getRygemateriale() {
        return rygemateriale;
    }

    public String getKommentar() {
        return kommentar;
    }

    public MaltBatch getMaltBatch() {
        return maltBatch;
    }

    public Medarbejder getMedarbejder() {
        return medarbejder;
    }

    public void setAlkoholProcent(double alkoholProcent) {
        this.alkoholprocent = alkoholProcent;
    }

    public void setKommentar(String kommentar) {
        this.kommentar = kommentar;
    }

    @Override
    public String toString() {
        return "NM " + newMakeNr + " (" + startDato + " - " + slutDato + ")";
    }



}