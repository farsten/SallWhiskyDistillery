package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class VisHistorikPane extends GridPane {

    TextField txfWhiskyID;
    TextArea txaHistorik;

    public VisHistorikPane() {
        initContent();
    }

    private void initContent() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        //overskrift
        Label lblHistorik = new Label("Vis whiskyhistorik");
        add(lblHistorik, 0, 0);
        // Overskriftens farve, tykkelse og størrelse
        lblHistorik.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //Labels for Vælg whiskuprodukt, indtast produkt-id, historik
        Label lblVælgWhisky = new Label("Vælg whiskyprodukt ud fra whisky-ID");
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

    public void visHistorikAction() {
        String idTekst = txfWhiskyID.getText().trim();
        int id;

        if (idTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde feltet");
            alert.setContentText("Udfyld whisky-ID");

            alert.showAndWait();
            return;
        }
        try {
            id = Integer.parseInt(idTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'mark-ID' skal være tal");

            alert.showAndWait();
            return;
        }
        try {
            String historik = Controller.visWhiskyHistorik(id);
            txaHistorik.setText(historik);
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("Historikken kunne ikke vises");
            alert.setContentText(e.getMessage());

            alert.showAndWait();
        }
    }
}
