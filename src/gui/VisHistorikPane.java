package gui;

import controller.Controller;
import javafx.scene.control.*;

public class VisHistorikPane extends FormularLeaf {

    TextField txfWhiskyID;
    TextArea txaHistorik;

    public VisHistorikPane() {
        initContent();
    }

    private void initContent() {
        //overskrift
        Label lblHistorik = opretOverskrift("Vis whiskyhistorik");
        add(lblHistorik, 0, 0);

        //Labels for whisky-id og historik
        Label lblVælgWhisky = new Label("Angiv whisky-ID");
        add(lblVælgWhisky, 0, 2);

        Label lblHistorikTxa = new Label("Produktets historik");
        add(lblHistorikTxa, 0, 4);

        //TextField for indtast whisky-id
        txfWhiskyID = new TextField();
        add(txfWhiskyID, 0, 3, 1, 1);

        //TextArea for historik
        txaHistorik = new TextArea();
        add(txaHistorik, 0, 5, 2, 7);
        txaHistorik.setPrefWidth(400);
        txaHistorik.setEditable(false);

        Button btnVisHistorik = new Button("Vis historik");
        add(btnVisHistorik, 1, 3);
        btnVisHistorik.setOnAction(event -> visHistorikAction());

    }

    @Override
    public void opdater() {
    }

    public void visHistorikAction() {
        if (erTom(txfWhiskyID)) {
            GuiAlert.visInfo("Husk at udfylde feltet", "Udfyld whisky-ID");
            return;
        }
        Integer id = læsHeltal(txfWhiskyID, "Whisky-ID");
        if (id == null) {
            return;
        }
        try {
            String historik = Controller.visWhiskyHistorik(id);
            txaHistorik.setText(historik);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Historikken kunne ikke vises", e.getMessage());
        }
    }
}
