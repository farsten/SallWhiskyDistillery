package model;

// Fælles for alle modelklasser, der har et id. Controller bruger det til at
// finde næste ledige id og til at finde et objekt ud fra id.
public interface HarId {
    int getId();
}
