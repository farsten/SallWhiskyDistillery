package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FadTest {
    private Fad f1;
    private Fad f2;
    private Fad f3;

    private Lager lager;

    private Lagerplacering p1;
    private Lagerplacering p2;
    private Lagerplacering p3;

    @BeforeEach
    void setup(){
        f1 = new Fad(1, 200, "leverandør", "burbon", "eg");
        f2 = new Fad(2, 200, "leverandør", "burbon", "eg");
        f3 = new Fad(3, 200, "leverandør", "burbon", "eg");

        lager = new Lager(1, "havnevej 1", 10);

        lager.opretReol(1, 1, 3);

        p1 = lager.findLagerplacering(1, 1, 1);
        p2 = lager.findLagerplacering(1, 1, 2);
        p3 = lager.findLagerplacering(1, 1, 3);

        f2.setLagerplacering(p1);
        f3.setLagerplacering(p3);
    }

    @Test
    void TC1_placerFadPåLedigPlacering(){
        f1.setLagerplacering(p2);

        assertEquals(p2, f1.getLagerplacering());
        assertFalse(p2.erLedig());
    }

    @Test
    void TC2_flytFadTilNyPlacering(){
        f2.setLagerplacering(p2);

        assertEquals(p2, f2.getLagerplacering());
        assertTrue(p1.erLedig());
        assertFalse(p2.erLedig());
    }

    @Test
    void TC3_fjernFadFraPlacering(){
        f2.setLagerplacering(null);

        assertNull(f2.getLagerplacering());
        assertTrue(p1.erLedig());
    }

    @Test
    void TC4_fjernFadUdenPlacering(){
        f1.setLagerplacering(null);

        assertNull(f1.getLagerplacering());
    }

    @Test
    void TC5_placerFadPåOptagetPlacering(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> f2.setLagerplacering(p3)
        );
        assertEquals("Pladsen er allerede optaget",
                exception.getMessage());

        assertEquals(p1, f2.getLagerplacering());
        assertFalse(p1.erLedig());
    }

    @Test
    void TC6_placerFadPåSammePlacering(){
        IllegalArgumentException exception = assertThrows(
              IllegalArgumentException.class,
                () -> f2.setLagerplacering(p1)
        );
        assertEquals("Pladsen er allerede optaget",
                exception.getMessage());

        assertEquals(p1, f2.getLagerplacering());
        assertFalse(p1.erLedig());
    }


}