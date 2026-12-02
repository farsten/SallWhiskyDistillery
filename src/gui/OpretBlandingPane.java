package gui;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;
import model.Blanding;
import model.Fad;
import storage.Storage;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class OpretBlandingPane extends GridPane {
    //blandingID, navn, dato, alkoholprocent, vandKilde, vandLiter og beskrivelse
    TextField txfBlandingID;
    TextField txfNavn;
    DatePicker dpDato;
    TextField txfAlkoProcent;
    TextField txfVandKilde;
    TextField txfVandLiter;
    TextArea txaBeskrivelse;
    ComboBox<Fad> cbFad1;
    TextField txfAntalLiter;
    ListView<String> lvwTilføjedeFade;
    Label lblSamletLiter;
    private Map<Fad, Integer> valgteFade = new LinkedHashMap<>();


    public OpretBlandingPane() {
        initContent();
    }

    private void initContent() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        //Overskrift
        Label lblOverskrift = new Label("Opret blanding");
        add(lblOverskrift, 0, 0);
        lblOverskrift.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");

        //Labels for blandingID, navn, dato, alkoholprocent, vandKilde, vandLiter og beskrivelse
        Label lblBlandingID = new Label("Blanding-ID");
        Label lblNavn = new Label("Navn");
        Label lblDato = new Label("Dato for blanding");
        Label lblAlkoProcent = new Label("Alkoholprocent");
        Label lblVandKilde = new Label("Vandkilde");
        Label lblLiterVand = new Label("Antal liter");
        Label lblBeskrivelse = new Label("Beskrivelse");
        Label lblFade = new Label("Vælg fad");
        Label lblLiterPrFad = new Label("Antal liter fra fad");
        Label lblValgteFade = new Label("Tilføjede fade");
        lblValgteFade.setStyle("-fx-font-weight: bold;");
        lblSamletLiter = new Label("Samlet: 0 liter");
        add(lblBlandingID, 0, 1);
        add(lblNavn, 2, 1);
        add(lblDato, 0, 3);
        add(lblAlkoProcent, 2, 3);
        add(lblVandKilde, 0, 5);
        add(lblLiterVand, 2, 5);
        add(lblBeskrivelse, 0, 7);
        add(lblFade, 4, 1);
        add(lblLiterPrFad, 4, 3, 2, 1);
        add(lblValgteFade, 4, 5);
        add(lblSamletLiter, 4, 9);


        // TextFields, DatePicker og TextArea for blandingID, navn, dato, alkoholprocent, vandkilde, vandliter og beskrivelse
        txfBlandingID = new TextField();
        txfNavn = new TextField();
        dpDato = new DatePicker();
        txfAlkoProcent = new TextField();
        txfVandKilde = new TextField();
        txfVandLiter = new TextField();
        txaBeskrivelse = new TextArea();
        cbFad1 = new ComboBox<>();
        cbFad1.setConverter(new StringConverter<Fad>() {
            @Override
            public String toString(Fad fad) {
                if (fad == null) {
                    return "";
                }
                return String.valueOf("Fad-ID: " + fad.getFadId());
            }

            @Override
            public Fad fromString(String string) {
                return null;
            }
        });
        txfAntalLiter = new TextField();
        lvwTilføjedeFade = new ListView<>();
        add(txfBlandingID, 0, 2);
        add(txfNavn, 2, 2);
        add(dpDato, 0, 4);
        add(txfAlkoProcent, 2, 4);
        add(txfVandKilde, 0, 6);
        add(txfVandLiter, 2, 6);
        add(txaBeskrivelse, 0, 8, 3, 2);
        txaBeskrivelse.setPrefSize(400, 150);
        add(cbFad1, 4, 2);
        cbFad1.setPrefWidth(200);
        add(txfAntalLiter, 4, 4);
        add(lvwTilføjedeFade, 4, 6, 2, 3);
        lvwTilføjedeFade.setPrefSize(200, 250);


        //Button for tilføjelse af fad og for oprettelse
        Button btnTilføjFad = new Button("Tilføj");
        add(btnTilføjFad, 10, 4);
        btnTilføjFad.setOnAction(event -> tilføjAction());
        Button btnOpretBlanding = new Button("Opret");
        add(btnOpretBlanding, 10, 10);
        btnOpretBlanding.setOnAction(event -> opretAction());

        updateFadComboBox();
    }

    private void updateFadComboBox() {
        cbFad1.getItems().setAll(Storage.getFade());
    }

    private void updateTilføjedeFadeListView() {
        lvwTilføjedeFade.getItems().clear();

        for (Fad fad : valgteFade.keySet()) {
            int antalLiter = valgteFade.get(fad);

            lvwTilføjedeFade.getItems().add("Fad-ID: " + fad.getFadId() + "  -  " + antalLiter + " liter");
        }
    }

    private void updateSamletLiter() {
        int samletLiter = 0;

        for (int antalLiter : valgteFade.values()) {
            samletLiter += antalLiter;
        }

        lblSamletLiter.setText("Samlet: " + samletLiter + " liter");
    }

    public void tilføjAction() {
        Fad fad = cbFad1.getValue();
        String antalLiterTekst = txfAntalLiter.getText().trim();
        int antalLiter;

        if (fad == null || antalLiterTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne fad og antal liter");
            alert.showAndWait();
            return;
        }

        try {
            antalLiter = Integer.parseInt(antalLiterTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("'Antal liter' skal være et tal");
            alert.showAndWait();
            return;
        }

        valgteFade.put(fad, antalLiter);
        updateTilføjedeFadeListView();
        updateSamletLiter();
        cbFad1.setValue(null);
        txfAntalLiter.clear();
    }

    public void opretAction() {
        String blandingIDTekst = txfBlandingID.getText().trim();
        LocalDate dato = dpDato.getValue();
        String navn = txfNavn.getText().trim();
        int blandingID;
        String alkoProcentTekst = txfAlkoProcent.getText().trim();
        double alkoProcent;
        String vandLiterTekst = txfVandLiter.getText().trim();
        double vandLiter;
        String vandkilde = txfVandKilde.getText().trim();
        String beskrivelse = txaBeskrivelse.getText().trim();

        if (blandingIDTekst.isEmpty() || dato == null || navn.isEmpty() || alkoProcentTekst.isEmpty() || vandLiterTekst.isEmpty() || vandkilde.isEmpty() || beskrivelse.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne whisky-ID, dato, blanding, ml for flaske og antallet af flasker, der skal produceres");
            alert.showAndWait();
            return;
        }
        try {
            blandingID = Integer.parseInt(blandingIDTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'Whisky-ID' skal være et tal");

            alert.showAndWait();
            return;
        }
        try {
            alkoProcent = Double.parseDouble(alkoProcentTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'Alkoholprocenten' skal være et tal");

            alert.showAndWait();
            return;
        }
        try {
            vandLiter = Double.parseDouble(vandLiterTekst);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'Antal liter' skal være et tal");

            alert.showAndWait();
            return;
        }
        if (valgteFade.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Ingen fade tilføjet");
            alert.setContentText("Du skal tilføje mindst ét fad til blandingen");
            alert.showAndWait();
            return;
        }
        Blanding blanding = new Blanding(blandingID, dato, navn,
                alkoProcent, vandLiter, vandkilde, beskrivelse);

        for (Fad fad : valgteFade.keySet()) {
            int antalLiter = valgteFade.get(fad);

            Controller.tilføjFadTilBlanding(blanding, fad, antalLiter);
        }
        txfBlandingID.clear();
        dpDato.setValue(null);
        txfNavn.clear();
        txfAlkoProcent.clear();
        txfVandLiter.clear();
        txfVandKilde.clear();
        txaBeskrivelse.clear();

        valgteFade.clear();

        updateTilføjedeFadeListView();
        updateSamletLiter();

    }
}
