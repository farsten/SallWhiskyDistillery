package model;

import org.jetbrains.annotations.Nullable;

import java.io.Serializable;

public class Lagerplacering implements Serializable {
    private final int reol;
    private final int hylde;
    private final int plads;
    private final Lager lager;
    private @Nullable Fad fad; // null hvis pladsen er ledig

    public Lagerplacering(int reol, int hylde, int plads, Lager lager) {
        this.reol = reol;
        this.hylde = hylde;
        this.plads = plads;
        this.lager = lager;
    }

    public int getReol() {
        return reol;
    }

    public int getHylde() {
        return hylde;
    }

    public int getPlads() {
        return plads;
    }

    public Lager getLager() {
        return lager;
    }

    public @Nullable Fad getFad() {
        return fad;
    }

    public boolean erLedig() {
        return fad == null;
    }

    public void setFad(@Nullable Fad fad) {
        this.fad = fad;
    }

    @Override
    public String toString() {
        return "Lager " + lager.getLagerId() + " (" + lager.getAdresse() + "), reol " + reol
                + ", hylde " + hylde + ", plads " + plads;
    }
}