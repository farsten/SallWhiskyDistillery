package model;

//en reol består af hylder
public class Reol extends LagerComposite {
    private final int reolNr;

    //hylderne oprettes sammen med reolen
    public Reol(int reolNr, int antalHylder, int pladserPrHylde, Lager lager) {
        this.reolNr = reolNr;
        for (int hyldeNr = 1; hyldeNr <= antalHylder; hyldeNr++) {
            addDel(new Hylde(reolNr, hyldeNr, pladserPrHylde, lager));
        }
    }

    public int getReolNr() {
        return reolNr;
    }

    public Hylde findHylde(int hyldeNr) {
        for (LagerComponent del : getDele()) {
            Hylde hylde = (Hylde) del; // en reol indeholder kun hylder
            if (hylde.getHyldeNr() == hyldeNr) {
                return hylde;
            }
        }
        return null;
    }
}
