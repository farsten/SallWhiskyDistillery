package model;

import java.time.LocalDate;

/**
 * Én flaske whisky, tappet fra en blanding.
 * Navn, alkoholprocent og beskrivelse er fælles for alle flasker og ligger derfor på Blanding.
 */
public class Whisky {
    private final int whiskyId;        // unikt i hele systemet, fx til QR-kode
    private final int flaskeNr;        // nummer inden for blandingen, fx 249
    private final LocalDate tappeDato;
    private final double liter;        // flaskens indhold, fx 0.7
    private final Blanding blanding;

    // kun Blanding må oprette whisky (komposition)
    Whisky(int whiskyId, int flaskeNr, LocalDate tappeDato, double liter, Blanding blanding) {
        this.whiskyId = whiskyId;
        this.flaskeNr = flaskeNr;
        this.tappeDato = tappeDato;
        this.liter = liter;
        this.blanding = blanding;
    }

    public int getWhiskyId() {
        return whiskyId;
    }

    public int getFlaskeNr() {
        return flaskeNr;
    }

    public LocalDate getTappeDato() {
        return tappeDato;
    }

    public double getLiter() {
        return liter;
    }

    public Blanding getBlanding() {
        return blanding;
    }

    @Override
    public String toString() {
        return blanding.getNavn() + ", flaske " + flaskeNr + " (whisky nr. " + whiskyId + ")";
    }
}