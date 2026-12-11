package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LagerTest {

    private Lager lager;

    @BeforeEach
    void setUp() {
        lager = new Lager(1, "Havnevej 1");
    }



    //Lager Constructor
    @Test
    void LagerConctructor_TC1() {
        Lager resultat = new Lager(1, "Erhvervsakademi");

        assertEquals(1, resultat.getLagerId());
        assertEquals("Erhvervsakademi", resultat.getAdresse());
    }


    //opretReol()

    @Test
    void opretReol_TC1() {
        lager.opretReol(1, 2, 3);

        assertEquals(6, lager.getAntalPladser());
        assertEquals(6, lager.getLedigePladser().size());
        for (int hylde = 1; hylde <= 2; hylde++) {
            for (int plads = 1; plads <= 3; plads++) {
                assertNotNull(lager.findLagerplacering(1, hylde, plads));
            }
        }
    }

    @Test
    void opretReol_TC2() {
        lager.opretReol(1, 2, 5);

        assertEquals(10, lager.getAntalPladser());
        assertEquals(10, lager.getLedigePladser().size());
    }

    @Test
    void opretReol_TC3() {
        lager.opretReol(1, 2, 3);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 2, 3)
        );

        assertEquals("Reol 1 findes allerede",
                exception.getMessage());
        assertEquals(6, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC4() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 0, 3)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, -1, 3)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 2, 0)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC7() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 2, -1)
        );

        assertEquals("Antal reoler, hylder og pladser skal være større end 0",
                exception.getMessage());
        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC8() {
        lager.opretReol(1, 2, 3);
        lager.opretReol(2, 2, 2);

        assertEquals(10, lager.getAntalPladser());
        assertNotNull(lager.findLagerplacering(1, 2, 3));
        assertNotNull(lager.findLagerplacering(2, 2, 2));
    }

    //findLagerplacering()

    @Test
    void findLagerplacering_TC1() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat = lager.findLagerplacering(1, 1, 1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getPlads());
        assertSame(lager, resultat.getLager());
    }

    @Test
    void findLagerplacering_TC2() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat = lager.findLagerplacering(2, 1, 1);

        assertNull(resultat);
    }

    @Test
    void findLagerplacering_TC3() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat = lager.findLagerplacering(1, 3, 1);

        assertNull(resultat);
    }

    @Test
    void findLagerplacering_TC4() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat = lager.findLagerplacering(1, 1, 4);

        assertNull(resultat);
    }

    //getAntalPladser()

    @Test
    void getAntalPladser_TC1() {
        int resultat = lager.getAntalPladser();

        assertEquals(0, resultat);
    }

    @Test
    void getAntalPladser_TC2() {
        lager.opretReol(1, 1, 2);

        int resultat = lager.getAntalPladser();

        assertEquals(2, resultat);
    }

    @Test
    void getAntalPladser_TC3() {
        lager.opretReol(1, 1, 2);
        lager.opretReol(2, 1, 3);

        int resultat = lager.getAntalPladser();

        assertEquals(5, resultat);
    }

    //getLedigePladser()

    @Test
    void getLedigePladser_TC1() {
        ArrayList<Lagerplacering> resultat = lager.getLedigePladser();

        assertTrue(resultat.isEmpty());
    }

    @Test
    void getLedigePladser_TC2() {
        lager.opretReol(1, 1, 3);

        ArrayList<Lagerplacering> resultat = lager.getLedigePladser();

        assertEquals(3, resultat.size());
    }

    @Test
    void getLedigePladser_TC3() {
        lager.opretReol(1, 1, 3);
        Lagerplacering optaget = lager.findLagerplacering(1, 1, 2);
        new Fad(1, 200, "L", "Bourbon").setLagerplacering(optaget);

        ArrayList<Lagerplacering> resultat = lager.getLedigePladser();

        assertEquals(2, resultat.size());
        assertFalse(resultat.contains(optaget));
    }

    @Test
    void getLedigePladser_TC4() {
        lager.opretReol(1, 1, 2);
        new Fad(1, 200, "L", "Bourbon").setLagerplacering(lager.findLagerplacering(1, 1, 1));
        new Fad(2, 200, "L", "Bourbon").setLagerplacering(lager.findLagerplacering(1, 1, 2));

        ArrayList<Lagerplacering> resultat = lager.getLedigePladser();

        assertTrue(resultat.isEmpty());
    }

    //findReol()

    @Test
    void findReol_TC1() {
        lager.opretReol(1, 2, 3);
        lager.opretReol(2, 2, 2);

        Reol resultat = lager.findReol(1);

        assertNotNull(resultat);
        assertEquals(1, resultat.getReolNr());
    }

    @Test
    void findReol_TC2() {
        lager.opretReol(1, 2, 3);
        lager.opretReol(2, 2, 2);

        Reol resultat = lager.findReol(2);

        assertNotNull(resultat);
        assertEquals(2, resultat.getReolNr());
    }

    @Test
    void findReol_TC3() {
        lager.opretReol(1, 2, 3);
        lager.opretReol(2, 2, 2);

        Reol resultat = lager.findReol(3);

        assertNull(resultat);
    }

    @Test
    void findReol_TC4() {
        Reol resultat = lager.findReol(1);

        assertNull(resultat);
    }

    //getHøjesteReolNr()

    @Test
    void getHøjesteReolNr_TC1() {
        int resultat = lager.getHøjesteReolNr();

        assertEquals(0, resultat);
    }

    @Test
    void getHøjesteReolNr_TC2() {
        lager.opretReol(2, 1, 2);

        int resultat = lager.getHøjesteReolNr();

        assertEquals(2, resultat);
    }

    @Test
    void getHøjesteReolNr_TC3() {
        lager.opretReol(1, 1, 2);
        lager.opretReol(3, 1, 2);

        int resultat = lager.getHøjesteReolNr();

        assertEquals(3, resultat);
    }

    @Test
    void getHøjesteReolNr_TC4() {
        lager.opretReol(3, 1, 2);
        lager.opretReol(1, 1, 2);

        int resultat = lager.getHøjesteReolNr();

        assertEquals(3, resultat);
    }

    //toString()

    @Test
    void toString_TC1() {
        lager.opretReol(1, 1, 2);
        new Fad(1, 200, "L", "Bourbon").setLagerplacering(lager.findLagerplacering(1, 1, 1));

        String resultat = lager.toString();

        assertEquals("Lager 1 (Havnevej 1, 2 pladser), 1 ledige pladser", resultat);
    }
}
