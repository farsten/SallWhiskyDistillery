package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FadTest {

    private static final LocalDate TAPPEDATO = LocalDate.of(2026, 11, 1);

    private Fad f1;
    private Fad f2;
    private Fad f3;
    private Lager lager;
    private Lagerplacering p1;
    private Lagerplacering p2;
    private Lagerplacering p3;

    @BeforeEach
    void setUp() {
        f1 = new Fad(1, 200, "L", "Bourbon");  // ingen placering
        f2 = new Fad(2, 200, "L", "Bourbon");  // står på p1
        f3 = new Fad(3, 200, "L", null);  // står på p3

        lager = new Lager(1, "Havnevej 1");
        lager.opretReol(1, 1, 3);

        p1 = lager.findLagerplacering(1, 1, 1);
        p2 = lager.findLagerplacering(1, 1, 2);  // ledig
        p3 = lager.findLagerplacering(1, 1, 3);

        f2.setLagerplacering(p1);
        f3.setLagerplacering(p3);
    }

    //Hjælpemetoder

    // Påfyldning på f1. Destilleringen er ikke relevant her, så den er null
    private Påfyldning påfyld(int id, LocalDate dato, double liter) {
        Påfyldning påfyldning = new Påfyldning(id, dato, f1, liter, 63, null);
        f1.addPåfyldning(påfyldning);
        return påfyldning;
    }

    //Fad()

    @Test
    void Fad_TC1() {
        Fad resultat = new Fad(65, 130, "Casknolia", "Sherry");

        assertEquals(65, resultat.getFadId());
        assertEquals(130, resultat.getStørrelse());
        assertEquals("Casknolia", resultat.getLeverandør());
        assertEquals("Sherry", resultat.getTidligereIndhold());
        assertTrue(resultat.getPåfyldninger().isEmpty());
        assertNull(resultat.getLagerplacering());
    }

    @Test
    void Fad_TC2() {
        Fad resultat = new Fad(65, 130, "Casknolia", null);

        assertNull(resultat.getTidligereIndhold());
    }

    //setSlutMængde()

    @Test
    void setSlutMængde_TC1() {
        f1.setSlutMængde(180);

        assertEquals(180, f1.getSlutMængde());
    }

    //addPåfyldning()

    @Test
    void addPåfyldning_TC1() {
        Påfyldning resultat = påfyld(1, LocalDate.of(2021, 3, 1), 100);

        assertEquals(1, f1.getPåfyldninger().size());
        assertTrue(f1.getPåfyldninger().contains(resultat));
    }

    //getIndholdLiter()

    @Test
    void getIndholdLiter_TC1() {
        double resultat = f1.getIndholdLiter();

        assertEquals(0, resultat);
    }

    @Test
    void getIndholdLiter_TC2() {
        påfyld(1, LocalDate.of(2021, 3, 1), 100);

        double resultat = f1.getIndholdLiter();

        assertEquals(100, resultat);
    }

    @Test
    void getIndholdLiter_TC3() {
        påfyld(1, LocalDate.of(2021, 3, 1), 100);
        påfyld(2, LocalDate.of(2021, 4, 1), 50.5);

        double resultat = f1.getIndholdLiter();

        assertEquals(150.5, resultat);
    }

    //erKlarTilTapning()

    @Test
    void erKlarTilTapning_TC1() {
        boolean resultat = f1.erKlarTilTapning(TAPPEDATO);

        assertFalse(resultat);
    }

    @Test
    void erKlarTilTapning_TC2() {
        påfyld(1, LocalDate.of(2023, 11, 1), 100);  // præcis 3 år

        boolean resultat = f1.erKlarTilTapning(TAPPEDATO);

        assertTrue(resultat);
    }

    @Test
    void erKlarTilTapning_TC3() {
        påfyld(1, LocalDate.of(2023, 11, 2), 100);  // én dag under 3 år

        boolean resultat = f1.erKlarTilTapning(TAPPEDATO);

        assertFalse(resultat);
    }

    @Test
    void erKlarTilTapning_TC4() {
        påfyld(1, LocalDate.of(2021, 3, 1), 100);

        boolean resultat = f1.erKlarTilTapning(TAPPEDATO);

        assertTrue(resultat);
    }

    @Test
    void erKlarTilTapning_TC5() {
        // gammel
        påfyld(1, LocalDate.of(2021, 3, 1), 50);
        // ny
        påfyld(2, LocalDate.of(2025, 6, 1), 50);

        boolean resultat = f1.erKlarTilTapning(TAPPEDATO);

        assertFalse(resultat);
    }

    @Test
    void erKlarTilTapning_TC6() {
        // ny, men registreret først
        påfyld(1, LocalDate.of(2025, 6, 1), 50);
        // gammel
        påfyld(2, LocalDate.of(2021, 3, 1), 50);

        boolean resultat = f1.erKlarTilTapning(TAPPEDATO);

        assertFalse(resultat);
    }

    //setLagerplacering()

    @Test
    void setLagerplacering_TC1() {
        f1.setLagerplacering(p2);

        assertSame(p2, f1.getLagerplacering());
        assertSame(f1, p2.getFad());
        assertFalse(p2.erLedig());
    }

    @Test
    void setLagerplacering_TC2() {
        f2.setLagerplacering(p2);

        assertSame(p2, f2.getLagerplacering());
        assertTrue(p1.erLedig());
        assertFalse(p2.erLedig());
    }

    @Test
    void setLagerplacering_TC3() {
        f2.setLagerplacering(null);

        assertNull(f2.getLagerplacering());
        assertTrue(p1.erLedig());
    }

    @Test
    void setLagerplacering_TC4() {
        f1.setLagerplacering(null);

        assertNull(f1.getLagerplacering());
    }

    @Test
    void setLagerplacering_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> f2.setLagerplacering(p3)
        );

        assertEquals("Pladsen er allerede optaget",
                exception.getMessage());
        assertSame(p1, f2.getLagerplacering());
        assertFalse(p1.erLedig());
    }

    @Test
    void setLagerplacering_TC6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> f2.setLagerplacering(p1)
        );

        assertEquals("Pladsen er allerede optaget",
                exception.getMessage());
        assertSame(p1, f2.getLagerplacering());
        assertFalse(p1.erLedig());
    }

    //getLager()

    @Test
    void getLager_TC1() {
        Lager resultat = f1.getLager();

        assertNull(resultat);
    }

    @Test
    void getLager_TC2() {
        Lager resultat = f2.getLager();

        assertSame(lager, resultat);
    }

    //getPlacering()

    @Test
    void getPlacering_TC1() {
        String resultat = f1.getPlacering();

        assertEquals("Fadet er ikke placeret", resultat);
    }

    @Test
    void getPlacering_TC2() {
        String resultat = f2.getPlacering();

        assertEquals("Lager 1 (Havnevej 1), reol 1, hylde 1, plads 1", resultat);
    }

    //getTidligereIndhold()

    @Test
    void getTidligereIndhold_TC1() {
        assertEquals("Bourbon",  f1.getTidligereIndhold());
    }

    @Test
    void getTidligereIndhold_TC2() {
        assertNull(f3.getTidligereIndhold());
    }
}