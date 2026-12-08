package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class Lager implements Serializable {
    private final int lagerId;
    private final String adresse;

    // reolnummer -> (hyldenummer -> (pladsnummer -> lagerplacering))
    private final Map<Integer, Map<Integer, Map<Integer, Lagerplacering>>> reoler;

    public Lager(int lagerId, String adresse) {
        this.lagerId = lagerId;
        this.adresse = adresse;
        this.reoler = new TreeMap<>();
    }

    public int getLagerId() {
        return lagerId;
    }

    public String getAdresse() {
        return adresse;
    }

    // K16: Opret en reol med et antal hylder, hvor hver hylde har et antal pladser.
    // Alle pladser oprettes som ledige.
    public void opretReol(int reol, int antalHylder, int pladserPrHylde) {
        if (reoler.containsKey(reol)) {
            throw new IllegalArgumentException("Reol " + reol + " findes allerede");
        }
        if (reol <= 0 || antalHylder <= 0 || pladserPrHylde <= 0 ) {
            throw new IllegalArgumentException("Antal reoler, hylder og pladser skal være større end 0");
        }


        Map<Integer, Map<Integer, Lagerplacering>> hylder = new TreeMap<>();
        for (int hylde = 1; hylde <= antalHylder; hylde++) {
            Map<Integer, Lagerplacering> pladser = new TreeMap<>();
            for (int plads = 1; plads <= pladserPrHylde; plads++) {
                pladser.put(plads, new Lagerplacering(reol, hylde, plads, this));
            }
            hylder.put(hylde, pladser);
        }
        reoler.put(reol, hylder);
    }

    public Lagerplacering findLagerplacering(int reol, int hylde, int plads) {
        Map<Integer, Map<Integer, Lagerplacering>> hylder = reoler.get(reol);
        if (hylder == null) {
            return null;
        }
        Map<Integer, Lagerplacering> pladser = hylder.get(hylde);
        if (pladser == null) {
            return null;
        }
        return pladser.get(plads);
    }

    // Lagerets kapacitet: summen af pladserne på alle oprettede reoler
    public int getAntalPladser() {
        int antal = 0;
        for (Map<Integer, Map<Integer, Lagerplacering>> hylder : reoler.values()) {
            for (Map<Integer, Lagerplacering> pladser : hylder.values()) {
                antal += pladser.size();
            }
        }
        return antal;
    }

    public ArrayList<Lagerplacering> getLedigePladser() {
        ArrayList<Lagerplacering> ledige = new ArrayList<>();
        for (Map<Integer, Map<Integer, Lagerplacering>> hylder : reoler.values()) {
            for (Map<Integer, Lagerplacering> pladser : hylder.values()) {
                for (Lagerplacering placering : pladser.values()) {
                    if (placering.erLedig()) {
                        ledige.add(placering);
                    }
                }
            }
        }
        return ledige;
    }
    public int getHøjesteReolNr() {
        int højeste = 0;

        for (int reolNr : reoler.keySet()) {
            if (reolNr > højeste) {
                højeste = reolNr;
            }
        }

        return højeste;
    }

    @Override
    public String toString() {
        return "Lager " + lagerId + " (" + adresse + ", " + getAntalPladser() + " pladser), " + getLedigePladser() + " ledige pladser";
    }
}