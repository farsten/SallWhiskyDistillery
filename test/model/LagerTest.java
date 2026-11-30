
package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LagerTest {

    private Lager lager;

    @BeforeEach
    void setUp() {
        lager = new Lager(1, "Havnevej 1", 10);
    }


    // Test af opretReol():


    @Test
    void opretReol_TC1_gyldigReol() {
        lager.opretReol(1, 2, 3);

        assertEquals(6, lager.getAntalPladser());
        assertEquals(6, lager.getLedigePladser().size());

        for (int hylde = 1; hylde <= 2; hylde++) {
            for (int plads = 1; plads <= 3; plads++) {
                assertNotNull(
                        lager.findLagerplacering(1, hylde, plads)
                );
            }
        }
    }

    @Test
    void opretReol_TC2_maksimalKapacitet() {
        lager.opretReol(1, 2, 5);

        assertEquals(10, lager.getAntalPladser());
        assertEquals(10, lager.getLedigePladser().size());
    }

    @Test
    void opretReol_TC3_eksisterendeReol() {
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
    void opretReol_TC4_nulHylder() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 0, 3)
        );

        assertEquals(
                "Antal hylder og pladser skal være større end 0",
                exception.getMessage()
        );

        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC5_negativeHylder() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, -1, 3)
        );

        assertEquals(
                "Antal hylder og pladser skal være større end 0",
                exception.getMessage()
        );

        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC6_nulPladser() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 2, 0)
        );

        assertEquals(
                "Antal hylder og pladser skal være større end 0",
                exception.getMessage()
        );

        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC7_negativePladser() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> lager.opretReol(1, 2, -1)
        );

        assertEquals(
                "Antal hylder og pladser skal være større end 0",
                exception.getMessage()
        );

        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC8_overskridKapacitet() {
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> lager.opretReol(1, 2, 6)
        );

        assertEquals(
                "Lageret har kun plads til 10 pladser mere",
                exception.getMessage()
        );

        assertEquals(0, lager.getAntalPladser());
    }

    @Test
    void opretReol_TC9_flereReoler() {
        lager.opretReol(1, 2, 3);
        lager.opretReol(2, 2, 2);

        assertEquals(10, lager.getAntalPladser());

        assertNotNull(lager.findLagerplacering(1, 2, 3));
        assertNotNull(lager.findLagerplacering(2, 2, 2));
    }


    // Test af findLagerplacering():


    @Test
    void findLagerplacering_TC1_eksisterendePlacering() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat =
                lager.findLagerplacering(1, 1, 1);

        assertNotNull(resultat);
    }

    @Test
    void findLagerplacering_TC2_ikkeEksisterendeReol() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat =
                lager.findLagerplacering(2, 1, 1);

        assertNull(resultat);
    }

    @Test
    void findLagerplacering_TC3_ikkeEksisterendeHylde() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat =
                lager.findLagerplacering(1, 3, 1);

        assertNull(resultat);
    }

    @Test
    void findLagerplacering_TC4_ikkeEksisterendePlads() {
        lager.opretReol(1, 2, 3);

        Lagerplacering resultat =
                lager.findLagerplacering(1, 1, 4);

        assertNull(resultat);
    }


    // Test af getAntalPladser():


    @Test
    void getAntalPladser_TC1_tomtLager() {
        int resultat = lager.getAntalPladser();

        assertEquals(0, resultat);
    }

    @Test
    void getAntalPladser_TC2_enReol() {
        lager.opretReol(1, 1, 2);

        int resultat = lager.getAntalPladser();

        assertEquals(2, resultat);
    }

    @Test
    void getAntalPladser_TC3_flereReoler() {
        lager.opretReol(1, 1, 2);
        lager.opretReol(2, 1, 3);

        int resultat = lager.getAntalPladser();

        assertEquals(5, resultat);
    }
}
