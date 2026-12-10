package model;

//et lager består af reoler
public class Lager extends LagerComposite implements HarId {
    private final int lagerId;
    private final String adresse;

    public Lager(int lagerId, String adresse) {
        this.lagerId = lagerId;
        this.adresse = adresse;
    }

    public int getLagerId() {
        return lagerId;
    }

    @Override
    public int getId() {
        return lagerId;
    }

    public String getAdresse() {
        return adresse;
    }

    // Alle pladser oprettes som ledige.
    public void opretReol(int reol, int antalHylder, int pladserPrHylde) {
        if (findReol(reol) != null) {
            throw new IllegalArgumentException("Reol " + reol + " findes allerede");
        }
        if (reol <= 0 || antalHylder <= 0 || pladserPrHylde <= 0) {
            throw new IllegalArgumentException("Antal reoler, hylder og pladser skal være større end 0");
        }

        //reolen opretter selv hylder og pladser
        addDel(new Reol(reol, antalHylder, pladserPrHylde, this));
    }

    public Reol findReol(int reolNr) {
        for (LagerComponent del : getDele()) {
            Reol reol = (Reol) del; // et lager indeholder kun reoler
            if (reol.getReolNr() == reolNr) {
                return reol;
            }
        }
        return null;
    }

    public Lagerplacering findLagerplacering(int reol, int hylde, int plads) {
        Reol fundetReol = findReol(reol);
        if (fundetReol == null) {
            return null;
        }
        Hylde fundetHylde = fundetReol.findHylde(hylde);
        if (fundetHylde == null) {
            return null;
        }
        return fundetHylde.findLagerplacering(plads);
    }

    public int getHøjesteReolNr() {
        int højeste = 0;

        for (LagerComponent del : getDele()) {
            Reol reol = (Reol) del; // et lager indeholder kun reoler
            if (reol.getReolNr() > højeste) {
                højeste = reol.getReolNr();
            }
        }

        return højeste;
    }

    @Override
    public String toString() {
        return "Lager " + lagerId + " (" + adresse + ", " + getAntalPladser() + " pladser), " + getLedigePladser().size() + " ledige pladser";
    }
}
