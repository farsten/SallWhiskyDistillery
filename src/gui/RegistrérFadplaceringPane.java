package gui;

import controller.Controller;
import javafx.scene.control.*;
import model.Fad;
import model.Lager;
import model.Lagerplacering;

public class RegistrérFadplaceringPane extends FormularLeaf {
    ComboBox<Fad> cbFad;
    ComboBox<Lager> cbLager;
    TextField txfReol;
    TextField txfHylde;
    TextField txfPlads;
    ListView<Lagerplacering> lvwLagerplaceringer;

    public RegistrérFadplaceringPane() {
        initContent();
    }

    private void initContent() {
        //overskrift
        Label lblRegistrérFadplacering = opretOverskrift("Registrér fadplacering");
        add(lblRegistrérFadplacering, 0, 0, 2, 1);

        //Labels for fad, lager, reol, hylde og plads
        Label lblFad = new Label("Vælg fad   (*)");
        Label lblLager = new Label("Vælg lager   (*)");
        Label lblHylde = new Label("Hylde   (*)");
        Label lblReol = new Label("Reol   (*)");
        Label lblPlads = new Label("Plads   (*)");
        Label lblRegistreredePlaceringer = opretOverskrift("Registrerede lagerplaceringer");
        add(lblFad, 0, 1);
        add(lblLager, 0, 3);
        add(lblReol, 0, 5);
        add(lblHylde, 1, 5);
        add(lblPlads, 0, 7);
        add(lblRegistreredePlaceringer, 5, 0);

        //ComboBoxes og tekstfelter for fad, lager, reol, hylde og plads
        cbFad = new ComboBox<>();
        cbLager = new ComboBox<>();
        txfHylde = new TextField();
        txfPlads = new TextField();
        txfReol = new TextField();
        lvwLagerplaceringer = new ListView<>();
        add(cbFad, 0, 2, 2, 1);
        cbFad.setPrefWidth(200);
        add(cbLager, 0, 4, 2, 1);
        cbLager.setPrefWidth(200);
        add(txfReol, 0, 6, 1, 1);
        add(txfHylde, 1, 6);
        add(txfPlads, 0, 8);
        add(lvwLagerplaceringer, 5, 1, 3, 10);

        Button btnRegistrér = new Button("Registrér");
        add(btnRegistrér, 3, 9);
        btnRegistrér.setOnAction(event -> registrérFadplaceringAction());
        opdater();
    }

    @Override
    public void opdater() {
        updateLagerComboBox();
        updateFadComboBox();
        updateFadplaceringListView();
    }

    private void updateFadComboBox() {
        cbFad.getItems().setAll(Controller.getFade());
    }

    private void updateLagerComboBox() {
        cbLager.getItems().setAll(Controller.getLagre());
    }

    private void updateFadplaceringListView() {
        lvwLagerplaceringer.getItems().setAll(Controller.findOptagnePladser());
    }

    public void registrérFadplaceringAction() {
        if (erTom(cbFad) || erTom(cbLager) || erTom(txfReol) || erTom(txfHylde) || erTom(txfPlads)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        Integer reol = læsHeltal(txfReol, "Reol");
        if (reol == null) {
            return;
        }
        Integer hylde = læsHeltal(txfHylde, "Hylde");
        if (hylde == null) {
            return;
        }
        Integer plads = læsHeltal(txfPlads, "Plads");
        if (plads == null) {
            return;
        }

        Fad fad = cbFad.getValue();
        Lager lager = cbLager.getValue();

        try {
            Controller.placerFad(fad, lager, reol, hylde, plads);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Fadplacering kunne ikke registreres", e.getMessage());
            return;
        }

        updateFadplaceringListView();
        ryd(txfReol);
        ryd(txfHylde);
        ryd(txfPlads);
    }
}
