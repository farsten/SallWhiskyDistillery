package storage;

import model.*;

import java.io.*;
import java.util.ArrayList;

public class Storage {
    private static final String FILNAVN = "storage.ser";

    // Alle lister samles i ét objekt, så hele datamodellen kan gemmes og hentes i ét hug.
    // Så bevares referencerne mellem objekterne (fx fad <-> lagerplacering).
    private static class Data implements Serializable {
        private static final long serialVersionUID = 1L;

        private final ArrayList<Lager> lagre = new ArrayList<>();
        private final ArrayList<Fad> fade = new ArrayList<>();
        private final ArrayList<Mark> marker = new ArrayList<>();
        private final ArrayList<MaltBatch> maltBatches = new ArrayList<>();
        private final ArrayList<Destillering> destilleringer = new ArrayList<>();
        private final ArrayList<Whisky> whiskyer = new ArrayList<>();
        private final ArrayList<Medarbejder> medarbejdere = new ArrayList<>();
        private final ArrayList<Blanding> blandinger = new ArrayList<>();
        private final ArrayList<Påfyldning> påfyldninger = new ArrayList<>();
    }

    private static boolean brugFil = true;
    private static Data data = hent(); // hentes EN gang, når Storage bruges første gang

    //Serialisering
    // Gemmer hele storage i filen
    public static void gem() {
        if (!brugFil) {
            return;
        }
        try (FileOutputStream f_out = new FileOutputStream(FILNAVN);
             ObjectOutputStream obj_out = new ObjectOutputStream(f_out)
        ) {
            obj_out.writeObject(data);
        } catch (IOException ex) {
            IO.println("Error serializing storage");
            IO.println(ex);
        }
    }

    // Henter storage fra filen
    private static Data hent() {
        if (!new File(FILNAVN).exists()) { //Findes den ikke, startes med et tomt storage
            return new Data();
        }
        try (FileInputStream f_in = new FileInputStream(FILNAVN);
             ObjectInputStream obj_in = new ObjectInputStream(f_in)
        ) {
            return (Data) obj_in.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            IO.println("Error deserializing storage");
            IO.println(ex);
            return new Data();
        }
    }

    //KUN TIL TESTS!! Rydder og slår filen fra, så testene ikke overskriver rigtige data
    public static void ryd() {
        brugFil = false;
        data = new Data();
    }

    public static boolean erTom() {
        return data.marker.isEmpty() && data.fade.isEmpty() && data.lagre.isEmpty();
    }

    //Lager
    public static ArrayList<Lager> getLagre() {
        return new ArrayList<>(data.lagre);
    }

    public static void addLager(Lager lager) {
        data.lagre.add(lager);
        gem();
    }

    //Fad
    public static ArrayList<Fad> getFade() {
        return new ArrayList<>(data.fade);
    }

    public static void addFad(Fad fad) {
        data.fade.add(fad);
        gem();
    }

    //Mark
    public static ArrayList<Mark> getMarker() {
        return new ArrayList<>(data.marker);
    }

    public static void addMark(Mark mark) {
        data.marker.add(mark);
        gem();
    }

    //MaltBatch
    public static ArrayList<MaltBatch> getMaltBatch() {
        return new ArrayList<>(data.maltBatches);
    }

    public static void addMaltBatch(MaltBatch maltBatch) {
        data.maltBatches.add(maltBatch);
        gem();
    }

    //Destillering
    public static ArrayList<Destillering> getDestilleringer() {
        return new ArrayList<>(data.destilleringer);
    }

    public static void addDestillering(Destillering destillering) {
        data.destilleringer.add(destillering);
        gem();
    }

    //Whisky
    public static ArrayList<Whisky> getWhiskyer() {
        return new ArrayList<>(data.whiskyer);
    }

    public static void addWhisky(Whisky whisky) {
        data.whiskyer.add(whisky);
        gem();
    }

    //Medarbejdere
    public static ArrayList<Medarbejder> getMedarbejdere() {
        return new ArrayList<>(data.medarbejdere);
    }

    public static void addMedarbejdere(Medarbejder medarbejder) {
        data.medarbejdere.add(medarbejder);
        gem();
    }

    //Blandinger
    public static ArrayList<Blanding> getBlandinger() {
        return new ArrayList<>(data.blandinger);
    }

    public static void addBlanding(Blanding blanding) {
        data.blandinger.add(blanding);
        gem();
    }

    //Påfyldninger
    public static ArrayList<Påfyldning> getPåfyldninger() {
        return new ArrayList<>(data.påfyldninger);
    }

    public static void addPåfyldning(Påfyldning påfyldning) {
        data.påfyldninger.add(påfyldning);
        gem();
    }
}