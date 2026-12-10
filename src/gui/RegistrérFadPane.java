package gui;

import controller.Controller;
import javafx.scene.control.*;
import model.Fad;

public class RegistrérFadPane extends FormularLeaf {

    TextField txfKapacitet;
    TextField txfTidligereIndhold;
    TextField txfLeverandør;
    ListView<Fad> lvwFade;


    public RegistrérFadPane() {
        initContent();
    }

    private void initContent() {
        //overskrift
        Label lblRegistrérFad = opretOverskrift("Registrér fad");
        add(lblRegistrérFad, 0, 0);

        //Labels for kapacitet, tidligere indhold og leverandør samt registrerede fade
        Label lblKapacitet = new Label("Kapacitet (liter)   (*)");
        Label lblTidligereIndhold = new Label("Tidligere indhold   (*)");
        Label lblLeverandør = new Label("Leverandør   (*)");
        Label lblRegistreredeFade = opretOverskrift("Registrerede fade");
        add(lblKapacitet, 0, 1);
        add(lblTidligereIndhold, 0, 3);
        add(lblLeverandør, 3, 1);
        add(lblRegistreredeFade, 6, 0);

        //Textfields for kapacitet, tidligere indhold og leverandør samt Listview over fade
        txfKapacitet = new TextField();
        txfTidligereIndhold = new TextField();
        txfLeverandør = new TextField();
        lvwFade = new ListView<>();
        add(txfKapacitet, 0, 2);
        add(txfTidligereIndhold, 0, 4);
        add(txfLeverandør, 3, 2);
        add(lvwFade, 6, 1, 2, 8);
        lvwFade.setPrefSize(500, 500);

        //Button for registrering
        Button btnRegistrér = new Button("Registrér");
        add(btnRegistrér, 4, 7);
        btnRegistrér.setOnAction(event -> registrérFadAction());

        opdater();
    }

    @Override
    public void opdater() {
        updateFadListView();
    }

    private void updateFadListView() {
        lvwFade.getItems().setAll(Controller.getFade());
    }

    public void registrérFadAction() {
        if (erTom(txfKapacitet) || erTom(txfTidligereIndhold) || erTom(txfLeverandør)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        //Controller tager int
        Integer kapacitet = læsHeltal(txfKapacitet, "Kapacitet");
        if (kapacitet == null) {
            return;
        }
        String tidligereIndhold = txfTidligereIndhold.getText().trim();
        String leverandør = txfLeverandør.getText().trim();

        try {
            Controller.opretFad(kapacitet, leverandør, tidligereIndhold);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Fad kunne ikke registreres", e.getMessage());
            return;
        }
        updateFadListView();
        ryd(txfKapacitet);
        ryd(txfLeverandør);
        ryd(txfTidligereIndhold);
    }
}
