package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Fad;
import model.Lager;
import model.Lagerplacering;

import java.util.ArrayList;

public class SøgFadePane extends GridPane {

    TextField txfTidligereIndhold;
    ComboBox<Lager> cbLager;
    ListView<String> lvwResultat;
    Label lblResultat;

    public SøgFadePane() {
        initContent();
    }

    private void initContent() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        Label lblSøgFade = new Label("Søg fade");
        add(lblSøgFade, 0, 0);

        lblSøgFade.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        Label lblTidligereIndhold = new Label("Tidligere indhold, f.eks. sherry");
        Label lblKlarTilTapning = new Label("Fade, der har lagret i mindst 3 år");
        Label lblLager = new Label("Vælg lager");
        lblResultat = new Label("Resultat");
        lblResultat.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");
        add(lblTidligereIndhold, 0, 1);
        add(lblKlarTilTapning, 0, 3);
        add(lblLager, 0, 5);
        add(lblResultat, 5, 0);

        txfTidligereIndhold = new TextField();
        cbLager = new ComboBox<>();
        lvwResultat = new ListView<>();
        add(txfTidligereIndhold, 0, 2);
        add(cbLager, 0, 6);
        cbLager.setPrefWidth(200);
        add(lvwResultat, 5, 1, 3, 10);
        lvwResultat.setPrefSize(500, 400);

        Button btnSøgIndhold = new Button("Søg");
        add(btnSøgIndhold, 1, 2);
        btnSøgIndhold.setOnAction(event -> søgTidligereIndholdAction());

        Button btnKlarTilTapning = new Button("Vis fade klar til tapning");
        add(btnKlarTilTapning, 0, 4);
        btnKlarTilTapning.setOnAction(event -> klarTilTapningAction());

        Button btnLedigePladser = new Button("Vis ledige pladser");
        add(btnLedigePladser, 1, 6);
        btnLedigePladser.setOnAction(event -> ledigePladserAction());

        updateLagerComboBox();
    }

    public void updateLagerComboBox() {
        cbLager.getItems().setAll(Controller.getLagre());
    }
    
    private String fadTekst(Fad fad) {
        return "FadID: " + fad.getFadId() + ", tidligere indhold: " + fad.getTidligereIndhold()
                + ", " + Controller.beregnLiterTilbageFad(fad) + " liter tilbage, " + fad.getPlacering();
    }

    private void visFade(ArrayList<Fad> fade, String overskrift) {
        lvwResultat.getItems().clear();
        for (Fad fad : fade) {
            lvwResultat.getItems().add(fadTekst(fad));
        }
        lblResultat.setText(overskrift + " (" + fade.size() + ")");
    }

    public void søgTidligereIndholdAction() {
        String søgeord = txfTidligereIndhold.getText().trim();

        if (søgeord.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde feltet");
            alert.setContentText("Udfyld tidligere indhold");
            alert.showAndWait();
            return;
        }

        try {
            visFade(Controller.findFadeEfterTidligereIndhold(søgeord), "Fade med tidligere indhold: " + søgeord);
        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Søgningen kunne ikke udføres", e.getMessage());
        }
    }

    public void klarTilTapningAction() {
        visFade(Controller.findFadeKlarTilTapning(), "Fade klar til tapning");
    }

    public void ledigePladserAction() {
        Lager lager = cbLager.getValue();

        if (lager == null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Husk at vælge et lager");
            alert.setContentText("Vælg det lager, du vil se ledige pladser på");
            alert.showAndWait();
            return;
        }

        ArrayList<Lagerplacering> ledige = Controller.findLedigePladser(lager);
        lvwResultat.getItems().clear();
        for (Lagerplacering placering : ledige) {
            lvwResultat.getItems().add(placering.toString());
        }
        lblResultat.setText("Ledige pladser (" + ledige.size() + ")");
    }
}
