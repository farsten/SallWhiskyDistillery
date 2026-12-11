package model;

import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LagerplaceringTest {
    private Fad f1;
    private Lager lager;

    @BeforeEach
    void setUp() {
        f1 = new Fad(1, 200, "L", "Bourbon");
        lager = new Lager(21, "Erhvervsakademi");
    }

    //Lagerplacering Constructor
    @Test
    void lagerplacering_TC1() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);

        assertEquals(3, l1.getPlads());
        assertEquals(lager, l1.getLager());
        assertTrue(l1.erLedig());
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
        assertTrue(l1.erLedig());

        l1.setFad(f1);
        assertFalse(l1.erLedig());
    }

    //getAntalPladser()
    @Test
    void getAntalPladser_TC1() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);

        assertEquals(1, l1.getAntalPladser());
    }

    //getLedigePladser()
    @Test
    void getLedigePladser_TC1() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);

        ArrayList<Lagerplacering> resultat = l1.getLedigePladser();

        assertEquals(1, resultat.size());
        assertSame(l1, resultat.get(0));
    }

    @Test
    void getLedigePladser_TC2() {
        Lagerplacering l1 = new Lagerplacering(1, 2, 3, lager);
        l1.setFad(f1);

        ArrayList<Lagerplacering> resultat = l1.getLedigePladser();

        assertTrue(resultat.isEmpty());
    }
}
