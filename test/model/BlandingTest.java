package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BlandingTest {

    private Fad f1;
    private Fad f2;
    private Fad f3;
    private Blanding b1;

    @BeforeEach
    void setUp() {
        f1 = new Fad(1, 200, "L", "Bourbon");
        f2 = new Fad(2, 200, "L", "Bourbon");
        f3 = new Fad(3, 200, "L", "Bourbon");
        b1 = new Blanding(1, LocalDate.of(2004, 7, 11),
                "Muld", 42, 10.0, "Baghave", "Lækker whisky");

    }


    // Blanding()
    @Test
    void opretBlandingConstructor_TC1() {
        Blanding blanding = new Blanding(1, LocalDate.of(2004, 7, 11),
                "Muld", 42, 10.0, "Baghave", "Lækker whisky");

        assertEquals(1, blanding.getBlandingId());
        assertEquals("Muld", blanding.getNavn());
        assertEquals(42, blanding.getAlkoholprocent());
        assertEquals("Baghave", blanding.getVandKilde());
        assertEquals(LocalDate.of(2004, 7, 11), blanding.getDato());
        assertEquals(10, blanding.getVandLiter());
        assertEquals("Lækker whisky", blanding.getBeskrivelse());
        assertTrue(true, String.valueOf(blanding.getFadList().isEmpty()));
    }

    @Test
    void opretBlandingConstructor_TC2() {
        Blanding blanding = new Blanding(1, LocalDate.of(2004, 7, 11),
                "Muld", 42, 10.0, "Baghave", null);

        assertNull(blanding.getBeskrivelse());
    }

    @Test
    void opretBlandingConstructor_TC3() {
        Blanding blanding = new Blanding(1, LocalDate.of(2004, 7, 11),
                "Muld", 42, null, "Baghave", "Lækker whisky");
        assertNull(blanding.getVandLiter());
    }

    @Test
    void opretBlandingConstructor_TC4() {
        Blanding blanding = new Blanding(1, LocalDate.of(2004, 7, 11),
                "Muld", 42, 10.0, null, "Lækker whisky");
        assertNull(blanding.getVandKilde());
    }
    @Test
    void opretBlandingConstructor_TC5() {
        Blanding blanding = new Blanding(1, LocalDate.of(2004, 7, 11),
                "Muld", 42, null, null, null);
        assertNull(blanding.getBeskrivelse());
        assertNull(blanding.getVandLiter());
        assertNull(blanding.getVandKilde());
    }


    //addFad()
    @Test
    void addFadTilBlanding_TC1() {
        b1.addFad(f1, 15);
        b1.addFad(f2, 10);
        b1.addFad(f3, 5);

        assertEquals(3, b1.getFadList().size());
    }

    //getLiterFraFad
    @Test
    void getLiterFraFad_TC1() {
        b1.addFad(f1, 15);
        b1.addFad(f2, 10);

        assertEquals(15, b1.getLiterFraFad(f1));
        assertEquals(10, b1.getLiterFraFad(f2));
    }

    //getFadList()
    @Test
    void getFastList_TC1() {
        b1.addFad(f1, 15);
        b1.addFad(f2, 10);
        b1.addFad(f3, 5);
        assertEquals(3, b1.getFadList().size());
        assertTrue(true, String.valueOf(b1.getFadList().isEmpty()));
        assertEquals("[FadID: 1, 200.0 liter, leveret af L, tidligere indhold: Bourbon, FadID: 2, 200.0 liter, leveret af L, tidligere indhold: Bourbon, FadID: 3, 200.0 liter, leveret af L, tidligere indhold: Bourbon]", String.valueOf(b1.getFadList()));
    }

    //getLiter()
    @Test
    void getLiter_TC1() {
        b1.addFad(f1, 15);
        b1.addFad(f2, 10);
        b1.addFad(f3, 5);

        assertEquals(30, b1.getLiter());
    }

    //getTotalLiter()
    @Test
    void getTotalLiter_TC1() {
        b1.addFad(f1, 15);
        b1.addFad(f2, 10);
        b1.addFad(f3, 5);

        assertEquals(40, b1.getTotalLiter());

    }

    //getType()
    @Test
    void getType_TC1() {
        b1.addFad(f1, 15);

        assertEquals("Single cask",  b1.getType());
        b1.addFad(f2, 10);
        assertEquals("Single malt",  b1.getType());
    }

    @Test
    void getType_TC2() {
        Blanding b2 = new Blanding(2, LocalDate.of(2004, 7, 11),
                "Muld", 42, 0.0, null, "Stærk whisky");
        b2.addFad(f1, 15);
        assertEquals("Single cask, cask strength",  b2.getType());
        b2.addFad(f2, 10);
        assertEquals("Single malt, cask strength",  b2.getType());
    }
}