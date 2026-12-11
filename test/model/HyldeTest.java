package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HyldeTest {
    private Lager lager;
    private Hylde hylde;

    @BeforeEach
    void setUp() {
        lager = new Lager(1, "Havnevej 1");
        hylde = new Hylde(2, 3, 4, lager);
    }

    //Hylde Constructor
    @Test
    void hyldeConstructor_TC1() {
        Hylde resultat = new Hylde(2, 3, 4, lager);

        assertEquals(3, resultat.getHyldeNr());
        assertEquals(4, resultat.getDele().size());
        assertEquals(4, resultat.getAntalPladser());
        assertEquals(4, resultat.getLedigePladser().size());
    }

    @Test
    void hyldeConstructor_TC2() {
        Hylde resultat = new Hylde(1, 1, 1, lager);

        assertEquals(1, resultat.getDele().size());
        assertEquals(1, resultat.getAntalPladser());
    }

    //findLagerplacering()
    @Test
    void findLagerplacering_TC1() {
        Lagerplacering resultat = hylde.findLagerplacering(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getPlads());
        assertSame(lager, resultat.getLager());
    }

    @Test
    void findLagerplacering_TC2() {
        Lagerplacering resultat = hylde.findLagerplacering(4);

        assertNotNull(resultat);
        assertEquals(4, resultat.getPlads());
    }

    @Test
    void findLagerplacering_TC3() {
        Lagerplacering resultat = hylde.findLagerplacering(5);

        assertNull(resultat);
    }

    @Test
    void findLagerplacering_TC4() {
        Lagerplacering resultat = hylde.findLagerplacering(0);

        assertNull(resultat);
    }

    //getLedigePladser()
    @Test
    void getLedigePladser_TC1() {
        Lagerplacering optaget = hylde.findLagerplacering(2);
        new Fad(1, 200, "L", "Bourbon").setLagerplacering(optaget);

        assertEquals(4, hylde.getAntalPladser());
        assertEquals(3, hylde.getLedigePladser().size());
        assertFalse(hylde.getLedigePladser().contains(optaget));
    }
}
