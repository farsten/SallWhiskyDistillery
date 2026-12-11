package gui;

import controller.Controller;
import javafx.application.Application;
import model.*;

import java.time.LocalDate;

public class App {
    void main() {
        // Testdata oprettes kun første gang, når der ikke er gemt noget
        if (Controller.erTom()) {
            initStorage();
        }
        Application.launch(SystemGui.class);
    }

    private void initStorage() {
        Mark mark = Controller.opretMark("Stadsgård");
        MaltBatch maltBatch = Controller.opretMaltBatch("Evergreen", LocalDate.of(2020, 8, 15), mark);
        Medarbejder medarbejder = Controller.opretMedarbejder("Snævar");

        Lager lager = Controller.opretLager("Sall");
        Controller.opretReol(lager, 3, 2, 2);
        Fad fad = Controller.opretFad(100, "Casknolia", "Sherry");
        Fad fad1 = Controller.opretFad(100, "Casknolia", "Bourbon");
        Controller.placerFad(fad, lager, 3, 2, 1);
        Controller.placerFad(fad1, lager, 3, 2, 2);

        Destillering d = Controller.registrerDestillering(LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 22), 400, 68.5, "", "", maltBatch, medarbejder);
        Controller.registrerPåfyldning(LocalDate.of(2021, 2, 28), 100, 63, fad, d);
        Controller.registrerPåfyldning(LocalDate.of(2021, 2, 28), 100, 63, fad1, d);
        Blanding b = Controller.opretBlanding(LocalDate.of(2026, 11, 1), "Første udgivelse", 50, 52.2, "Begravet dal", "");
        Controller.tilføjFadTilBlanding(b, fad, 100);
        Blanding c = Controller.opretBlanding(LocalDate.of(2026, 11, 1), "Anden udgivelse", 50, 52.2, "Begravet dal", "");
        Controller.tilføjFadTilBlanding(c, fad1, 100);

        Controller.opretWhisky(c, LocalDate.of(2026, 11, 1), 5, 0.7);

        //testdata til guided tour
        Mark mosevang = Controller.opretMark("Mosevang");
        MaltBatch irina = Controller.opretMaltBatch("Irina", LocalDate.of(2021, 8, 20), mosevang);
        Medarbejder thomas = Controller.opretMedarbejder("Thomas");

        Fad fad3 = Controller.opretFad(130, "Casknolia", "Bourbon");
        Fad fad4 = Controller.opretFad(200, "Casknolia", "Oloroso sherry");
        Controller.placerFad(fad3, lager, 3, 1, 1);
        Controller.placerFad(fad4, lager, 3, 1, 2);

        Destillering nm2 = Controller.registrerDestillering(LocalDate.of(2022, 3, 1),
                LocalDate.of(2022, 3, 3), 300, 68, "Tørv", "", irina, thomas);
        Destillering nm3 = Controller.registrerDestillering(LocalDate.of(2022, 3, 5),
                LocalDate.of(2022, 3, 7), 200, 67.5, "", "", irina, medarbejder);
        Controller.registrerPåfyldning(LocalDate.of(2022, 3, 12), 50, 63, fad3, nm2);
        Controller.registrerPåfyldning(LocalDate.of(2022, 3, 12), 75, 63, fad3, nm3);
        Controller.registrerPåfyldning(LocalDate.of(2022, 3, 14), 150, 63, fad4, nm2);

        Blanding tredje = Controller.opretBlanding(LocalDate.of(2026, 11, 20), "Tredje udgivelse", 48, 40,
                "Begravet dal", "Single malt fra et bourbonfad og et sherryfad");
        Controller.tilføjFadTilBlanding(tredje, fad3, 125);
        Controller.tilføjFadTilBlanding(tredje, fad4, 100);
        Controller.opretWhisky(tredje, LocalDate.of(2026, 11, 22), 20, 0.7);
    }
}