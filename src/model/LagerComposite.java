package model;

import java.util.ArrayList;

public abstract class LagerComposite implements LagerComponent {
    private final ArrayList<LagerComponent> dele = new ArrayList<>();

    //bruges af Lager, Reol og Hylde
    public final void addDel(LagerComponent del) {
        dele.add(del);
    }

    public ArrayList<LagerComponent> getDele() {
        return new ArrayList<>(dele);
    }

    //summen af alle delene
    @Override
    public int getAntalPladser() {
        int antal = 0;
        for (LagerComponent del : dele) {
            antal += del.getAntalPladser();
        }
        return antal;
    }

    //samles fra alle delene
    @Override
    public ArrayList<Lagerplacering> getLedigePladser() {
        ArrayList<Lagerplacering> ledige = new ArrayList<>();
        for (LagerComponent del : dele) {
            ledige.addAll(del.getLedigePladser());
        }
        return ledige;
    }
}
