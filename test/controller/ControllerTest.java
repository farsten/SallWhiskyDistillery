package controller;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ControllerTest {

    private static final LocalDate BLANDINGSDATO = LocalDate.of(2026, 11, 1);

    private Mark mark;
    private MaltBatch maltBatch;
    private Medarbejder medarbejder;

    @BeforeEach
    void setUp() {
        Storage.ryd(); // rydder og slår saving til fil fra, så testene ikke rører storage.ser
        mark = Controller.opretMark("Stadsgård");  // mark nr. 1
        Controller.opretFad(200, "L", "Vin");  // fad nr. 1 (tomt)
        maltBatch = Controller.opretMaltBatch("Evergreen", LocalDate.of(2020, 8, 15), mark);
        medarbejder = Controller.opretMedarbejder("Snævar");
    }

    //Hjælpemetoder
    private Destillering lavDestillering() {
        return lavDestillering(400);
    }

    private Destillering lavDestillering(double liter) {
        return Controller.registrerDestillering(LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 22), liter, 68.5, "", "", maltBatch, medarbejder);
    }

    // Fad påfyldt i 2021, så det er klar til tapning

    private Fad lavKlartFad(Destillering destillering, double liter) {
        return lavKlartFad(destillering, liter, 130);
    }

    private Fad lavKlartFad(Destillering destillering, double liter, int størrelse) {
        Fad fad = Controller.opretFad(størrelse, "Casknolia", "Sherry");
        Controller.registrerPåfyldning(LocalDate.of(2021, 3, 1), liter, 63, fad, destillering);
        return fad;
    }

    // Hjælpe metode til registrerPåfyldning()
    private Fad basisdataPåfyldning() {
        Storage.ryd();

        mark = Controller.opretMark("Stadsgård");
        maltBatch = Controller.opretMaltBatch("Evergreen", LocalDate.of(2020, 8, 15), mark);
        medarbejder = Controller.opretMedarbejder("Snævar");

        return Controller.opretFad(130, "Casknolia", "Sherry");
    }

    //Hjælpe metode til placerFad
    private Lager basisdataPlacerFad() {
        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 2, 3, 2);

        Fad f2 = Controller.opretFad(130, "Casknolia", "Sherry");
        Controller.placerFad(f2, lager, 2, 3, 2);

        return lager;
    }


    private void påfyldFadMedDato(Fad fad, Destillering d, LocalDate dato) {
        Controller.registrerPåfyldning(dato, 50, 63, fad, d);
    }

    //Hjælpemetode til findWhisky
    private Whisky lavWhisky(){
        Destillering d = lavDestillering();
        Fad fad = lavKlartFad(d, 100);

        Blanding blanding = Controller.opretBlanding(
                BLANDINGSDATO, "A", 52.2, 0, null, "");

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        return Controller.opretWhisky(blanding, BLANDINGSDATO, 1, 0.7).get(0);
    }

    private Påfyldning lavPåfyldning() {
        Fad fad = Controller.findFad(1);
        Destillering d = lavDestillering();

        return Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 100, 63, fad, d);
    }

    private Blanding lavBlanding() {
        return Controller.opretBlanding(
                BLANDINGSDATO, "A", 52.2, 0, null, "");
    }

    private void basisdataFindWhiskyerIBlanding() {
        Destillering d = lavDestillering();

        Fad f1 = lavKlartFad(d, 100);
        Fad f2 = lavKlartFad(d, 100);

        Blanding b1 = lavBlanding();
        Blanding b2 = lavBlanding();
        Blanding b3 = lavBlanding();

        Controller.tilføjFadTilBlanding(b1, f1, 100);
        Controller.tilføjFadTilBlanding(b2, f2, 100);

        Controller.opretWhisky(b1, BLANDINGSDATO, 2, 0.7);
        Controller.opretWhisky(b2, BLANDINGSDATO, 1, 0.7);
    }

    private Destillering lavDestilleringMedNr(int newMakeNr) {
        Destillering d = new Destillering(
                newMakeNr,
                LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 22),
                400, 68.5, null, "", maltBatch, medarbejder);

        Storage.addDestillering(d);

        return d;
    }

    private Mark lavMarkMedId(int markId, String navn) {
        Mark mark = new Mark(markId, navn);
        Storage.addMark(mark);
        return mark;
    }

    private MaltBatch lavMaltBatchMedId(int batchId, String kornsort) {
        MaltBatch batch = new MaltBatch(
                batchId, kornsort,
                LocalDate.of(2020, 8, 15), mark);

        Storage.addMaltBatch(batch);

        return batch;
    }

    private Fad lavFadMedId(int fadId) {
        Fad fad = new Fad(fadId, 200, "L", "Vin");

        Storage.addFad(fad);

        return fad;
    }

    private Påfyldning lavPåfyldningMedId(int påfyldningId,
                                          Destillering d) {
        Fad fad = Controller.findFad(1);

        Påfyldning påfyldning = new Påfyldning(
                påfyldningId,
                LocalDate.of(2021, 2, 28),
                fad, 50, 63, d);

        Storage.addPåfyldning(påfyldning);

        return påfyldning;
    }

    private Lager lavLagerMedId(int lagerId, String adresse) {
        Lager lager = new Lager(lagerId, adresse);

        Storage.addLager(lager);

        return lager;
    }

    private Blanding lavBlandingMedId(int blandingId, String navn) {
        Blanding blanding = new Blanding(
                blandingId, BLANDINGSDATO, navn,
                52.2, 0.0, null, "");

        Storage.addBlanding(blanding);

        return blanding;
    }

    private Medarbejder lavMedarbejderMedId(int medarbejderId, String navn) {
        Medarbejder medarbejder = new Medarbejder(medarbejderId, navn);

        Storage.addMedarbejdere(medarbejder);

        return medarbejder;
    }

    private Whisky lavWhiskyMedId(int whiskyId, int flaskeNr,
                                  Blanding blanding) {
        Whisky whisky = new Whisky(
                whiskyId, flaskeNr, BLANDINGSDATO, 0.7, blanding);

        Storage.addWhisky(whisky);

        return whisky;
    }

    private void påfyldDestillering(Destillering d, double liter) {
        Fad fad = Controller.findFad(1);

        Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), liter, 63, fad, d);
    }

    private Blanding lavKlarBlanding() {
        Destillering d = lavDestillering();
        Fad fad = lavKlartFad(d, 100);

        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        return blanding;
    }

    private Blanding lavKlarBlandingMedVand() {
        Destillering d = lavDestillering();
        Fad fad = lavKlartFad(d, 100);

        Blanding blanding = Controller.opretBlanding(
                BLANDINGSDATO, "A", 46, 20, "Dal", "");

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        return blanding;
    }


    // opretMark()
    @Test
    void opretMark_TC1() {
        Storage.ryd();

        Mark resultat = Controller.opretMark("Mosevang");

        assertNotNull(resultat);
        assertEquals(1, resultat.getMarkId());
        assertEquals("Mosevang", resultat.getNavn());
        assertSame(resultat, Controller.findMark(1));
    }

    @Test
    void opretMark_TC2() {
        Storage.ryd();
        Mark m1 = Controller.opretMark("Mosevang");

        Mark resultat = Controller.opretMark("Mosevang");

        assertNotNull(resultat);
        assertEquals(1, m1.getMarkId());
        assertEquals(2, resultat.getMarkId());
        assertEquals("Mosevang", resultat.getNavn());
        assertSame(resultat, Controller.findMark(2));
    }

    @Test
    void opretMark_TC3() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMark(null)
        );

        assertEquals("Ugyldigt navn angivet",
                exception.getMessage());
        assertNull(Controller.findMark(1));
    }

    @Test
    void opretMark_TC4() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMark("")
        );

        assertEquals("Ugyldigt navn angivet",
                exception.getMessage());
        assertNull(Controller.findMark(1));
    }

    @Test
    void opretMark_TC5() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMark("   ")
        );

        assertEquals("Ugyldigt navn angivet",
                exception.getMessage());
        assertNull(Controller.findMark(1));
    }

    @Test
    void opretMark_TC6() {
        Storage.ryd();

        Mark resultat = Controller.opretMark("  Mosevang  ");

        assertNotNull(resultat);
        assertEquals("Mosevang", resultat.getNavn());
        assertEquals(1, resultat.getMarkId());
        assertSame(resultat, Controller.findMark(1));
    }



    // opretFad()

    @Test
    void opretFad_TC1() {
        Storage.ryd();

        Fad resultat = Controller.opretFad(200, "L", "Vin");

        assertNotNull(resultat);
        assertEquals(1, resultat.getFadId());
        assertEquals(200, resultat.getStørrelse());
        assertEquals("L", resultat.getLeverandør());
        assertEquals("Vin", resultat.getTidligereIndhold());
        assertSame(resultat, Controller.findFad(1));
    }

    @Test
    void opretFad_TC2() {
        Storage.ryd();
        Fad f1 = Controller.opretFad(200, "L", "Vin");

        Fad resultat = Controller.opretFad(200, "L", "Vin");

        assertNotNull(resultat);
        assertEquals(1, f1.getFadId());
        assertEquals(2, resultat.getFadId());
        assertEquals(200, resultat.getStørrelse());
        assertEquals("L", resultat.getLeverandør());
        assertEquals("Vin", resultat.getTidligereIndhold());
        assertSame(resultat, Controller.findFad(2));
    }

    @Test
    void opretFad_TC3() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretFad(0, "L", "Vin")
        );

        assertEquals("Fadets størrelse skal være større end 0 liter",
                exception.getMessage());
        assertNull(Controller.findFad(1));
    }

    @Test
    void opretFad_TC4() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretFad(-5, "L", "Vin")
        );

        assertEquals("Fadets størrelse skal være større end 0 liter",
                exception.getMessage());
        assertNull(Controller.findFad(1));
    }

    @Test
    void opretFad_TC5() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretFad(200, null, "Vin")
        );

        assertEquals("Angiv fadets leverandør",
                exception.getMessage());
        assertNull(Controller.findFad(1));
    }

    @Test
    void opretFad_TC6() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretFad(200, "", "Vin")
        );

        assertEquals("Angiv fadets leverandør",
                exception.getMessage());
        assertNull(Controller.findFad(1));
    }

    @Test
    void opretFad_TC7() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretFad(200, "   ", "Vin")
        );

        assertEquals("Angiv fadets leverandør",
                exception.getMessage());
        assertNull(Controller.findFad(1));
    }

    @Test
    void opretFad_TC8() {
        Storage.ryd();

        Fad resultat = Controller.opretFad(200, "L", null);

        assertNotNull(resultat);
        assertEquals(1, resultat.getFadId());
        assertEquals(200, resultat.getStørrelse());
        assertEquals("L", resultat.getLeverandør());
        assertNull(resultat.getTidligereIndhold());
        assertSame(resultat, Controller.findFad(1));
    }


    // opretMaltBatch()

    @Test
    void opretMaltBatch_TC1() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        MaltBatch resultat = Controller.opretMaltBatch(
                "Irina", LocalDate.of(2020, 8, 1), mark);

        assertNotNull(resultat);
        assertEquals(1, resultat.getBatchId());
        assertEquals("Irina", resultat.getKornsort());
        assertSame(mark, resultat.getMark());
        assertSame(resultat, Controller.findMaltBatch(1));
    }

    @Test
    void opretMaltBatch_TC2() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        MaltBatch mb1 = Controller.opretMaltBatch(
                "Irina", LocalDate.of(2020, 8, 1), mark);

        MaltBatch resultat = Controller.opretMaltBatch(
                "Irina", LocalDate.of(2020, 8, 1), mark);

        assertNotNull(resultat);
        assertEquals(1, mb1.getBatchId());
        assertEquals(2, resultat.getBatchId());
        assertEquals("Irina", resultat.getKornsort());
        assertSame(mark, resultat.getMark());
        assertSame(resultat, Controller.findMaltBatch(2));
    }

    @Test
    void opretMaltBatch_TC3() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMaltBatch(
                        null, LocalDate.of(2020, 8, 1), mark)
        );

        assertEquals("Ugyldigt kornsort angivet",
                exception.getMessage());
        assertNull(Controller.findMaltBatch(1));
    }

    @Test
    void opretMaltBatch_TC4() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMaltBatch(
                        " ", LocalDate.of(2020, 8, 1), mark)
        );

        assertEquals("Ugyldigt kornsort angivet",
                exception.getMessage());
        assertNull(Controller.findMaltBatch(1));
    }

    @Test
    void opretMaltBatch_TC5() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMaltBatch(
                        "Irina", null, mark)
        );

        assertEquals("Vælg en høst dato",
                exception.getMessage());
        assertNull(Controller.findMaltBatch(1));
    }

    @Test
    void opretMaltBatch_TC6() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMaltBatch(
                        "Irina", LocalDate.now().plusDays(1), mark)
        );

        assertEquals("Kan ikke vælge høst dato i fremtiden",
                exception.getMessage());
        assertNull(Controller.findMaltBatch(1));
    }

    @Test
    void opretMaltBatch_TC7() {
        Storage.ryd();
        Controller.opretMark("Stadsgård");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMaltBatch(
                        "Irina", LocalDate.of(2020, 8, 1), null)
        );

        assertEquals("Der skal vælges en mark",
                exception.getMessage());
        assertNull(Controller.findMaltBatch(1));
    }

    @Test
    void opretMaltBatch_TC8() {
        Storage.ryd();
        Mark mark = Controller.opretMark("Stadsgård");

        MaltBatch resultat = Controller.opretMaltBatch(
                "Irina", LocalDate.now(), mark);

        assertNotNull(resultat);
        assertEquals(1, resultat.getBatchId());
        assertEquals("Irina", resultat.getKornsort());
        assertSame(mark, resultat.getMark());
        assertSame(resultat, Controller.findMaltBatch(1));
    }



    // opretMedarbejder()

    @Test
    void opretMedarbejder_TC1() {
        Storage.ryd();

        Medarbejder resultat = Controller.opretMedarbejder("Anders");

        assertNotNull(resultat);
        assertEquals(1, resultat.getMedarbejderId());
        assertEquals("Anders", resultat.getNavn());
        assertSame(resultat, Controller.findMedarbejder(1));
    }

    @Test
    void opretMedarbejder_TC2() {
        Storage.ryd();
        Medarbejder m1 = Controller.opretMedarbejder("Anders");

        Medarbejder resultat = Controller.opretMedarbejder("Anders");

        assertNotNull(resultat);
        assertEquals(1, m1.getMedarbejderId());
        assertEquals(2, resultat.getMedarbejderId());
        assertEquals("Anders", resultat.getNavn());
        assertSame(resultat, Controller.findMedarbejder(2));
    }

    @Test
    void opretMedarbejder_TC3() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMedarbejder(null)
        );

        assertEquals("Ugyldigt navn angivet",
                exception.getMessage());
        assertNull(Controller.findMedarbejder(1));
    }

    @Test
    void opretMedarbejder_TC4() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMedarbejder("")
        );

        assertEquals("Ugyldigt navn angivet",
                exception.getMessage());
        assertNull(Controller.findMedarbejder(1));
    }

    @Test
    void opretMedarbejder_TC5() {
        Storage.ryd();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretMedarbejder("   ")
        );

        assertEquals("Ugyldigt navn angivet",
                exception.getMessage());
        assertNull(Controller.findMedarbejder(1));
    }

    @Test
    void opretMedarbejder_TC6() {
        Storage.ryd();

        Medarbejder resultat = Controller.opretMedarbejder("  Anders  ");

        assertNotNull(resultat);
        assertEquals(1, resultat.getMedarbejderId());
        assertEquals("Anders", resultat.getNavn());
        assertSame(resultat, Controller.findMedarbejder(1));
    }



    // registrerDestillering()

    @Test
    void registrerDestillering_TC1() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 60, "Tørv", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertEquals(1, resultat.getNewMakeNr());
        assertEquals(LocalDate.of(2026, 1, 1), resultat.getStartDato());
        assertEquals(LocalDate.of(2026, 1, 2), resultat.getSlutDato());
        assertEquals(100, resultat.getMængdeLiter());
        assertEquals(60, resultat.getAlkoholprocent());
        assertEquals("Tørv", resultat.getRygemateriale());
        assertNull(resultat.getKommentar());
        assertSame(maltBatch, resultat.getMaltBatch());
        assertSame(medarbejder, resultat.getMedarbejder());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC2() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 1, 2),
                        100, 60, "Tørv", null, null, medarbejder)
        );

        assertEquals("Der skal vælges en maltbatch",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC3() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 1, 2),
                        100, 60, "Tørv", null, maltBatch, null)
        );

        assertEquals("Der skal vælges en medarbejder",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC4() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        null,
                        LocalDate.of(2026, 1, 2),
                        100, 60, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Start- og slutdato skal udfyldes",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        null,
                        100, 60, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Start- og slutdato skal udfyldes",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2025, 12, 31),
                        100, 60, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Slutdato kan ikke ligge før startdato",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC7() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 1),
                100, 60, "Tørv", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertEquals(resultat.getStartDato(), resultat.getSlutDato());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC8() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 1, 2),
                        0, 60, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Mængden skal være større end 0 liter",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC9() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 1, 2),
                        -1, 60, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Mængden skal være større end 0 liter",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC10() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 1, 2),
                        100, -1, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Alkoholprocent skal være mellem 0 og 100",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC11() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerDestillering(
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2026, 1, 2),
                        100, 101, "Tørv", null, maltBatch, medarbejder)
        );

        assertEquals("Alkoholprocent skal være mellem 0 og 100",
                exception.getMessage());
        assertNull(Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC12() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 0, "Tørv", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertEquals(0, resultat.getAlkoholprocent());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC13() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 100, "Tørv", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertEquals(100, resultat.getAlkoholprocent());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC14() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 60, null, null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertNull(resultat.getRygemateriale());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC15() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 60, "", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertNull(resultat.getRygemateriale());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC16() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 60, "   ", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertNull(resultat.getRygemateriale());
        assertSame(resultat, Controller.findDestillering(1));
    }

    @Test
    void registrerDestillering_TC17() {
        Destillering resultat = Controller.registrerDestillering(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 2),
                100, 60, "Tørv", null, maltBatch, medarbejder);

        assertNotNull(resultat);
        assertEquals("Tørv", resultat.getRygemateriale());
        assertSame(resultat, Controller.findDestillering(1));
    }


    //registrerPåfyldning()

    @Test
    void registrerPåfyldning_TC1() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Påfyldning resultat = Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 100, 63, fad, d);

        assertNotNull(resultat);
        assertEquals(1, resultat.getPåfyldningId());
        assertSame(resultat, Controller.findPåfyldning(1));
        assertTrue(fad.getPåfyldninger().contains(resultat));
        assertEquals(100, fad.getIndholdLiter());
        assertEquals(300, Controller.beregnResterendeLiterDestillering(d));
    }

    @Test
    void registrerPåfyldning_TC2() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 100, 63, fad, d);

        Påfyldning resultat = Controller.registrerPåfyldning(
                LocalDate.of(2021, 3, 1), 30, 63, fad, d);

        assertNotNull(resultat);
        assertEquals(2, resultat.getPåfyldningId());
        assertSame(resultat, Controller.findPåfyldning(2));
        assertEquals(130, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC3() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Påfyldning resultat = Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 22), 100, 63, fad, d);

        assertNotNull(resultat);
        assertSame(resultat, Controller.findPåfyldning(1));
        assertEquals(100, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC4() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 100, 63, null, d)
        );

        assertEquals("Der skal vælges et fad",
                exception.getMessage());
        assertNull(Controller.findPåfyldning(1));
    }

    @Test
    void registrerPåfyldning_TC5() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 100, 63, fad, null)
        );

        assertEquals("Der skal vælges en destillering",
                exception.getMessage());
        assertNull(Controller.findPåfyldning(1));
        assertEquals(0, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC6() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 0, 63, fad, d)
        );

        assertEquals("Liter kan ikke være 0 eller under",
                exception.getMessage());
        assertNull(Controller.findPåfyldning(1));
        assertEquals(0, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC7() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        null, 100, 63, fad, d)
        );

        assertEquals("Vælg en dato for påfyldningen",
                exception.getMessage());
        assertNull(Controller.findPåfyldning(1));
        assertEquals(0, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC8() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 21), 100, 63, fad, d)
        );

        assertEquals("Angivet dato er før destilleringens slut dato",
                exception.getMessage());
        assertNull(Controller.findPåfyldning(1));
        assertEquals(0, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC9() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 140, 63, fad, d)
        );

        assertEquals("Fadet har kun plads til 130.0 liter",
                exception.getMessage());
        assertEquals(0, fad.getIndholdLiter());
        assertEquals(400, Controller.beregnResterendeLiterDestillering(d));
        assertNull(Controller.findPåfyldning(1));
    }

    @Test
    void registrerPåfyldning_TC10() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 100, 63, fad, d);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 40, 63, fad, d)
        );

        assertEquals("Fadet har kun plads til 30.0 liter",
                exception.getMessage());
        assertEquals(100, fad.getIndholdLiter());
        assertEquals(300, Controller.beregnResterendeLiterDestillering(d));
        assertNull(Controller.findPåfyldning(2));
    }

    @Test
    void registrerPåfyldning_TC11() {
        Fad fad = basisdataPåfyldning();

        Destillering d2 = Controller.registrerDestillering(
                LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 22),
                100, 68.5, "", "", maltBatch, medarbejder);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 120, 63, fad, d2)
        );

        assertEquals("NM 1 har kun 100.0 liter tilbage",
                exception.getMessage());
        assertEquals(0, fad.getIndholdLiter());
        assertEquals(100, Controller.beregnResterendeLiterDestillering(d2));
        assertNull(Controller.findPåfyldning(1));
    }

    @Test
    void registrerPåfyldning_TC12() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 100, -1, fad, d)
        );

        assertEquals("Alkoholprocent skal være mellem 0 og 100",
                exception.getMessage());
        assertEquals(0, fad.getIndholdLiter());
        assertNull(Controller.findPåfyldning(1));
    }

    @Test
    void registrerPåfyldning_TC13() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Påfyldning resultat = Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 100, 0, fad, d);

        assertNotNull(resultat);
        assertSame(resultat, Controller.findPåfyldning(1));
        assertEquals(100, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC14() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Påfyldning resultat = Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 100, 100, fad, d);

        assertNotNull(resultat);
        assertSame(resultat, Controller.findPåfyldning(1));
        assertEquals(100, fad.getIndholdLiter());
    }

    @Test
    void registrerPåfyldning_TC15() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        LocalDate.of(2021, 2, 28), 100, 101, fad, d)
        );

        assertEquals("Alkoholprocent skal være mellem 0 og 100",
                exception.getMessage());
        assertEquals(0, fad.getIndholdLiter());
        assertNull(Controller.findPåfyldning(1));
    }

    @Test
    void registrerPåfyldning_TC16() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 130, 63, fad, d);

        Blanding blanding = lavBlanding();
        Controller.tilføjFadTilBlanding(blanding, fad, 130);

        Påfyldning resultat = Controller.registrerPåfyldning(
                BLANDINGSDATO.plusDays(1), 100, 63, fad, d);

        assertNotNull(resultat);
        assertEquals(2, resultat.getPåfyldningId());
        assertSame(resultat, Controller.findPåfyldning(2));
        assertTrue(fad.getPåfyldninger().contains(resultat));
        assertEquals(100, Controller.beregnLiterTilbageFad(fad));
        assertEquals(170, Controller.beregnResterendeLiterDestillering(d));
    }

    @Test
    void registrerPåfyldning_TC17() {
        Fad fad = basisdataPåfyldning();
        Destillering d = lavDestillering();

        Controller.registrerPåfyldning(
                LocalDate.of(2021, 2, 28), 130, 63, fad, d);

        Blanding blanding = lavBlanding();
        Controller.tilføjFadTilBlanding(blanding, fad, 30);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.registrerPåfyldning(
                        BLANDINGSDATO.plusDays(1), 31, 63, fad, d)
        );

        assertEquals("Fadet har kun plads til 30.0 liter",
                exception.getMessage());
        assertEquals(100, Controller.beregnLiterTilbageFad(fad));
        assertEquals(270, Controller.beregnResterendeLiterDestillering(d));
        assertNull(Controller.findPåfyldning(2));
    }


    //opretLager()

    @Test
    void opretLager_TC1() {
        Lager resultat = Controller.opretLager("Sall");

        assertNotNull(resultat);
        assertEquals(1, resultat.getLagerId());
        assertEquals("Sall", resultat.getAdresse());
        assertEquals(0, resultat.getAntalPladser());
        assertSame(resultat, Controller.findLager(1));
    }

    @Test
    void opretLager_TC2() {
        Lager l1 = Controller.opretLager("Sall");
        Lager l2 = Controller.opretLager("Sall");

        assertNotNull(l2);
        assertEquals(1, l1.getLagerId());
        assertEquals(2, l2.getLagerId());
        assertEquals("Sall", l2.getAdresse());
        assertNotSame(l1, l2);
        assertSame(l1, Controller.findLager(1));
        assertSame(l2, Controller.findLager(2));
    }

    @Test
    void opretLager_TC3() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretLager(null)
        );

        assertEquals("Angiv lagerets adresse",
                exception.getMessage());
        assertNull(Controller.findLager(1));
    }

    @Test
    void opretLager_TC4() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretLager("")
        );

        assertEquals("Angiv lagerets adresse",
                exception.getMessage());
        assertNull(Controller.findLager(1));
    }

    @Test
    void opretLager_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretLager("   ")
        );

        assertEquals("Angiv lagerets adresse",
                exception.getMessage());
        assertNull(Controller.findLager(1));
    }

    @Test
    void opretLager_TC6() {
        Lager resultat = Controller.opretLager("  Sall  ");

        assertNotNull(resultat);
        assertEquals(1, resultat.getLagerId());
        assertEquals("Sall", resultat.getAdresse());
        assertSame(resultat, Controller.findLager(1));
    }


    //opretReol()

    @Test
    void opretReol_TC1() {
        Lager lager = Controller.opretLager("Sall");

        Controller.opretReol(lager, 1, 3, 4);

        assertEquals(12, lager.getAntalPladser());
        assertEquals(12, Controller.findLedigePladser(lager).size());
    }

    @Test
    void opretReol_TC2() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretReol(null, 1, 3, 4)
        );

        assertEquals("Der skal vælges et lager",
                exception.getMessage());
    }

    @Test
    void opretReol_TC3() {
        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 1, 3, 4);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretReol(lager, 1, 2, 2)
        );

        assertEquals("Reol 1 findes allerede",
                exception.getMessage());
        assertEquals(12, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC4() {
        Lager lager = Controller.opretLager("Sall");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretReol(lager, 1, 0, 4)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC5(){
        Lager lager = Controller.opretLager("Sall");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretReol(lager, 1, 3, 0)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC6() {
        Lager lager = Controller.opretLager("Sall");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretReol(lager, 0, 1, 1)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC7() {
        Lager lager = Controller.opretLager("Sall");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretReol(lager, -1, 1, 1)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }


    //placerFad()

    @Test
    void placerFad_TC1() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);

        Controller.placerFad(f1, lager, 2, 3, 1);


        assertSame(lager, f1.getLager());
        assertSame(f1, lager.findLagerplacering(2, 3, 1).getFad());
        assertFalse(lager.findLagerplacering(2, 3, 1).erLedig());
    }

    @Test
    void placerFad_TC2() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(f1, lager, 9, 3, 1)
        );

        assertEquals("Reol 9, hylde 3, plads 1 findes ikke",
                exception.getMessage());
        assertNull(f1.getLagerplacering());
    }

    @Test
    void placerFad_TC3() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(f1, null, 2, 3, 1)
        );

        assertEquals("Der skal vælges et lager",
                exception.getMessage());
        assertNull(f1.getLagerplacering());
    }

    @Test
    void placerFad_TC4() {
        Lager lager = basisdataPlacerFad();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(null, lager, 2, 3, 1)
        );

        assertEquals("Der skal vælges et fad",
                exception.getMessage());
        assertTrue(lager.findLagerplacering(2, 3, 1).erLedig());
    }

    @Test
    void placerFad_TC5() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(f1, lager, 2, 9, 1)
        );

        assertEquals("Reol 2, hylde 9, plads 1 findes ikke",
                exception.getMessage());
        assertNull(f1.getLagerplacering());
    }

    @Test
    void placerFad_TC6() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(f1, lager, 2, 3, 9)
        );

        assertEquals("Reol 2, hylde 3, plads 9 findes ikke",
                exception.getMessage());
        assertNull(f1.getLagerplacering());
    }

    @Test
    void placerFad_TC7() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);
        Fad f2 = Controller.findFad(2);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(f1, lager, 2, 3, 2)
        );

        assertEquals("Pladsen er allerede optaget",
                exception.getMessage());
        assertSame(f2, lager.findLagerplacering(2, 3, 2).getFad());
        assertNull(f1.getLagerplacering());
    }

    @Test
    void placerFad_TC8() {
        Lager lager = basisdataPlacerFad();
        Fad f2 = Controller.findFad(2);

        Controller.placerFad(f2, lager, 2, 3, 1);

        assertTrue(lager.findLagerplacering(2, 3, 2).erLedig());
        assertFalse(lager.findLagerplacering(2, 3, 1).erLedig());
        assertSame(f2, lager.findLagerplacering(2, 3, 1).getFad());
        assertSame(lager.findLagerplacering(2, 3, 1),
                f2.getLagerplacering());
    }

    @Test
    void placerFad_TC9() {
        Lager lager = basisdataPlacerFad();
        Fad f1 = Controller.findFad(1);

        Controller.placerFad(f1, lager, 2, 3, 1);

        Lagerplacering gammelPlacering = f1.getLagerplacering();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.placerFad(f1, lager, 2, 3, 1)
        );

        assertEquals("Pladsen er allerede optaget",
                exception.getMessage());
        assertSame(gammelPlacering, f1.getLagerplacering());
        assertSame(f1, gammelPlacering.getFad());
        assertFalse(gammelPlacering.erLedig());
    }


    //findLedigePladser()

    @Test
    void findLedigePladser_TC1() {
        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 1, 1, 4);
        Fad fad = Controller.opretFad(130, "A", "Sherry");
        Controller.placerFad(fad, lager, 1, 1, 2);

        ArrayList<Lagerplacering> resultat = Controller.findLedigePladser(lager);

        assertEquals(3, resultat.size());
        assertFalse(resultat.contains(lager.findLagerplacering(1, 1, 2)));
    }

    @Test
    void findLedigePladser_TC2() {
        Lager lager = Controller.opretLager("Sall");

        ArrayList<Lagerplacering> resultat = Controller.findLedigePladser(lager);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findLedigePladser_TC3() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.findLedigePladser(null)
        );

        assertEquals("Ugyldigt lager",
                exception.getMessage());
    }

    //findOptagnePladser()

    @Test
    void findOptagnePladser_TC1() {
        Storage.ryd();
        ArrayList<Lagerplacering> resultat = Controller.findOptagnePladser();

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findOptagnePladser_TC2() {
        Fad f3 = Controller.findFad(1);

        ArrayList<Lagerplacering> resultat =
                Controller.findOptagnePladser();

        assertNull(f3.getLagerplacering());
        assertTrue(resultat.isEmpty());
    }

    @Test
    void findOptagnePladser_TC3() {
        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 1, 1, 2);

        Fad f1 = Controller.findFad(1);
        Fad f2 = Controller.opretFad(200, "L", "Vin");
        Fad f3 = Controller.opretFad(200, "L", "Vin");

        Controller.placerFad(f1, lager, 1, 1, 1);
        Controller.placerFad(f2, lager, 1, 1, 2);

        Lagerplacering p1 = lager.findLagerplacering(1, 1, 1);
        Lagerplacering p2 = lager.findLagerplacering(1, 1, 2);

        ArrayList<Lagerplacering> resultat =
                Controller.findOptagnePladser();

        assertEquals(2, resultat.size());
        assertSame(p1, resultat.get(0));
        assertSame(p2, resultat.get(1));
        assertNull(f3.getLagerplacering());
    }

    @Test
    void findOptagnePladser_TC4() {
        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 1, 1, 2);

        Fad f1 = Controller.findFad(1);
        Controller.opretFad(200, "L", "Vin");
        Controller.opretFad(200, "L", "Vin");

        Controller.placerFad(f1, lager, 1, 1, 1);

        Lagerplacering p1 = lager.findLagerplacering(1, 1, 1);
        Lagerplacering p2 = lager.findLagerplacering(1, 1, 2);

        Controller.placerFad(f1, lager, 1, 1, 2);

        ArrayList<Lagerplacering> resultat =
                Controller.findOptagnePladser();

        assertEquals(1, resultat.size());
        assertSame(p2, resultat.get(0));
        assertFalse(resultat.contains(p1));
        assertTrue(p1.erLedig());
        assertFalse(p2.erLedig());
    }

    //erTom()

    @Test
    void erTom_TC1() {
        Storage.ryd();
        boolean resultat = Controller.erTom();

        assertTrue(resultat);
    }

    @Test
    void erTom_TC2() {
        Storage.ryd();
        Controller.opretMark("stadgård");

        boolean resultat = Controller.erTom();

        assertFalse(resultat);
    }

    @Test
    void erTom_TC3(){
        Storage.ryd();
        Controller.opretFad(200, "L", "Vin");
         boolean resultat = Controller.erTom();

         assertFalse(resultat);
    }

    @Test
    void erTom_TC4(){
        Storage.ryd();

        Controller.opretLager("Sall");
        boolean resultat = Controller.erTom();

        assertFalse(resultat);
    }

    @Test
    void erTom_TC5(){
        Storage.ryd();
        Controller.opretMedarbejder("Snævar");
        boolean resultat = Controller.erTom();

        assertTrue(resultat);
    }

    //findFadeEfterTidligereIndhold()

    @Test
    void findFadeEfterTidligereIndhold_TC1() {
        Fad sherry = Controller.opretFad(130, "A", "Sherry");

        ArrayList<Fad> resultat = Controller.findFadeEfterTidligereIndhold("SHERRY");

        assertTrue(resultat.contains(sherry));
    }

    @Test
    void findFadeEfterTidligereIndhold_TC2() {
        Fad exSherry = Controller.opretFad(130, "A", "Ex-sherry");
        Fad bourbon = Controller.opretFad(130, "B", "Bourbon");

        ArrayList<Fad> resultat = Controller.findFadeEfterTidligereIndhold("sherry");

        assertTrue(resultat.contains(exSherry));
        assertFalse(resultat.contains(bourbon));
    }

    @Test
    void findFadeEfterTidligereIndhold_TC3() {
        Controller.opretFad(130, "A", "Sherry");

        ArrayList<Fad> resultat = Controller.findFadeEfterTidligereIndhold("rødvin");

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findFadeEfterTidligereIndhold_TC4() {
        Controller.opretFad(130, "A", null);
        Fad sherry = Controller.opretFad(130, "B", "Sherry");

        ArrayList<Fad> resultat = Controller.findFadeEfterTidligereIndhold("sherry");

        assertEquals(1, resultat.size());
        assertTrue(resultat.contains(sherry));
    }

    @Test
    void findFadeEfterTidligereIndhold_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.findFadeEfterTidligereIndhold("")
        );

        assertEquals("Ugyldigt søgeord indtastet",
                exception.getMessage());
    }

    @Test
    void findFadeEfterTidligereIndhold_TC6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.findFadeEfterTidligereIndhold(null)
        );

        assertEquals("Ugyldigt søgeord indtastet",
                exception.getMessage());
    }

    //findFadeKlarTilTapning()

    @Test
    void findFadeKlarTilTapning_TC1() {
        Storage.ryd();

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findFadeKlarTilTapning_TC2() {
        Fad f1 = Controller.findFad(1);

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertTrue(resultat.isEmpty());
        assertFalse(resultat.contains(f1));
    }

    @Test
    void findFadeKlarTilTapning_TC3() {
        LocalDate dato = LocalDate.now();
        Destillering d = lavDestillering();
        Fad f2 = Controller.findFad(1);

        påfyldFadMedDato(f2, d, dato.minusYears(3).plusDays(1));

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertTrue(resultat.isEmpty());
        assertFalse(resultat.contains(f2));
    }

    @Test
    void findFadeKlarTilTapning_TC4() {
        LocalDate dato = LocalDate.now();
        Destillering d = lavDestillering();
        Fad f3 = Controller.findFad(1);

        påfyldFadMedDato(f3, d, dato.minusYears(3));

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertEquals(1, resultat.size());
        assertSame(f3, resultat.get(0));
    }

    @Test
    void findFadeKlarTilTapning_TC5() {
        LocalDate dato = LocalDate.now();
        Destillering d = lavDestillering();
        Fad f4 = Controller.findFad(1);

        påfyldFadMedDato(f4, d, dato.minusYears(3).minusDays(1));

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertEquals(1, resultat.size());
        assertSame(f4, resultat.get(0));
    }

    @Test
    void findFadeKlarTilTapning_TC6() {
        LocalDate dato = LocalDate.now();
        Destillering d = lavDestillering();
        Fad f5 = Controller.findFad(1);

        påfyldFadMedDato(f5, d, dato.minusYears(4));
        påfyldFadMedDato(f5, d, dato.minusYears(1));

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertTrue(resultat.isEmpty());
        assertFalse(resultat.contains(f5));
    }

    @Test
    void findFadeKlarTilTapning_TC7() {
        LocalDate dato = LocalDate.now();
        Destillering d = lavDestillering();

        Fad f1 = Controller.findFad(1);
        Fad f2 = Controller.opretFad(200, "L", "Vin");
        Fad f3 = Controller.opretFad(200, "L", "Vin");
        Fad f4 = Controller.opretFad(200, "L", "Vin");
        Fad f5 = Controller.opretFad(200, "L", "Vin");

        påfyldFadMedDato(f2, d, dato.minusYears(3).plusDays(1));
        påfyldFadMedDato(f3, d, dato.minusYears(3));
        påfyldFadMedDato(f4, d, dato.minusYears(3).minusDays(1));
        påfyldFadMedDato(f5, d, dato.minusYears(4));
        påfyldFadMedDato(f5, d, dato.minusYears(1));

        ArrayList<Fad> resultat = Controller.findFadeKlarTilTapning();

        assertEquals(2, resultat.size());
        assertTrue(resultat.contains(f3));
        assertTrue(resultat.contains(f4));
        assertFalse(resultat.contains(f1));
        assertFalse(resultat.contains(f2));
        assertFalse(resultat.contains(f5));
    }

    @Test
    void findFadeKlarTilTapning_TC8() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findFadeKlarTilTapning_TC9() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 60);

        ArrayList<Fad> resultat =
                Controller.findFadeKlarTilTapning();

        assertEquals(1, resultat.size());
        assertSame(fad, resultat.get(0));
    }



    //opretBlanding()

    @Test
    void opretBlanding_TC1() {
        Blanding resultat = Controller.opretBlanding(
                BLANDINGSDATO, "A", 46, 20, "Dal", "Lækker");

        assertNotNull(resultat);
        assertEquals(1, resultat.getBlandingId());
        assertEquals(BLANDINGSDATO, resultat.getDato());
        assertEquals("A", resultat.getNavn());
        assertEquals(46, resultat.getAlkoholprocent());
        assertEquals(20, resultat.getVandLiter());
        assertEquals("Dal", resultat.getVandKilde());
        assertEquals("Lækker", resultat.getBeskrivelse());
        assertSame(resultat, Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC2() {
        Blanding b1 = Controller.opretBlanding(
                BLANDINGSDATO, "A", 52.2, 0, null, "");

        Blanding b2 = Controller.opretBlanding(
                BLANDINGSDATO, "A", 52.2, 0, null, "");

        assertEquals(1, b1.getBlandingId());
        assertEquals(2, b2.getBlandingId());
        assertNotSame(b1, b2);
        assertSame(b1, Controller.findBlanding(1));
        assertSame(b2, Controller.findBlanding(2));
    }

    @Test
    void opretBlanding_TC3() {
        Blanding resultat = Controller.opretBlanding(
                BLANDINGSDATO, "A", 52.2, 0, "Dal", "");

        assertNotNull(resultat);
        assertEquals(0, resultat.getVandLiter());
        assertNull(resultat.getVandKilde());
        assertSame(resultat, Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC4() {
        Blanding resultat = Controller.opretBlanding(
                BLANDINGSDATO, "A", 40, 0, null, "");

        assertNotNull(resultat);
        assertEquals(40, resultat.getAlkoholprocent());
        assertSame(resultat, Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretBlanding(
                        null, "A", 52.2, 0, null, "")
        );

        assertEquals("Vælg en dato for blandingen",
                exception.getMessage());
        assertNull(Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretBlanding(
                        BLANDINGSDATO, " ", 52.2, 0, null, "")
        );

        assertEquals("Blandingen skal have et navn",
                exception.getMessage());
        assertNull(Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC7() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretBlanding(
                        BLANDINGSDATO, "A", 39.9, 0, null, "")
        );

        assertEquals("Whisky skal have en alkoholprocent mellem 40 og 100",
                exception.getMessage());
        assertNull(Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC8() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretBlanding(
                        BLANDINGSDATO, "A", 52.2, -1, null, "")
        );

        assertEquals("Mængden af vand kan ikke være negativ",
                exception.getMessage());
        assertNull(Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC9() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretBlanding(
                        BLANDINGSDATO, "A", 52.2, 5, " ", "")
        );

        assertEquals("Angiv hvor vandet kommer fra",
                exception.getMessage());
        assertNull(Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC10() {
        Blanding resultat = Controller.opretBlanding(
                BLANDINGSDATO, "A", 100, 0, null, "");

        assertNotNull(resultat);
        assertEquals(100, resultat.getAlkoholprocent());
        assertSame(resultat, Controller.findBlanding(1));
    }

    @Test
    void opretBlanding_TC11() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretBlanding(
                        BLANDINGSDATO, "A", 101, 0, null, "")
        );

        assertEquals("Whisky skal have en alkoholprocent mellem 40 og 100",
                exception.getMessage());
        assertNull(Controller.findBlanding(1));
    }


    //tilføjFadTilBlanding()

    @Test
    void tilføjFadTilBlanding_TC1() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        assertTrue(blanding.getFadList().contains(fad));
        assertEquals(100, blanding.getLiterFraFad(fad));
        assertEquals("Single cask, cask strength", blanding.getType());
    }

    @Test
    void tilføjFadTilBlanding_TC2() {
        Destillering d = lavDestillering();
        Fad fad1 = lavKlartFad(d, 100);
        Fad fad2 = lavKlartFad(d, 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 46, 20, "Dal", "");

        Controller.tilføjFadTilBlanding(blanding, fad1, 100);
        Controller.tilføjFadTilBlanding(blanding, fad2, 50);

        assertEquals(150, blanding.getLiter());
        assertEquals(170, blanding.getTotalLiter());
        assertEquals("Single malt", blanding.getType());
    }

    @Test
    void tilføjFadTilBlanding_TC3() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding b1 = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Blanding b2 = Controller.opretBlanding(BLANDINGSDATO, "B", 52.2, 0, null, "");

        Controller.tilføjFadTilBlanding(b1, fad, 30);
        Controller.tilføjFadTilBlanding(b2, fad, 20);

        assertEquals(50, Controller.beregnUdtagetLiterFadTilBlanding(fad));
    }

    @Test
    void tilføjFadTilBlanding_TC4() {
        Fad fad = Controller.opretFad(130, "Casknolia", "Sherry");
        Controller.registrerPåfyldning(LocalDate.of(2023, 11, 1), 100, 63, fad, lavDestillering());
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        assertTrue(blanding.getFadList().contains(fad));
    }

    @Test
    void tilføjFadTilBlanding_TC5() {
        Fad fad = lavKlartFad(lavDestillering(), 100);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(null, fad, 10)
        );

        assertEquals("Der skal vælges en blanding",
                exception.getMessage());
    }

    @Test
    void tilføjFadTilBlanding_TC6() {
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, null, 10)
        );

        assertEquals("Der skal vælges et fad",
                exception.getMessage());
    }

    @Test
    void tilføjFadTilBlanding_TC7() {
        Fad fad = Controller.findFad(1);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 50, 52.2, "Dal", "Super lækkert");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, fad, 10)
        );

        assertEquals("Der er ingen påfyldninger på det valgte fad",
                exception.getMessage());
        assertTrue(blanding.getFadList().isEmpty());
    }

    @Test
    void tilføjFadTilBlanding_TC8() {
        Fad fad = Controller.opretFad(130, "Casknolia", "Sherry");
        Controller.registrerPåfyldning(LocalDate.of(2023, 11, 2), 100, 63, fad, lavDestillering());
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, fad, 100)
        );

        assertEquals("Fad nr. " + fad.getFadId() + " har ikke lagret i mindst 3 år",
                exception.getMessage());
        assertTrue(blanding.getFadList().isEmpty());
    }

    @Test
    void tilføjFadTilBlanding_TC9() {
        Destillering d = lavDestillering();
        Fad fad = Controller.opretFad(130, "Casknolia", "Sherry");
        // gammel
        Controller.registrerPåfyldning(LocalDate.of(2021, 3, 1), 50, 63, fad, d);
        // ny
        Controller.registrerPåfyldning(LocalDate.of(2025, 6, 1), 50, 63, fad, d);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, fad, 50)
        );

        assertEquals("Fad nr. " + fad.getFadId() + " har ikke lagret i mindst 3 år",
                exception.getMessage());
    }

    @Test
    void tilføjFadTilBlanding_TC10() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 50);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, fad, 10)
        );

        assertEquals("Fadet er allerede med i blandingen",
                exception.getMessage());
        assertEquals(50, blanding.getLiterFraFad(fad));
    }

    @Test
    void tilføjFadTilBlanding_TC11() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, fad, 0)
        );

        assertEquals("Liter kan ikke være 0 eller under",
                exception.getMessage());
    }

    @Test
    void tilføjFadTilBlanding_TC12() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding b1 = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Blanding b2 = Controller.opretBlanding(BLANDINGSDATO, "B", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(b1, fad, 50);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(b2, fad, 60)
        );

        assertEquals("Fad nr. " + fad.getFadId() + " har kun 50.0 liter tilbage",
                exception.getMessage());
        assertEquals(50, Controller.beregnUdtagetLiterFadTilBlanding(fad));
    }

    @Test
    void tilføjFadTilBlanding_TC13() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = lavBlanding();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.tilføjFadTilBlanding(blanding, fad, -1));

        assertEquals("Liter kan ikke være 0 eller under",
                exception.getMessage());
        assertTrue(blanding.getFadList().isEmpty());
    }


    //opretWhisky()

    @Test
    void opretWhisky_TC1() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        ArrayList<Whisky> resultat = Controller.opretWhisky(blanding, BLANDINGSDATO, 3, 0.7);

        assertEquals(3, resultat.size());
        assertEquals(3, Controller.findWhiskyerIBlanding(blanding).size());
        assertSame(blanding, resultat.get(0).getBlanding());
        assertSame(resultat.get(0), Controller.findWhisky(1));
    }

    @Test
    void opretWhisky_TC2() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);
        Controller.opretWhisky(blanding, BLANDINGSDATO, 2, 0.7);

        ArrayList<Whisky> resultat = Controller.opretWhisky(blanding, BLANDINGSDATO, 3, 0.7);

        assertEquals(3, resultat.get(0).getFlaskeNr());
        assertEquals(5, resultat.get(2).getFlaskeNr());
    }

    @Test
    void opretWhisky_TC3() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding b1 = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Blanding b2 = Controller.opretBlanding(BLANDINGSDATO, "B", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(b1, fad, 50);
        Controller.tilføjFadTilBlanding(b2, fad, 50);
        Controller.opretWhisky(b1, BLANDINGSDATO, 2, 0.7);

        ArrayList<Whisky> resultat = Controller.opretWhisky(b2, BLANDINGSDATO, 1, 0.7);

        assertEquals(3, resultat.get(0).getWhiskyId());
        assertEquals(1, resultat.get(0).getFlaskeNr());
    }

    @Test
    void opretWhisky_TC4() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(null, BLANDINGSDATO, 1, 0.7)
        );

        assertEquals("Der skal vælges en blanding",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC5() {
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(blanding, BLANDINGSDATO, 1, 0.7)
        );

        assertEquals("Der er ingen fad i blandingen",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC6() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(blanding, null, 1, 0.7)
        );

        assertEquals("Vælg en dato for tapningen",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC7() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(blanding, BLANDINGSDATO.minusDays(1), 1, 0.7)
        );

        assertEquals("Tapningen kan ikke ligge før blandingens dato",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC8() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(blanding, BLANDINGSDATO, 0, 0.7)
        );

        assertEquals("Antal flasker og flaskestørrelse skal være større end 0",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC9() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 10);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(blanding, BLANDINGSDATO, 11, 1.0)
        );

        assertEquals("Blandingen har kun 10.0 liter tilbage, men 11 flasker kræver 11.0 liter",
                exception.getMessage());
        assertTrue(Controller.findWhiskyerIBlanding(blanding).isEmpty());
    }

    @Test
    void opretWhisky_TC10() {
        Blanding blanding = lavKlarBlanding();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(
                        blanding, BLANDINGSDATO, -1, 0.7));

        assertEquals("Antal flasker og flaskestørrelse skal være større end 0",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC11() {
        Blanding blanding = lavKlarBlanding();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(
                        blanding, BLANDINGSDATO, 1, 0));

        assertEquals("Antal flasker og flaskestørrelse skal være større end 0",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC12() {
        Blanding blanding = lavKlarBlanding();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.opretWhisky(
                        blanding, BLANDINGSDATO, 1, -1));

        assertEquals("Antal flasker og flaskestørrelse skal være større end 0",
                exception.getMessage());
    }

    @Test
    void opretWhisky_TC13() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 10);

        ArrayList<Whisky> resultat = Controller.opretWhisky(
                blanding, BLANDINGSDATO, 10, 1.0);

        assertEquals(10, resultat.size());
        assertEquals(0.0,
                Controller.beregnLiterTilbageBlanding(blanding));
    }

    //visWhiskyHistorik()

    @Test
    void visWhiskyHistorik_TC1() {
        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 3, 2, 1);
        Fad fad = Controller.opretFad(130, "Casknolia", "Sherry");
        Controller.placerFad(fad, lager, 3, 2, 1);
        Destillering d = lavDestillering();
        Controller.registrerPåfyldning(LocalDate.of(2021, 2, 28), 100, 63, fad, d);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "Første udgivelse", 52.2,
                20, "Begravet dal under destilleriet", "Første whisky fra Sall");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);
        Controller.opretWhisky(blanding, BLANDINGSDATO, 5, 0.7);

        String resultat = Controller.visWhiskyHistorik(1);

        assertTrue(resultat.contains("Første udgivelse (52.2%)"));
        assertTrue(resultat.contains("Flaske 1 af 5, 0.7 liter, tappet 2026-11-01"));
        assertTrue(resultat.contains("Beskrivelse: Første whisky fra Sall"));
        assertTrue(resultat.contains("Blanding: 2026-11-01, 100.0 liter fra fade"));
        assertTrue(resultat.contains("Fortyndet med 20.0 liter vand fra Begravet dal under destilleriet"));
        assertTrue(resultat.contains("Type: Single cask (fra 1 fad)"));
        assertTrue(resultat.contains("100.0 liter fra fad #" + fad.getFadId() + ", tidligere Sherry, fra Casknolia"));
        assertTrue(resultat.contains("Placering: Lager 1 (Sall), reol 3, hylde 2, plads 1"));
        assertTrue(resultat.contains("100.0 liter påfyldt 2021-02-28 fra NM 1"));
        assertTrue(resultat.contains("Destilleret af Snævar af Evergreen fra marken Stadsgård"));
    }

    @Test
    void visWhiskyHistorik_TC2() {
        Destillering røget = Controller.registrerDestillering(LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 22), 400, 68.5, "Tørv", "", maltBatch, medarbejder);
        Fad fad = lavKlartFad(røget, 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);
        Controller.opretWhisky(blanding, BLANDINGSDATO, 1, 0.7);

        String resultat = Controller.visWhiskyHistorik(1);

        assertTrue(resultat.contains("Ikke fortyndet (cask strength)"));
        assertTrue(resultat.contains("Type: Single cask, cask strength (fra 1 fad)"));
        assertTrue(resultat.contains("Røget med Tørv"));
    }

    @Test
    void visWhiskyHistorik_TC3() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = Controller.opretBlanding(BLANDINGSDATO, "A", 52.2, 0, null, "");
        Controller.tilføjFadTilBlanding(blanding, fad, 100);
        Controller.opretWhisky(blanding, BLANDINGSDATO, 1, 0.7);

        String resultat = Controller.visWhiskyHistorik(1);

        assertTrue(resultat.contains("Placering: Fadet er ikke placeret"));
    }

    @Test
    void visWhiskyHistorik_TC4() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.visWhiskyHistorik(999)
        );

        assertEquals("Whisky nr. 999 findes ikke",
                exception.getMessage());
    }

    @Test
    void visWhiskyHistorik_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.visWhiskyHistorik(-1)
        );

        assertEquals("Whisky nr. -1 findes ikke",
                exception.getMessage());
    }

    @Test
    void visWhiskyHistorik_TC6() {
        Destillering d = lavDestillering();
        Fad fad = lavKlartFad(d, 100);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        Whisky whisky = Controller.opretWhisky(
                blanding, BLANDINGSDATO, 1, 0.7).get(0);

        Controller.registrerPåfyldning(
                BLANDINGSDATO.plusDays(1), 100, 63, fad, d);

        String resultat = Controller.visWhiskyHistorik(
                whisky.getWhiskyId());

        assertTrue(resultat.contains("2021-03-01"));
        assertFalse(resultat.contains("2026-11-02"));
    }

    //findMark()
    @Test
    void findMark_TC1(){
        Mark resultat = Controller.findMark(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getMarkId());
        assertEquals("Stadsgård", resultat.getNavn());
        assertSame(mark, resultat);
    }
    @Test
    void findMark_TC2() {
        Mark resultat = Controller.findMark(99);

        assertNull(resultat);
    }

    @Test
    void findMark_TC3() {
        Mark resultat = Controller.findMark(-1);

        assertNull(resultat);
    }

    //findFad()
    @Test
    void findFad_TC1(){
        Fad resultat = Controller.findFad(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getFadId());
        assertEquals(200, resultat.getStørrelse());
        assertEquals("L", resultat.getLeverandør());
        assertEquals("Vin", resultat.getTidligereIndhold());
    }

    @Test
    void findFad_TC2(){
        Fad resultat = Controller.findFad(99);

        assertNull(resultat);
    }

    @Test
    void findFad_TC3(){
        Fad resultat = Controller.findFad(-1);

        assertNull(resultat);
    }

    // findMaltBatch
    @Test
    void findMaltBatch_TC1(){
        MaltBatch resultat = Controller.findMaltBatch(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getBatchId());
        assertEquals("Evergreen", resultat.getKornsort());
        assertEquals(LocalDate.of(2020,8,15), resultat.getHøstDato());
        assertSame(mark,resultat.getMark());
        assertSame(maltBatch, resultat);

    }

    @Test
    void findMaltBatch_TC2(){
        MaltBatch resultat = Controller.findMaltBatch(99);

        assertNull(resultat);
    }


    @Test
    void findMaltBatch_TC3(){
        MaltBatch resultat = Controller.findMaltBatch(-1);

        assertNull(resultat);

    }

    //findMedarbejder
    @Test
    void findMedarbejder_TC1(){
        Medarbejder resultat = Controller.findMedarbejder(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getMedarbejderId());
        assertEquals("Snævar", resultat.getNavn());
        assertSame(medarbejder, resultat);
    }

    @Test
    void findMedarbejder_TC2(){
        Medarbejder resultat = Controller.findMedarbejder(99);

        assertNull(resultat);

    }

    @Test
    void findMedarbejder_TC3(){
        Medarbejder resultat = Controller.findMedarbejder(-1);

        assertNull(resultat);

    }

    //findDestillering
    @Test
    void findDestillering_TC1(){
        Destillering d = lavDestillering();
        Destillering resultat = Controller.findDestillering(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getNewMakeNr());
        assertEquals(LocalDate.of(2021, 2, 20), resultat.getStartDato());
        assertEquals(LocalDate.of(2021, 2, 22), resultat.getSlutDato());
        assertEquals(400, resultat.getMængdeLiter());
        assertEquals(68.5, resultat.getAlkoholprocent());
        assertNull(resultat.getRygemateriale());
        assertEquals("", resultat.getKommentar());
        assertSame(maltBatch, resultat.getMaltBatch());
        assertSame(medarbejder, resultat.getMedarbejder());
        assertSame(d, resultat);
    }

    @Test
    void findDestillering_TC2(){
        lavDestillering();
        Destillering resultat = Controller.findDestillering(99);

        assertNull(resultat);
    }

    @Test
    void findDestillering_TC3(){
        lavDestillering();
        Destillering resultat = Controller.findDestillering(-1);

        assertNull(resultat);
    }

    //findWhisky
    @Test
    void findWhisky_TC1(){
        Whisky whisky = lavWhisky();
        Whisky resultat = Controller.findWhisky(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getWhiskyId());
        assertEquals(1, resultat.getFlaskeNr());
        assertEquals(BLANDINGSDATO, resultat.getTappeDato());
        assertEquals(0.7, resultat.getLiter());
        assertSame(whisky.getBlanding(), resultat.getBlanding());
        assertSame(whisky, resultat);
    }

    @Test
    void findWhisky_TC2(){
        lavWhisky();
        Whisky resultat = Controller.findWhisky(99);

        assertNull(resultat);
    }

    @Test
    void findWhisky_TC3(){
        Storage.ryd();
        Whisky resultat = Controller.findWhisky(-1);

        assertNull(resultat);
    }

    //findPåfyldning
    @Test
    void findPåfyldning_TC1(){
        Påfyldning påfyldning = lavPåfyldning();
        Påfyldning resultat = Controller.findPåfyldning(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getPåfyldningId());
        assertEquals(LocalDate.of(2021,2,28), resultat.getDato());
        assertEquals(100, resultat.getLiter());
        assertEquals(63, resultat.getAlkoholprocent());
        assertSame(påfyldning.getDestillering(), resultat.getDestillering());
        assertSame(påfyldning, resultat);
    }

    @Test
    void findPåfyldning_TC2(){
        lavPåfyldning();

        Påfyldning resultat = Controller.findPåfyldning(99);

        assertNull(resultat);
    }

    @Test
    void findPåfyldning_TC3(){
        Storage.ryd();

        Påfyldning resultat = Controller.findPåfyldning(-1);

        assertNull(resultat);
    }


    //  findLager()
    @Test
    void findLager_TC1(){
        Lager lager = Controller.opretLager("Sall");

        Lager resultat = Controller.findLager(1);

        assertNotNull(resultat);
        assertEquals(1,resultat.getLagerId());
        assertEquals("Sall", resultat.getAdresse());
        assertSame(lager, resultat);
    }

    @Test
    void findLager_TC2(){
        Controller.opretLager("Sall");

        Lager resultat = Controller.findLager(99);

        assertNull(resultat);
    }

    @Test
    void findLager_TC3(){
        Storage.ryd();

        Lager resultat = Controller.findLager(-1);

        assertNull(resultat);
    }


    //findBlanding()
    @Test
    void findBlanding_TC1() {
        Blanding blanding = lavBlanding();

        Blanding resultat = Controller.findBlanding(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getBlandingId());
        assertEquals(BLANDINGSDATO, resultat.getDato());
        assertEquals("A", resultat.getNavn());
        assertEquals(52.2, resultat.getAlkoholprocent());
        assertEquals(0, resultat.getVandLiter());
        assertNull(resultat.getVandKilde());
        assertEquals("", resultat.getBeskrivelse());
        assertSame(blanding, resultat);
    }

    @Test
    void findBlanding_TC2() {
        lavBlanding();

        Blanding resultat = Controller.findBlanding(99);

        assertNull(resultat);
    }

    @Test
    void findBlanding_TC3() {
        lavBlanding();

        Blanding resultat = Controller.findBlanding(-1);

        assertNull(resultat);
    }



    //findWhiskyerIBlanding()

    @Test
    void findWhiskyerIBlanding_TC1() {
        basisdataFindWhiskyerIBlanding();

        Blanding b1 = Controller.findBlanding(1);

        ArrayList<Whisky> resultat =
                Controller.findWhiskyerIBlanding(b1);

        assertEquals(2, resultat.size());
        assertTrue(resultat.contains(Controller.findWhisky(1)));
        assertTrue(resultat.contains(Controller.findWhisky(2)));
        assertFalse(resultat.contains(Controller.findWhisky(3)));
    }

    @Test
    void findWhiskyerIBlanding_TC2() {
        basisdataFindWhiskyerIBlanding();

        Blanding b2 = Controller.findBlanding(2);

        ArrayList<Whisky> resultat =
                Controller.findWhiskyerIBlanding(b2);

        assertEquals(1, resultat.size());
        assertSame(Controller.findWhisky(3), resultat.get(0));
    }

    @Test
    void findWhiskyerIBlanding_TC3() {
        basisdataFindWhiskyerIBlanding();

        Blanding b3 = Controller.findBlanding(3);

        ArrayList<Whisky> resultat =
                Controller.findWhiskyerIBlanding(b3);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findWhiskyerIBlanding_TC4() {
        basisdataFindWhiskyerIBlanding();

        Blanding b1 = Controller.findBlanding(1);

        Storage.ryd();

        ArrayList<Whisky> resultat =
                Controller.findWhiskyerIBlanding(b1);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void findWhiskyerIBlanding_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.findWhiskyerIBlanding(null));

        assertEquals("Der skal vælges en blanding",
                exception.getMessage());
    }


    //næsteNewMakeNr()

    @Test
    void næsteNewMakeNr_TC1() {
        int resultat = Controller.næsteNewMakeNr();

        assertEquals(1, resultat);
    }

    @Test
    void næsteNewMakeNr_TC2() {
        lavDestilleringMedNr(1);
        lavDestilleringMedNr(2);
        lavDestilleringMedNr(5);

        int resultat = Controller.næsteNewMakeNr();

        assertEquals(6, resultat);
    }

    @Test
    void næsteNewMakeNr_TC3() {
        lavDestilleringMedNr(5);
        lavDestilleringMedNr(1);
        lavDestilleringMedNr(3);

        int resultat = Controller.næsteNewMakeNr();

        assertEquals(6, resultat);
    }


    //næsteMarkId()

    @Test
    void næsteMarkId_TC1() {
        Storage.ryd();

        int resultat = Controller.næsteMarkId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteMarkId_TC2() {
        Storage.ryd();

        lavMarkMedId(1, "Stadsgård");
        lavMarkMedId(2, "Mosevang");
        lavMarkMedId(5, "Sall");

        int resultat = Controller.næsteMarkId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteMarkId_TC3() {
        Storage.ryd();

        lavMarkMedId(5, "Stadsgård");
        lavMarkMedId(1, "Mosevang");
        lavMarkMedId(3, "Sall");

        int resultat = Controller.næsteMarkId();

        assertEquals(6, resultat);
    }



    //næsteBatchId()

    @Test
    void næsteBatchId_TC1() {
        Storage.ryd();

        int resultat = Controller.næsteBatchId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteBatchId_TC2() {
        Storage.ryd();
        mark = Controller.opretMark("Stadsgård");

        lavMaltBatchMedId(1, "Evergreen");
        lavMaltBatchMedId(2, "Irina");
        lavMaltBatchMedId(5, "Laureate");

        int resultat = Controller.næsteBatchId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteBatchId_TC3() {
        Storage.ryd();
        mark = Controller.opretMark("Stadsgård");

        lavMaltBatchMedId(5, "Evergreen");
        lavMaltBatchMedId(1, "Irina");
        lavMaltBatchMedId(3, "Laureate");

        int resultat = Controller.næsteBatchId();

        assertEquals(6, resultat);
    }


    //næsteFadId()

    @Test
    void næsteFadId_TC1() {
        Storage.ryd();

        int resultat = Controller.næsteFadId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteFadId_TC2() {
        Storage.ryd();

        lavFadMedId(1);
        lavFadMedId(2);
        lavFadMedId(5);

        int resultat = Controller.næsteFadId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteFadId_TC3() {
        Storage.ryd();

        lavFadMedId(5);
        lavFadMedId(1);
        lavFadMedId(3);

        int resultat = Controller.næsteFadId();

        assertEquals(6, resultat);
    }


    //næstePåfyldningId()

    @Test
    void næstePåfyldningId_TC1() {
        int resultat = Controller.næstePåfyldningId();

        assertEquals(1, resultat);
    }

    @Test
    void næstePåfyldningId_TC2() {
        Destillering d = lavDestillering();

        lavPåfyldningMedId(1, d);
        lavPåfyldningMedId(2, d);
        lavPåfyldningMedId(5, d);

        int resultat = Controller.næstePåfyldningId();

        assertEquals(6, resultat);
    }

    @Test
    void næstePåfyldningId_TC3() {
        Destillering d = lavDestillering();

        lavPåfyldningMedId(5, d);
        lavPåfyldningMedId(1, d);
        lavPåfyldningMedId(3, d);

        int resultat = Controller.næstePåfyldningId();

        assertEquals(6, resultat);
    }


    //næsteLagerId()

    @Test
    void næsteLagerId_TC1() {
        int resultat = Controller.næsteLagerId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteLagerId_TC2() {
        lavLagerMedId(1, "Sall");
        lavLagerMedId(2, "Aarhus");
        lavLagerMedId(5, "Hammel");

        int resultat = Controller.næsteLagerId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteLagerId_TC3() {
        lavLagerMedId(5, "Sall");
        lavLagerMedId(1, "Aarhus");
        lavLagerMedId(3, "Hammel");

        int resultat = Controller.næsteLagerId();

        assertEquals(6, resultat);
    }


    //næsteBlandingId()

    @Test
    void næsteBlandingId_TC1() {
        int resultat = Controller.næsteBlandingId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteBlandingId_TC2() {
        lavBlandingMedId(1, "A");
        lavBlandingMedId(2, "B");
        lavBlandingMedId(5, "C");

        int resultat = Controller.næsteBlandingId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteBlandingId_TC3() {
        lavBlandingMedId(5, "A");
        lavBlandingMedId(1, "B");
        lavBlandingMedId(3, "C");

        int resultat = Controller.næsteBlandingId();

        assertEquals(6, resultat);
    }


    //næsteMedarbejderId()

    @Test
    void næsteMedarbejderId_TC1() {
        Storage.ryd();

        int resultat = Controller.næsteMedarbejderId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteMedarbejderId_TC2() {
        Storage.ryd();

        lavMedarbejderMedId(1, "Snævar");
        lavMedarbejderMedId(2, "Anders");
        lavMedarbejderMedId(5, "Peter");

        int resultat = Controller.næsteMedarbejderId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteMedarbejderId_TC3() {
        Storage.ryd();

        lavMedarbejderMedId(5, "Snævar");
        lavMedarbejderMedId(1, "Anders");
        lavMedarbejderMedId(3, "Peter");

        int resultat = Controller.næsteMedarbejderId();

        assertEquals(6, resultat);
    }


    //næsteWhiskyId()

    @Test
    void næsteWhiskyId_TC1() {
        Storage.ryd();

        int resultat = Controller.næsteWhiskyId();

        assertEquals(1, resultat);
    }

    @Test
    void næsteWhiskyId_TC2() {
        Blanding blanding = lavBlanding();

        lavWhiskyMedId(1, 1, blanding);
        lavWhiskyMedId(2, 2, blanding);
        lavWhiskyMedId(5, 3, blanding);

        int resultat = Controller.næsteWhiskyId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteWhiskyId_TC3() {
        Blanding blanding = lavBlanding();

        lavWhiskyMedId(5, 1, blanding);
        lavWhiskyMedId(1, 2, blanding);
        lavWhiskyMedId(3, 3, blanding);

        int resultat = Controller.næsteWhiskyId();

        assertEquals(6, resultat);
    }

    @Test
    void næsteWhiskyId_TC4() {
        Blanding blanding = lavBlanding();

        lavWhiskyMedId(-2, 1, blanding);
        lavWhiskyMedId(-1, 2, blanding);

        int resultat = Controller.næsteWhiskyId();

        assertEquals(1, resultat);
    }


    //beregnResterendeLiterDestillering()

    @Test
    void beregnResterendeLiterDestillering_TC1() {
        Destillering d = lavDestillering(200);

        double resultat =
                Controller.beregnResterendeLiterDestillering(d);

        assertEquals(200.0, resultat);
    }

    @Test
    void beregnResterendeLiterDestillering_TC2() {
        Destillering d = lavDestillering(200);
        påfyldDestillering(d, 50);

        double resultat =
                Controller.beregnResterendeLiterDestillering(d);

        assertEquals(150.0, resultat);
    }

    @Test
    void beregnResterendeLiterDestillering_TC3() {
        Destillering d = lavDestillering(200);
        påfyldDestillering(d, 50);
        påfyldDestillering(d, 70);

        double resultat =
                Controller.beregnResterendeLiterDestillering(d);

        assertEquals(80.0, resultat);
    }

    @Test
    void beregnResterendeLiterDestillering_TC4() {
        Destillering d = lavDestillering(200);
        påfyldDestillering(d, 200);

        double resultat =
                Controller.beregnResterendeLiterDestillering(d);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnResterendeLiterDestillering_TC5() {
        Destillering d1 = lavDestillering(200);
        Destillering d2 = lavDestillering(200);

        påfyldDestillering(d2, 50);

        double resultat =
                Controller.beregnResterendeLiterDestillering(d1);

        assertEquals(200.0, resultat);
    }

    @Test
    void beregnResterendeLiterDestillering_TC6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.beregnResterendeLiterDestillering(null));

        assertEquals("Der skal vælges en destillering",
                exception.getMessage());
    }


    //beregnUdtagetLiterFadTilBlanding()

    @Test
    void beregnUdtagetLiterFadTilBlanding_TC1() {
        Fad fad = lavKlartFad(lavDestillering(), 100);

        double resultat =
                Controller.beregnUdtagetLiterFadTilBlanding(fad);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnUdtagetLiterFadTilBlanding_TC2() {
        Fad fad = lavKlartFad(lavDestillering(), 100);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 50);

        double resultat =
                Controller.beregnUdtagetLiterFadTilBlanding(fad);

        assertEquals(50.0, resultat);
    }

    @Test
    void beregnUdtagetLiterFadTilBlanding_TC3() {
        Fad fad = lavKlartFad(lavDestillering(), 100);

        Blanding b1 = lavBlanding();
        Blanding b2 = lavBlanding();

        Controller.tilføjFadTilBlanding(b1, fad, 50);
        Controller.tilføjFadTilBlanding(b2, fad, 30);

        double resultat =
                Controller.beregnUdtagetLiterFadTilBlanding(fad);

        assertEquals(80.0, resultat);
    }

    @Test
    void beregnUdtagetLiterFadTilBlanding_TC4() {
        Destillering d = lavDestillering();

        Fad f1 = lavKlartFad(d, 100);
        Fad f2 = lavKlartFad(d, 100);

        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, f2, 50);

        double resultat =
                Controller.beregnUdtagetLiterFadTilBlanding(f1);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnUdtagetLiterFadTilBlanding_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.beregnUdtagetLiterFadTilBlanding(null));

        assertEquals("Der skal vælges et fad",
                exception.getMessage());
    }


    //beregnTappetLiter()

    @Test
    void beregnTappetLiter_TC1() {
        Blanding blanding = lavKlarBlanding();

        double resultat =
                Controller.beregnTappetLiter(blanding);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnTappetLiter_TC2() {
        Blanding blanding = lavKlarBlanding();

        Controller.opretWhisky(blanding, BLANDINGSDATO, 1, 0.5);

        double resultat =
                Controller.beregnTappetLiter(blanding);

        assertEquals(0.5, resultat);
    }

    @Test
    void beregnTappetLiter_TC3() {
        Blanding blanding = lavKlarBlanding();

        Controller.opretWhisky(blanding, BLANDINGSDATO, 3, 0.5);

        double resultat =
                Controller.beregnTappetLiter(blanding);

        assertEquals(1.5, resultat);
    }

    @Test
    void beregnTappetLiter_TC4() {
        Blanding b1 = lavKlarBlanding();
        Blanding b2 = lavKlarBlanding();

        Controller.opretWhisky(b2, BLANDINGSDATO, 3, 0.5);

        double resultat =
                Controller.beregnTappetLiter(b1);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnTappetLiter_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.beregnTappetLiter(null));

        assertEquals("Der skal vælges en blanding",
                exception.getMessage());
    }


    //beregnLiterTilbageFad()

    @Test
    void beregnLiterTilbageFad_TC1() {
        Fad fad = lavKlartFad(lavDestillering(), 100, 200);

        double resultat = Controller.beregnLiterTilbageFad(fad);

        assertEquals(100.0, resultat);
    }

    @Test
    void beregnLiterTilbageFad_TC2() {
        Fad fad = lavKlartFad(lavDestillering(), 100, 200);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 40);

        double resultat = Controller.beregnLiterTilbageFad(fad);

        assertEquals(60.0, resultat);
    }

    @Test
    void beregnLiterTilbageFad_TC3() {
        Fad fad = lavKlartFad(lavDestillering(), 100, 200);

        Blanding b1 = lavBlanding();
        Blanding b2 = lavBlanding();

        Controller.tilføjFadTilBlanding(b1, fad, 40);
        Controller.tilføjFadTilBlanding(b2, fad, 30);

        double resultat = Controller.beregnLiterTilbageFad(fad);

        assertEquals(30.0, resultat);
    }

    @Test
    void beregnLiterTilbageFad_TC4() {
        Fad fad = lavKlartFad(lavDestillering(), 100, 200);
        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, fad, 100);

        double resultat = Controller.beregnLiterTilbageFad(fad);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnLiterTilbageFad_TC5() {
        Destillering d = lavDestillering();

        Fad f1 = lavKlartFad(d, 100, 200);
        Fad f2 = lavKlartFad(d, 100, 200);

        Blanding blanding = lavBlanding();

        Controller.tilføjFadTilBlanding(blanding, f2, 40);

        double resultat = Controller.beregnLiterTilbageFad(f1);

        assertEquals(100.0, resultat);
    }

    @Test
    void beregnLiterTilbageFad_TC6() {
        Fad fad = Controller.findFad(1);

        double resultat = Controller.beregnLiterTilbageFad(fad);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnLiterTilbageFad_TC7() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.beregnLiterTilbageFad(null));

        assertEquals("Der skal vælges et fad",
                exception.getMessage());
    }



    //beregnLiterTilbageBlanding()

    @Test
    void beregnLiterTilbageBlanding_TC1() {
        Blanding b1 = lavKlarBlandingMedVand();

        double resultat = Controller.beregnLiterTilbageBlanding(b1);

        assertEquals(120.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC2() {
        Blanding b1 = lavKlarBlandingMedVand();

        Controller.opretWhisky(b1, BLANDINGSDATO.plusDays(1), 20, 0.5);

        double resultat = Controller.beregnLiterTilbageBlanding(b1);

        assertEquals(110.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC3() {
        Blanding b1 = lavKlarBlandingMedVand();

        Controller.opretWhisky(b1, BLANDINGSDATO.plusDays(1), 20, 0.5);
        Controller.opretWhisky(b1, BLANDINGSDATO.plusDays(1), 10, 1.0);

        double resultat = Controller.beregnLiterTilbageBlanding(b1);

        assertEquals(100.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC4() {
        Blanding b1 = lavKlarBlandingMedVand();

        Controller.opretWhisky(b1, BLANDINGSDATO.plusDays(1), 240, 0.5);

        double resultat = Controller.beregnLiterTilbageBlanding(b1);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC5() {
        Blanding b1 = lavKlarBlandingMedVand();
        Blanding b2 = lavKlarBlanding();

        Controller.opretWhisky(b2, BLANDINGSDATO.plusDays(1), 20, 0.5);

        double resultat = Controller.beregnLiterTilbageBlanding(b1);

        assertEquals(120.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC6() {
        Blanding b2 = lavKlarBlanding();

        double resultat = Controller.beregnLiterTilbageBlanding(b2);

        assertEquals(100.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC7() {
        Blanding b3 = lavBlanding();

        double resultat = Controller.beregnLiterTilbageBlanding(b3);

        assertEquals(0.0, resultat);
    }

    @Test
    void beregnLiterTilbageBlanding_TC8() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Controller.beregnLiterTilbageBlanding(null));

        assertEquals("Der skal vælges en blanding",
                exception.getMessage());
    }

}