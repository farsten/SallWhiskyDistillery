package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Påfyldning implements Serializable {
    private int påfyldningId;
    private LocalDate dato;
    private double liter;
    private double alkoholprocent;
    private Fad fad;
    private Destillering destillering;

    public Påfyldning(int påfyldningId, LocalDate dato, Fad fad, double liter,
                      double alkoholprocent, Destillering destillering) {
        this.påfyldningId = påfyldningId;
        this.dato = dato;
        this.fad = fad;
        this.liter = liter;
        this.alkoholprocent = alkoholprocent;
        this.destillering = destillering;
    }

    public int getPåfyldningId() {
        return påfyldningId;
    }

    public LocalDate getDato() {
        return dato;
    }

    public double getLiter() {
        return liter;
    }

    public double getAlkoholprocent() {
        return alkoholprocent;
    }

    public Destillering getDestillering() {
        return destillering;
    }

    @Override
    public String toString() {
        return "PåfyldningsId: " + påfyldningId +
                ", dato: " + dato +
                ", liter: " + liter +
                ", alkoholprocent: " + alkoholprocent +
                ", destillering: " + destillering;
    }
}
