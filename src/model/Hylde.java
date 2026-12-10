package model;

//en hylde består af pladser
public class Hylde extends LagerComposite {
    private final int hyldeNr;

    //pladserne oprettes sammen med hylden
    public Hylde(int reolNr, int hyldeNr, int antalPladser, Lager lager) {
        this.hyldeNr = hyldeNr;
        for (int plads = 1; plads <= antalPladser; plads++) {
            addDel(new Lagerplacering(reolNr, hyldeNr, plads, lager));
        }
    }

    public int getHyldeNr() {
        return hyldeNr;
    }

    public Lagerplacering findLagerplacering(int plads) {
        for (LagerComponent del : getDele()) {
            Lagerplacering placering = (Lagerplacering) del; // en hylde indeholder kun pladser
            if (placering.getPlads() == plads) {
                return placering;
            }
        }
        return null;
    }
}
