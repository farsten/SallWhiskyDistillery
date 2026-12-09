package model;

import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LagerplaceringTest {
    private static final LocalDate TAPPEDATO = LocalDate.of(2026, 11, 1);

    private Fad f1;
    private Fad f2;
    private Fad f3;
    private Lager lager;

    @BeforeEach
    void setUp() {
        f1 = new Fad(1, 200, "L", "Bourbon");
        f2 = new Fad(2, 200, "L", "Bourbon");
        f3 = new Fad(3, 200, "L", "Bourbon");
        lager = new Lager(21, "Erhvervsakademi");
    }

    //Lagerplacering Constructor
    @Test
    void lagerplacering_TC1() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);

        assertEquals(1, l1.getReol());
        assertEquals(2, l1.getHylde());
        assertEquals(3, l1.getPlads());
        assertEquals(lager, l1.getLager());
        assertNull(l1.getFad());
    }

    //erLedig()
    @Test
    void erLedig_TC1() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);
        assertTrue(l1.erLedig());
    }

    @Test
    void erLedig_TC2() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);

        l1.setFad(f1);
        assertFalse(l1.erLedig());
    }

    @Test
    //setFad()
    void setFad_TC1() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);
        assertNull(l1.getFad());

        l1.setFad(f1);
        assertFalse(l1.erLedig());
        assertNotNull(l1.getFad());
    }
}