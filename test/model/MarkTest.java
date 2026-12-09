package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MarkTest {

    //Mark Constructor
    @Test
    void opretMarkConstructor() {
        Mark m1 = new Mark(1, "Lars' mark");

        assertEquals(1, m1.getMarkId());
        assertEquals("Lars' mark", m1.getNavn());
    }
}