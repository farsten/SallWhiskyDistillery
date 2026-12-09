package controller;

import model.*;
import org.jetbrains.annotations.Nullable;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {

    //UC1: Registrér mark
    public static Mark opretMark(String navn) {
        if (navn == null || navn.isBlank()) {
            throw new IllegalArgumentException("Ugyldigt navn angivet");
        }

        Mark mark = new Mark(næsteMarkId(), navn.trim());
        Storage.addMark(mark);
        return mark;
    }

    //UC2: Registrér maltbatch
    public static MaltBatch opretMaltBatch(String kornsort, LocalDate høstDato, Mark mark) {
        if (kornsort == null || kornsort.isBlank()) {
            throw new IllegalArgumentException("Ugyldigt kornsort angivet");
        }
        if (høstDato == null) {
            throw new IllegalArgumentException("Vælg en høst dato");
        }
        if (høstDato.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Kan ikke vælge høst dato i fremtiden");
        }
        if (mark == null) {
            throw new IllegalArgumentException("Der skal vælges en mark");
        }

        MaltBatch maltBatch = new MaltBatch(næsteBatchId(), kornsort.trim(), høstDato, mark);
        Storage.addMaltBatch(maltBatch);
        return maltBatch;
    }

    //UC4: Registrér destillering
    public static Destillering registrerDestillering(LocalDate startDato, LocalDate slutDato, double mængdeLiter,
                                                     double alkoholProcent, @Nullable String rygemateriale,
                                                     @Nullable String kommentar, MaltBatch maltBatch, Medarbejder medarbejder) {
        if (maltBatch == null) {
            throw new IllegalArgumentException("Der skal vælges en maltbatch");
        }
        if (medarbejder == null) {
            throw new IllegalArgumentException("Der skal vælges en medarbejder");
        }
        if (startDato == null || slutDato == null) {
            throw new IllegalArgumentException("Start- og slutdato skal udfyldes");
        }
        if (slutDato.isBefore(startDato)) {
            throw new IllegalArgumentException("Slutdato kan ikke ligge før startdato");
        }
        if (mængdeLiter <= 0) {
            throw new IllegalArgumentException("Mængden skal være større end 0 liter");
        }
        if (alkoholProcent < 0 || alkoholProcent > 100) {
            throw new IllegalArgumentException("Alkoholprocent skal være mellem 0 og 100");
        }

        //rygemateriale er valgfrit. Et tomt felt fra GUI'en gemmes som null = ikke røget
        if (rygemateriale != null && rygemateriale.isBlank()) {
            rygemateriale = null;
        }

        Destillering destillering = new Destillering(næsteNewMakeNr(), startDato, slutDato, mængdeLiter,
                alkoholProcent, rygemateriale, kommentar, maltBatch, medarbejder);
        Storage.addDestillering(destillering);
        return destillering;
    }

    //UC5: Registrér fad
    public static Fad opretFad(int størrelse, String leverandør, @Nullable String tidligereIndhold) {
        if (størrelse <= 0) {
            throw new IllegalArgumentException("Fadets størrelse skal være større end 0 liter");
        }
        if (leverandør == null || leverandør.isBlank()) {
            throw new IllegalArgumentException("Angiv fadets leverandør");
        }

        //tidligereIndhold må godt være null, hvis fadet er nyt - det er dog ofte genbrugt
        Fad fad = new Fad(næsteFadId(), størrelse, leverandør, tidligereIndhold);
        Storage.addFad(fad);
        return fad;
    }

    //UC6: Registrér påfyldning på fad
    public static Påfyldning registrerPåfyldning(LocalDate dato, double liter, double alkoholprocent,
                                                 Fad fad, Destillering destillering) {
        if (fad == null) {
            throw new IllegalArgumentException("Der skal vælges et fad");
        }
        if (destillering == null) {
            throw new IllegalArgumentException("Der skal vælges en destillering");
        }
        if (liter <= 0) {
            throw new IllegalArgumentException("Liter kan ikke være 0 eller under");
        }
        if (alkoholprocent < 0 || alkoholprocent > 100) {
            throw new IllegalArgumentException("Alkoholprocent skal være mellem 0 og 100");
        }
        if (dato == null) {
            throw new IllegalArgumentException("Vælg en dato for påfyldningen");
        }
        if (dato.isBefore(destillering.getSlutDato())) {
            throw new IllegalArgumentException("Angivet dato er før destilleringens slut dato");
        }

        //pladstjek på fadet
        if (fad.getIndholdLiter() + liter > fad.getStørrelse()) {
            double plads = fad.getStørrelse() - fad.getIndholdLiter();
            throw new IllegalArgumentException("Fadet har kun plads til " + plads + " liter");
        }

        //pladstjek på destilleringen: man kan ikke hælde mere på fade, end destilleringen gav
        double resterende = beregnResterendeLiterDestillering(destillering);
        if (liter > resterende) {
            throw new IllegalArgumentException("NM " + destillering.getNewMakeNr()
                    + " har kun " + resterende + " liter tilbage");
        }

        Påfyldning påfyldning = new Påfyldning(næstePåfyldningId(), dato, fad, liter, alkoholprocent, destillering);
        fad.addPåfyldning(påfyldning);
        Storage.addPåfyldning(påfyldning); //gemmer også fadets nye påfyldning
        return påfyldning;
    }

    //UC9: Registrér fadplacering
    public static void placerFad(Fad fad, Lager lager, int reol, int hylde, int plads) {
        if (lager == null) {
            throw new IllegalArgumentException("Der skal vælges et lager");
        }
        if (fad == null) {
            throw new IllegalArgumentException("Der skal vælges et fad");
        }

        Lagerplacering placering = lager.findLagerplacering(reol, hylde, plads);
        if (placering == null) {
            throw new IllegalArgumentException("Reol " + reol + ", hylde " + hylde + ", plads " + plads + " findes ikke");
        }
        fad.setLagerplacering(placering); //Fad afviser selv en optaget plads
        Storage.gem(); //placeringen ændrer eksisterende objekter, så der gemmes her
    }

    //UC10: Opret blanding
    public static Blanding opretBlanding(LocalDate dato, String navn, double alkoholprocent,
                                         double vandLiter, String vandKilde, String beskrivelse) {
        if (dato == null) {
            throw new IllegalArgumentException("Vælg en dato for blandingen");
        }
        if (navn == null || navn.isBlank()) {
            throw new IllegalArgumentException("Blandingen skal have et navn");
        }
        //whisky skal have mindst 40 % alkohol
        if (alkoholprocent < 40 || alkoholprocent > 100) {
            throw new IllegalArgumentException("Whisky skal have en alkoholprocent mellem 40 og 100");
        }
        if (vandLiter < 0) {
            throw new IllegalArgumentException("Mængden af vand kan ikke være negativ");
        }
        if (vandLiter > 0 && (vandKilde == null || vandKilde.isBlank())) {
            throw new IllegalArgumentException("Angiv hvor vandet kommer fra");
        }

        //uden vand gemmes kilden som null = cask strength
        if (vandLiter == 0) {
            vandKilde = null;
        }

        Blanding blanding = new Blanding(næsteBlandingId(), dato, navn.trim(), alkoholprocent,
                vandLiter, vandKilde, beskrivelse);
        Storage.addBlanding(blanding);
        return blanding;
    }

    public static void tilføjFadTilBlanding(Blanding blanding, Fad fad, double liter) {
        if (blanding == null) {
            throw new IllegalArgumentException("Der skal vælges en blanding");
        }
        if (fad == null) {
            throw new IllegalArgumentException("Der skal vælges et fad");
        }
        if (fad.getPåfyldninger().isEmpty()) {
            throw new IllegalArgumentException("Der er ingen påfyldninger på det valgte fad");
        }
        if (!fad.erKlarTilTapning(blanding.getDato())) {
            throw new IllegalArgumentException("Fad nr. " + fad.getFadId() + " har ikke lagret i mindst 3 år");
        }
        if (blanding.getFadList().contains(fad)) {
            throw new IllegalArgumentException("Fadet er allerede med i blandingen");
        }
        if (liter <= 0) {
            throw new IllegalArgumentException("Liter kan ikke være 0 eller under");
        }

        //man kan ikke tappe mere fra fadet, end der er tilbage
        double tilbage = fad.getIndholdLiter() - beregnUdtagetLiterFadTilBlanding(fad);
        if (liter > tilbage) {
            throw new IllegalArgumentException("Fad nr. " + fad.getFadId()
                    + " har kun " + tilbage + " liter tilbage");
        }

        blanding.addFad(fad, liter);
        Storage.gem(); //blandingen findes allerede i storage, så ændringen gemmes her
    }

    //UC11: Opret whiskyprodukt
    //Tapper et antal flasker fra blandingen. Blandingen består med det, der er tilbage.
    public static ArrayList<Whisky> opretWhisky(Blanding blanding, LocalDate tappeDato, int antal, double literPrFlaske) {
        if (blanding == null) {
            throw new IllegalArgumentException("Der skal vælges en blanding");
        }
        if (blanding.getFadList().isEmpty()) {
            throw new IllegalArgumentException("Der er ingen fad i blandingen");
        }
        if (tappeDato == null) {
            throw new IllegalArgumentException("Vælg en dato for tapningen");
        }
        if (tappeDato.isBefore(blanding.getDato())) {
            throw new IllegalArgumentException("Tapningen kan ikke ligge før blandingens dato");
        }
        if (antal <= 0 || literPrFlaske <= 0) {
            throw new IllegalArgumentException("Antal flasker og flaskestørrelse skal være større end 0");
        }

        //man kan ikke tappe mere, end der er tilbage i blandingen
        double tilbage = blanding.getTotalLiter() - beregnTappetLiter(blanding);
        double kræves = antal * literPrFlaske;
        if (kræves > tilbage) {
            throw new IllegalArgumentException("Blandingen har kun " + tilbage
                    + " liter tilbage, men " + antal + " flasker kræver " + kræves + " liter");
        }

        //flaskerne nummereres videre fra de flasker, der allerede er tappet fra blandingen
        int flaskeNr = findWhiskyerIBlanding(blanding).size();
        ArrayList<Whisky> nyeWhiskyer = new ArrayList<>();
        for (int i = 0; i < antal; i++) {
            flaskeNr++;
            Whisky whisky = new Whisky(næsteWhiskyId(), flaskeNr, tappeDato, literPrFlaske, blanding);
            Storage.addWhisky(whisky);
            nyeWhiskyer.add(whisky);
        }
        return nyeWhiskyer;
    }

    //UC7: Opret lager
    public static Lager opretLager(String adresse) {
        if (adresse == null || adresse.isBlank()) {
            throw new IllegalArgumentException("Angiv lagerets adresse");
        }

        Lager lager = new Lager(næsteLagerId(), adresse.trim());
        Storage.addLager(lager);
        return lager;
    }

    //UC8: Tilføj reol til lager
    public static void opretReol(Lager lager, int reol, int antalHylder, int pladserPrHylde) {
        if (lager == null) {
            throw new IllegalArgumentException("Der skal vælges et lager");
        }
        lager.opretReol(reol, antalHylder, pladserPrHylde);
        Storage.gem(); //lageret findes allerede i storage, så de nye pladser gemmes her
    }

    //UC12: Vis whiskyhistorik
    public static String visWhiskyHistorik(int whiskyId) {
        Whisky whisky = findWhisky(whiskyId);
        if (whisky == null) {
            throw new IllegalArgumentException("Whisky nr. " + whiskyId + " findes ikke");
        }

        Blanding blanding = whisky.getBlanding();
        String historik = blanding.getNavn() + " (" + blanding.getAlkoholprocent() + "%)\n";
        historik += "Flaske " + whisky.getFlaskeNr() + " af " + findWhiskyerIBlanding(blanding).size()
                + ", " + whisky.getLiter() + " liter, tappet " + whisky.getTappeDato() + "\n";
        if (blanding.getBeskrivelse() != null && !blanding.getBeskrivelse().isBlank()) {
            historik += "Beskrivelse: " + blanding.getBeskrivelse() + "\n";
        }

        historik += "\n- Blanding: " + blanding.getDato() + ", " + blanding.getLiter() + " liter fra fade\n";
        if (blanding.getVandLiter() > 0) {
            historik += "- Fortyndet med " + blanding.getVandLiter() + " liter vand fra "
                    + blanding.getVandKilde() + "\n";
        } else {
            historik += "- Ikke fortyndet (cask strength)\n";
        }
        historik += "- Type: " + blanding.getType() + " (fra " + blanding.getFadList().size() + " fad)\n";

        for (Fad fad : blanding.getFadList()) {
            historik += "- " + blanding.getLiterFraFad(fad) + " liter fra fad #" + fad.getFadId()
                    + ", tidligere " + fad.getTidligereIndhold()
                    + ", fra " + fad.getLeverandør() + "\n";
            historik += "- Placering: " + fad.getPlacering() + "\n";

            for (Påfyldning påfyldning : fad.getPåfyldninger()) {
                Destillering d = påfyldning.getDestillering();
                MaltBatch batch = d.getMaltBatch();

                historik += "- " + påfyldning.getLiter() + " liter påfyldt " + påfyldning.getDato()
                        + " fra NM " + d.getNewMakeNr() + "\n";
                historik += "   Destilleret af " + d.getMedarbejder().getNavn()
                        + " af " + batch.getKornsort()
                        + " fra marken " + batch.getMark().getNavn() + "\n";
                if (d.getRygemateriale() != null) {
                    historik += "- Røget med " + d.getRygemateriale() + "\n";
                }
            }
        }
        return historik;
    }

    //UC3: Opret medarbejder
    public static Medarbejder opretMedarbejder(String navn) {
        if (navn == null || navn.isBlank()) {
            throw new IllegalArgumentException("Ugyldigt navn angivet");
        }

        Medarbejder medarbejder = new Medarbejder(næsteMedarbejderId(), navn.trim());
        Storage.addMedarbejdere(medarbejder);
        return medarbejder;
    }

    //Data
    // true hvis der ikke er gemt noget endnu (bruges til at oprette testdata ved første opstart)
    public static boolean erTom() {
        return Storage.erTom();
    }

    //Beregninger
    //Hvor mange liter der er tilbage af en destillering, som endnu ikke er hældt på fad
    public static double beregnResterendeLiterDestillering(Destillering destillering) {
        if (destillering == null) {
            throw new IllegalArgumentException("Der skal vælges en destillering");
        }
        double brugt = 0;
        for (Påfyldning påfyldning : Storage.getPåfyldninger()) {
            if (påfyldning.getDestillering() == destillering) {
                brugt += påfyldning.getLiter();
            }
        }
        return destillering.getMængdeLiter() - brugt;
    }

    //Hvor mange liter der er tappet fra et fad til blandinger
    public static double beregnUdtagetLiterFadTilBlanding(Fad fad) {
        if (fad == null) {
            throw new IllegalArgumentException("Der skal vælges et fad");
        }
        double udtaget = 0;
        for (Blanding blanding : Storage.getBlandinger()) {
            udtaget += blanding.getLiterFraFad(fad);
        }
        return udtaget;
    }

    // Hvor meget der er tilbage i et fad efter blanding
    public static double beregnLiterTilbageFad(Fad fad) {
        if (fad == null) {
            throw new IllegalArgumentException("Der skal vælges et fad");
        }
        return fad.getIndholdLiter() - beregnUdtagetLiterFadTilBlanding(fad);
    }

    //Hvor mange liter der er i en blanding efter tapning
    public static double beregnLiterTilbageBlanding(Blanding blanding) {
        if (blanding == null) {
            throw new IllegalArgumentException("Der skal vælges en blanding");
        }

        return blanding.getTotalLiter() - beregnTappetLiter(blanding);

    }

    //Hvor mange liter der er tappet på flasker fra en blanding
    public static double beregnTappetLiter(Blanding blanding) {
        if (blanding == null) {
            throw new IllegalArgumentException("Der skal vælges en blanding");
        }
        double tappet = 0;
        for (Whisky whisky : Storage.getWhiskyer()) {
            if (whisky.getBlanding() == blanding) {
                tappet += whisky.getLiter();
            }
        }
        return tappet;
    }

    //Næste ledige id'er: højeste eksisterende + 1
    public static int næsteNewMakeNr() {
        int højeste = 0;
        for (Destillering d : Storage.getDestilleringer()) {
            if (d.getNewMakeNr() > højeste) {
                højeste = d.getNewMakeNr();
            }
        }
        return højeste + 1;
    }

    public static int næsteMarkId() {
        int højeste = 0;
        for (Mark mark : Storage.getMarker()) {
            if (mark.getMarkId() > højeste) {
                højeste = mark.getMarkId();
            }
        }
        return højeste + 1;
    }

    //unikt på tværs af alle blandinger
    public static int næsteWhiskyId() {
        int højeste = 0;
        for (Whisky whisky : Storage.getWhiskyer()) {
            if (whisky.getWhiskyId() > højeste) {
                højeste = whisky.getWhiskyId();
            }
        }
        return højeste + 1;
    }

    public static int næsteBatchId() {
        int højeste = 0;
        for (MaltBatch batch : Storage.getMaltBatch()) {
            if (batch.getBatchId() > højeste) {
                højeste = batch.getBatchId();
            }
        }
        return højeste + 1;
    }

    public static int næsteFadId() {
        int højeste = 0;
        for (Fad fad : Storage.getFade()) {
            if (fad.getFadId() > højeste) {
                højeste = fad.getFadId();
            }
        }
        return højeste + 1;
    }

    public static int næstePåfyldningId() {
        int højeste = 0;
        for (Påfyldning påfyldning : Storage.getPåfyldninger()) {
            if (påfyldning.getPåfyldningId() > højeste) {
                højeste = påfyldning.getPåfyldningId();
            }
        }
        return højeste + 1;
    }

    public static int næsteLagerId() {
        int højeste = 0;
        for (Lager lager : Storage.getLagre()) {
            if (lager.getLagerId() > højeste) {
                højeste = lager.getLagerId();
            }
        }
        return højeste + 1;
    }

    public static int næsteBlandingId() {
        int højeste = 0;
        for (Blanding blanding : Storage.getBlandinger()) {
            if (blanding.getBlandingId() > højeste) {
                højeste = blanding.getBlandingId();
            }
        }
        return højeste + 1;
    }

    public static int næsteMedarbejderId() {
        int højeste = 0;
        for (Medarbejder medarbejder : Storage.getMedarbejdere()) {
            if (medarbejder.getMedarbejderId() > højeste) {
                højeste = medarbejder.getMedarbejderId();
            }
        }
        return højeste + 1;
    }

    //Søgninger
    public static ArrayList<Fad> findFadeKlarTilTapning() {
        ArrayList<Fad> klar = new ArrayList<>();
        for (Fad fad : Storage.getFade()) {
            if (fad.erKlarTilTapning(LocalDate.now()) && beregnLiterTilbageFad(fad) > 0) {
                klar.add(fad);
            }
        }
        return klar;
    }
    public static ArrayList<Fad> findFadeEfterTidligereIndhold(String søgeord) {
        if (søgeord == null || søgeord.isBlank()) {
            throw new IllegalArgumentException("Ugyldigt søgeord indtastet");
        }

        ArrayList<Fad> resultat = new ArrayList<>();
        søgeord = søgeord.trim().toLowerCase();
        for (Fad fad : Storage.getFade()) {
            String indhold = fad.getTidligereIndhold();
            if (indhold != null && indhold.toLowerCase().contains(søgeord)) {
                resultat.add(fad);
            }
        }
        return resultat;
    }

    //Alle flasker, der er tappet fra en blanding
    public static ArrayList<Whisky> findWhiskyerIBlanding(Blanding blanding) {
        if (blanding == null) {
            throw new IllegalArgumentException("Der skal vælges en blanding");
        }
        ArrayList<Whisky> resultat = new ArrayList<>();
        for (Whisky whisky : Storage.getWhiskyer()) {
            if (whisky.getBlanding() == blanding) {
                resultat.add(whisky);
            }
        }
        return resultat;
    }

    //K14: ledige pladser på et lager
    public static ArrayList<Lagerplacering> findLedigePladser(Lager lager) {
        if (lager == null) {
            throw new IllegalArgumentException("Ugyldigt lager");
        }
        return new ArrayList<>(lager.getLedigePladser());
    }

    //Alle pladser, der er optaget af et fad
    public static ArrayList<Lagerplacering> findOptagnePladser() {
        ArrayList<Lagerplacering> optagne = new ArrayList<>();
        for (Fad fad : Storage.getFade()) {
            if (fad.getLagerplacering() != null) {
                optagne.add(fad.getLagerplacering());
            }
        }
        return optagne;
    }

    //Find metoder
    public static Mark findMark(int markId) {
        for (Mark mark : Storage.getMarker()) {
            if (mark.getMarkId() == markId) {
                return mark;
            }
        }
        return null;
    }

    public static MaltBatch findMaltBatch(int maltBatchId) {
        for (MaltBatch maltBatch : Storage.getMaltBatch()) {
            if (maltBatch.getBatchId() == maltBatchId) {
                return maltBatch;
            }
        }
        return null;
    }

    public static Medarbejder findMedarbejder(int medarbejderId) {
        for (Medarbejder medarbejder : Storage.getMedarbejdere()) {
            if (medarbejder.getMedarbejderId() == medarbejderId) {
                return medarbejder;
            }
        }
        return null;
    }

    public static Destillering findDestillering(int newMakeNr) {
        for (Destillering d : Storage.getDestilleringer()) {
            if (d.getNewMakeNr() == newMakeNr) {
                return d;
            }
        }
        return null;
    }

    public static Fad findFad(int fadId) {
        for (Fad fad : Storage.getFade()) {
            if (fad.getFadId() == fadId) {
                return fad;
            }
        }
        return null;
    }

    public static Påfyldning findPåfyldning(int påfyldningId) {
        for (Påfyldning påfyldning : Storage.getPåfyldninger()) {
            if (påfyldning.getPåfyldningId() == påfyldningId) {
                return påfyldning;
            }
        }
        return null;
    }

    public static Lager findLager(int lagerId) {
        for (Lager lager : Storage.getLagre()) {
            if (lager.getLagerId() == lagerId) {
                return lager;
            }
        }
        return null;
    }

    public static Blanding findBlanding(int blandingId) {
        for (Blanding blanding : Storage.getBlandinger()) {
            if (blanding.getBlandingId() == blandingId) {
                return blanding;
            }
        }
        return null;
    }

    public static Whisky findWhisky(int whiskyId) {
        for (Whisky whisky : Storage.getWhiskyer()) {
            if (whisky.getWhiskyId() == whiskyId) {
                return whisky;
            }
        }
        return null;
    }

    public static ArrayList<Lager> getLagre() {
        return Storage.getLagre();
    }

    public static ArrayList<Fad> getFade() {
        return Storage.getFade();
    }

    public static ArrayList<Mark> getMarker() {
        return Storage.getMarker();
    }

    public static ArrayList<MaltBatch> getMaltBatch() {
        return Storage.getMaltBatch();
    }

    public static ArrayList<Destillering> getDestilleringer() {
        return Storage.getDestilleringer();
    }

    public static ArrayList<Whisky> getWhiskyer() {
        return Storage.getWhiskyer();
    }

    public static ArrayList<Medarbejder> getMedarbejdere() {
        return Storage.getMedarbejdere();
    }

    public static ArrayList<Blanding> getBlandinger() {
        return Storage.getBlandinger();
    }

    public static ArrayList<Påfyldning> getPåfyldninger() {
        return Storage.getPåfyldninger();
    }
}
