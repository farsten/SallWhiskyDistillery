package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReolTest {
    private Lager lager;
    private Reol reol;

    @BeforeEach
    void setUp() {
        lager = new Lager(1, "Havnevej 1");
        reol = new Reol(2, 3, 4, lager);
    }

    //Reol Constructor
    @Test
    void reolConstructor_TC1() {
        Reol resultat = new Reol(2, 3, 4, lager);

        assertEquals(2, resultat.getReolNr());
        assertEquals(3, resultat.getDele().size());
        assertEquals(12, resultat.getAntalPladser());
        assertEquals(12, resultat.getLedigePladser().size());
    }

    @Test
    void reolConstructor_TC2() {
        Reol resultat = new Reol(1, 1, 1, lager);

        assertEquals(1, resultat.getDele().size());
        assertEquals(1, resultat.getAntalPladser());
    }

    //findHylde()
    @Test
    void findHylde_TC1() {
        Hylde resultat = reol.findHylde(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getHyldeNr());
    }

    @Test
    void findHylde_TC2() {
        Hylde resultat = reol.findHylde(3);

        assertNotNull(resultat);
        assertEquals(3, resultat.getHyldeNr());
        assertEquals(4, resultat.getAntalPladser());
    }

    @Test
    void findHylde_TC3() {
        Hylde resultat = reol.findHylde(4);

        assertNull(resultat);
    }

    @Test
    void findHylde_TC4() {
        Hylde resultat = reol.findHylde(0);

        assertNull(resultat);
    }

    //getLedigePladser()
    @Test
    void getLedigePladser_TC1() {
        Lagerplacering optaget = reol.findHylde(2).findLagerplacering(3);
        new Fad(1, 200, "L", "Bourbon").setLagerplacering(optaget);

        assertEquals(12, reol.getAntalPladser());
        assertEquals(11, reol.getLedigePladser().size());
        assertFalse(reol.getLedigePladser().contains(optaget));
    }
}
