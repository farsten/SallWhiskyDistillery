package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * En sammenhældning af indhold fra ét eller flere fade, evt. fortyndet med vand.
 * Indeholder alt, der er fælles for de flasker (whisky), der tappes fra den.
 */
public class Blanding {
    private final int blandingId;
    private final LocalDate dato;
    private final String navn;
    private final double alkoholprocent; // færdig styrke efter evt. vand
    private final double vandLiter;      // 0 hvis cask strength
    private final String vandKilde;      // null hvis der ikke er tilsat vand
    private final String beskrivelse;

    // fad -> antal liter taget fra fadet
    private final Map<Fad, Double> fade = new LinkedHashMap<>();

    // de flasker, der er tappet fra blandingen (komposition)
    private final ArrayList<Whisky> whiskyer = new ArrayList<>();

    public Blanding(int blandingId, LocalDate dato, String navn, double alkoholprocent,
                    double vandLiter, String vandKilde, String beskrivelse) {
        this.blandingId = blandingId;
        this.dato = dato;
        this.navn = navn;
        this.alkoholprocent = alkoholprocent;
        this.vandLiter = vandLiter;
        this.vandKilde = vandKilde;
        this.beskrivelse = beskrivelse;
    }

    public int getBlandingId() {
        return blandingId;
    }

    public LocalDate getDato() {
        return dato;
    }

    public String getNavn() {
        return navn;
    }

    public double getAlkoholprocent() {
        return alkoholprocent;
    }

    public double getVandLiter() {
        return vandLiter;
    }

    public String getVandKilde() {
        return vandKilde;
    }

    public String getBeskrivelse() {
        return beskrivelse;
    }

    //Fade

    // Controlleren tjekker, at fadet ikke allerede er med, før denne kaldes
    public void addFad(Fad fad, double liter) {
        fade.put(fad, liter);
    }

    public double getLiterFraFad(Fad fad) {
        return fade.getOrDefault(fad, 0.0);
    }

    public ArrayList<Fad> getFadList() {
        return new ArrayList<>(fade.keySet());
    }

    // Afledt: samlet mængde fra alle fade (før vand)
    public double getLiter() {
        double sum = 0;
        for (double liter : fade.values()) {
            sum += liter;
        }
        return sum;
    }

    // Afledt: samlet mængde inkl. vand
    public double getTotalLiter() {
        return getLiter() + vandLiter;
    }

    //Whisky (flasker)

    // Opretter én flaske. Flaskerne nummereres fortløbende inden for blandingen.
    public Whisky opretWhisky(int whiskyId, LocalDate tappeDato, double liter) {
        Whisky whisky = new Whisky(whiskyId, whiskyer.size() + 1, tappeDato, liter, this);
        whiskyer.add(whisky);
        return whisky;
    }

    public ArrayList<Whisky> getWhiskyer() {
        return new ArrayList<>(whiskyer);
    }

    // hvor meget der er tappet på flasker
    public double getTappetLiter() {
        double sum = 0;
        for (Whisky whisky : whiskyer) {
            sum += whisky.getLiter();
        }
        return sum;
    }

    // Afledt: hvor meget der er tilbage i blandingen
    public double getResterendeLiter() {
        return getTotalLiter() - getTappetLiter();
    }

    @Override
    public String toString() {
        return "Blanding{" +
                "blandingId=" + blandingId +
                ", dato=" + dato +
                ", navn='" + navn + '\'' +
                ", totalLiter=" + getTotalLiter() +
                ", resterendeLiter=" + getResterendeLiter() +
                ", alkoholprocent=" + alkoholprocent +
                '}';
    }
}