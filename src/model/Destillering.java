package model;

import org.jetbrains.annotations.Nullable;

import java.io.Serializable;
import java.time.LocalDate;

public class Destillering implements Serializable {
    private final int newMakeNr;
    private final LocalDate startDato;
    private final LocalDate slutDato;
    private double mængdeLiter;
    private double alkoholprocent;
    @Nullable
    private final String rygemateriale; //null, hvis intet er røget
    @Nullable
    private String kommentar; //valgfri

    private final MaltBatch maltBatch;
    private final Medarbejder medarbejder;

    public Destillering(int newMakeNr, LocalDate startDato, LocalDate slutDato,
                        double mængdeLiter, double alkoholprocent, @Nullable String rygemateriale,
                        @Nullable String kommentar, MaltBatch maltBatch, Medarbejder medarbejder) {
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

    @Nullable
    public String getRygemateriale() {
        return rygemateriale;
    }

    @Nullable
    public String getKommentar() {
        return kommentar;
    }

    public MaltBatch getMaltBatch() {
        return maltBatch;
    }

    public Medarbejder getMedarbejder() {
        return medarbejder;
    }

    @Override
    public String toString() {
        return "NM " + newMakeNr + " (" + startDato + " - " + slutDato + ")";
    }
}