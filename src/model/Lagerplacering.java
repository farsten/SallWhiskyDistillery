package model;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;

//En plads er det mindste niveau og har ingen componenter
public class Lagerplacering implements LagerComponent {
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

    public int getPlads() {
        return plads;
    }

    public Lager getLager() {
        return lager;
    }

    public boolean erLedig() {
        return fad == null;
    }

    public void setFad(@Nullable Fad fad) {
        this.fad = fad;
    }

    @Override
    public int getAntalPladser() {
        return 1;
    }

    //sig selv, hvis den er ledig
    @Override
    public ArrayList<Lagerplacering> getLedigePladser() {
        ArrayList<Lagerplacering> ledige = new ArrayList<>();
        if (erLedig()) {
            ledige.add(this);
        }
        return ledige;
    }

    @Override
    public String toString() {
        return "Lager " + lager.getLagerId() + " (" + lager.getAdresse() + "), reol " + reol
                + ", hylde " + hylde + ", plads " + plads;
    }
}