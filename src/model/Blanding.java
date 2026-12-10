package model;

import org.jetbrains.annotations.Nullable;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

//En sammenhældning af indhold fra ét eller flere fade, evt. fortyndet med vand.
//indeholder det, der er fælles for alle de flasker (whisky), der tappes fra den.
public class Blanding implements Serializable, HarId {
    private final int blandingId;
    private final LocalDate dato;
    private final String navn;
    private final double alkoholprocent; // færdig styrke efter evt. vand
    @Nullable
    private final Double vandLiter;// nul vand = cask strength
    @Nullable
    private final String vandKilde;// null hvis der ikke er tilsat vand
    @Nullable
    private final String beskrivelse;

    // fad -> antal liter taget fra fadet
    private final Map<Fad, Double> fade;

    public Blanding(int blandingId, LocalDate dato, String navn, double alkoholprocent,
                    @Nullable Double vandLiter, @Nullable String vandKilde, @Nullable String beskrivelse) {
        this.blandingId = blandingId;
        this.dato = dato;
        this.navn = navn;
        this.alkoholprocent = alkoholprocent;
        this.vandLiter = vandLiter;
        this.vandKilde = vandKilde;
        this.beskrivelse = beskrivelse;
        this.fade = new LinkedHashMap<>();
    }

    @Override
    public int getId() {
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

    public @Nullable Double getVandLiter() {
        return vandLiter;
    }

    public @Nullable String getVandKilde() {
        return vandKilde;
    }

    public @Nullable String getBeskrivelse() {
        return beskrivelse;
    }

    //HUSK controller skal tjekke   , at fadet ikke allerede er med, før denne kaldes
    public void addFad(Fad fad, double liter) {
        fade.put(fad, liter);
    }

    //Her får man det individuelle fads liter, som er i blandingen
    public double getLiterFraFad(Fad fad) {
        return fade.getOrDefault(fad, 0.0);
    }

    //her får man kun fadene
    public ArrayList<Fad> getFadList() {
        return new ArrayList<>(fade.keySet());
    }

    // Samlet mængde fra alle fade (før vand)
    public double getLiter() {
        double sum = 0;
        for (double liter : fade.values()) {
            sum += liter;
        }
        return sum;
    }

    // Samlet mængde inkl. vand
    public double getTotalLiter() {
        if (vandLiter == null) {
            return getLiter();
        }
        return getLiter() + vandLiter;
    }

    // ét fad = single cask, flere fade = single malt, uden vand = cask strength
    public String getType() {
        String type;
        if (fade.size() == 1) {
            type = "Single cask";
        } else {
            type = "Single malt";
        }
        if (vandLiter == null || vandLiter == 0) {
            type += ", cask strength";
        }
        return type;
    }

    @Override
    public String toString() {
        return "ID: " + blandingId +
                ", '" + navn +
                "', " + alkoholprocent + "%";
    }
}