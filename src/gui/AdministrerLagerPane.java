package gui;

import controller.Controller;
import javafx.scene.control.*;
import model.Lager;

public class AdministrerLagerPane extends FormularLeaf {

    TextField txfAdresse;
    TextField txfReoler;
    TextField txfHylder;
    TextField txfPladser;
    ComboBox<Lager> cbLagre;
    ListView<Lager> lvwLagre;

    public AdministrerLagerPane() {
        initContent();
    }

    private void initContent() {
        //Overskrift
        Label lblOpretLager = opretOverskrift("Opret lager");
        add(lblOpretLager, 0, 0, 2, 1);

        //Labels for adresse, antal reoler, antal hylder pr. reol og antal pladser pr. hylde
        Label lblAdresse = new Label("Adresse   (*)");
        Label lblReoler = new Label("Antal reoler til lageret   (*)");
        Label lblHylderPrReol = new Label("Antal hylder pr. reol   (*)");
        Label lblPladserPrHylde = new Label("Antal pladser pr. hylde   (*)");
        Label lblTilføjReolTilLager = opretOverskrift("Tilføj reoler til et lager");
        Label lblVælgLager = new Label("Vælg lager   (*)");
        add(lblTilføjReolTilLager, 0, 4, 3, 1);
        add(lblVælgLager, 0, 6);
        add(lblAdresse, 0, 1);
        add(lblReoler, 0, 8);
        add(lblHylderPrReol, 2, 8);
        add(lblPladserPrHylde, 0, 10);

        //TextFields for ovenstående
        txfAdresse = new TextField();
        txfReoler = new TextField();
        txfHylder = new TextField();
        txfPladser = new TextField();
        cbLagre = new ComboBox<>();
        add(txfAdresse, 0, 2, 3, 1);
        add(txfReoler, 0, 9);
        add(txfHylder, 2, 9);
        add(txfPladser, 0, 11);
        add(cbLagre, 0, 7, 1, 1);
        cbLagre.setPrefWidth(200);


        //button for oprettelse af lager og tilføjelse af reol
        Button btnOpret = new Button("Opret");
        add(btnOpret, 3, 2);
        btnOpret.setOnAction(event -> opretAction());

        Button btnTilføjReol = new Button("Tilføj reol");
        add(btnTilføjReol, 3, 9);
        btnTilføjReol.setOnAction(event -> tilføjReolAction());

        //Label og ListView over allerede oprettede lagre
        Label lblOprettedeLagre = opretOverskrift("Oprettede lagre");
        add(lblOprettedeLagre, 5, 0);
        lvwLagre = new ListView<>();
        add(lvwLagre, 5, 1, 4, 11);
        lvwLagre.setPrefSize(500, 300);
        opdater();
    }

    @Override
    public void opdater() {
        updateListViewLagre();
        updateLagerComboBox();
    }

    private void updateListViewLagre() {
        lvwLagre.getItems().setAll(Controller.getLagre());
    }

    private void updateLagerComboBox() {
        cbLagre.getItems().setAll(Controller.getLagre());
    }

    public void tilføjReolAction() {
        if (erTom(cbLagre) || erTom(txfReoler) || erTom(txfHylder) || erTom(txfPladser)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        Integer antalReoler = læsHeltal(txfReoler, "Antal reoler til lageret");
        if (antalReoler == null) {
            return;
        }
        Integer antalHylder = læsHeltal(txfHylder, "Antal hylder pr. reol");
        if (antalHylder == null) {
            return;
        }
        Integer antalPladser = læsHeltal(txfPladser, "Antal pladser pr. hylde");
        if (antalPladser == null) {
            return;
        }
        if (antalReoler <= 0 || antalHylder <= 0 || antalPladser <= 0) {
            GuiAlert.visFejl("Ugyldig indtastning",
                    "Antal reoler, hylder og pladser skal være større end 0");
            return;
        }

        Lager lager = cbLagre.getValue();
        try {
            int næsteReolNr = lager.getHøjesteReolNr() + 1;

            for (int i = 0; i < antalReoler; i++) {
                Controller.opretReol(lager, næsteReolNr + i, antalHylder, antalPladser);
            }

        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Reoler kunne ikke oprettes", e.getMessage());
            return;
        }
        updateListViewLagre();
        updateLagerComboBox();
        ryd(txfPladser);
        ryd(txfHylder);
        ryd(txfReoler);
        ryd(cbLagre);
    }

    public void opretAction() {
        if (erTom(txfAdresse)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }
        try {
            Controller.opretLager(txfAdresse.getText().trim());
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Lager kunne ikke oprettes", e.getMessage());
            return;
        }
        updateListViewLagre();
        updateLagerComboBox();
        ryd(txfAdresse);

    }
}
