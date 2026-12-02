package gui;

import controller.Controller;
import javafx.application.Application;
import model.*;

import java.time.LocalDate;

public class App {
    void main() {
        initStorage();
        Application.launch(SystemGui.class);
    }

    private void initStorage() {


        Mark mark = Controller.opretMark(1, "Stadsgård");
        MaltBatch maltBatch = Controller.opretMaltBatch(1, "Evergreen", LocalDate.of(2020, 8, 15), mark);
        Medarbejder medarbejder = Controller.opretMedarbejder(1, "Snævar");
//
        Lager lager = Controller.opretLager(1, "Sall", 100);
        Controller.opretReol(lager, 3, 2, 2);
        Fad fad = Controller.opretFad(65, 130, "Casknolia", "Sherry");
        Fad fad1 = Controller.opretFad(66, 130, "Casknolia", "Bourbon");
        Controller.placerFad(fad, lager, 3, 2, 1);
        Controller.placerFad(fad1, lager, 3, 2, 2);
//
        Destillering d = Controller.registrerDestillering(LocalDate.of(2021, 2, 20),
                LocalDate.of(2021, 2, 22), 400, 68.5, "", "", maltBatch, medarbejder);
        Controller.registrerPåfyldning(1, LocalDate.of(2021, 2, 28), 100, 63, fad, d);
        Controller.registrerPåfyldning(2, LocalDate.of(2021, 2, 28), 100, 63, fad1, d);
        Blanding b = Controller.opretBlanding(1, LocalDate.of(2026, 11, 1), "Første udgivelse", 50, 52.2, "Begravet dal", "");
        Controller.tilføjFadTilBlanding(b, fad, 100);
        Blanding c = Controller.opretBlanding(2, LocalDate.of(2026, 11, 1), "Anden udgivelse", 50, 52.2, "Begravet dal", "");
        Controller.tilføjFadTilBlanding(c, fad1, 100);
//
        Controller.opretWhisky(c, LocalDate.of(2026, 11, 1), 5, 0.7);
        IO.println(Controller.visWhiskyHistorik(1));
    }


}
