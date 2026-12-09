package gui;

import controller.Controller;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;
import model.Blanding;
import model.Fad;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class OpretBlandingPane extends GridPane {
    //blandingID, navn, dato, alkoholprocent, vandKilde, vandLiter og beskrivelse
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
    ComboBox<String> cbFadType;
    private Button btnOpretBlanding;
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
        Label lblNavn = new Label("Navn   (*)");
        Label lblDato = new Label("Dato for blanding   (*)");
        Label lblAlkoProcent = new Label("Alkoholprocent   (*)");
        Label lblVandKilde = new Label("Vandkilde");
        Label lblLiterVand = new Label("Antal liter");
        Label lblBeskrivelse = new Label("Beskrivelse");
        Label lblFade = new Label("Vælg fad   (*)");
        Label lblLiterPrFad = new Label("Antal liter fra fad   (*)");
        Label lblValgteFade = new Label("Tilføjede fade");
        lblValgteFade.setStyle("-fx-font-weight: bold;");
        lblSamletLiter = new Label("Samlet: 0 liter");
        Label lblBlandFade = new Label("Vælg fadindhold til blanding");

        add(lblNavn, 0, 1);
        add(lblDato, 0, 3);
        add(lblAlkoProcent, 2, 3);
        add(lblVandKilde, 0, 5);
        add(lblLiterVand, 2, 5);
        add(lblBeskrivelse, 0, 7);
        add(lblFade, 6, 1);
        add(lblLiterPrFad, 6, 3, 2, 1);
        add(lblValgteFade, 6, 5);
        add(lblSamletLiter, 6, 11);
        add(lblBlandFade,6,0,4,1);
        lblBlandFade.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;" + "-fx-font-size: 18px;");


        // TextFields, DatePicker og TextArea for blandingID, navn, dato, alkoholprocent, vandkilde, vandliter og beskrivelse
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
                return "Fad-ID: " + fad.getFadId() + ", indeholder: " + Controller.beregnLiterTilbageFad(fad) + " liter";
            }

            @Override
            public Fad fromString(String string) {
                return null;
            }
        });
        txfAntalLiter = new TextField();
        lvwTilføjedeFade = new ListView<>();
        cbFadType = new ComboBox<>();
        add(txfNavn, 0, 2, 3, 1);
        add(dpDato, 0, 4);
        add(txfAlkoProcent, 2, 4);
        add(txfVandKilde, 0, 6);
        add(txfVandLiter, 2, 6);

        add(txaBeskrivelse, 0, 8, 3, 3);
        txaBeskrivelse.setPrefSize(400, 300);
        add(cbFad1, 6, 2);
        cbFad1.setPrefWidth(200);
        add(txfAntalLiter, 6, 4);
        add(lvwTilføjedeFade, 6, 6, 2, 5);
        lvwTilføjedeFade.setPrefSize(200, 250);
        txfVandLiter.setDisable(true);

        txfVandKilde.textProperty().addListener((obs, oldValue, newValue) -> {
            txfVandLiter.setDisable(newValue.trim().isEmpty());
        });
        //Button for tilføjelse af fad, fjernelse af fad og for oprettelse
        Button btnTilføjFad = new Button("Tilføj fad");
        add(btnTilføjFad, 12, 4);
        btnTilføjFad.setOnAction(event -> tilføjAction());

        Button btnFjern = new Button("Fjern fad");
        add(btnFjern, 12, 6);
        btnFjern.setOnAction(event -> fjernAction());

        btnOpretBlanding = new Button("Opret");
        add(btnOpretBlanding, 12, 11);
        btnOpretBlanding.setDisable(true);

        /*Listeners der holder øje med om felterne er udfyldte. Når de er, aktiveres opret-knappen.
        Tager tilmed højde for, hvis vandkilde udfyldes, men uden at angive liter-antal*/
        txfNavn.textProperty().addListener((obs, oldValue, newValue) -> {
            updateOpretKnap();
        });

        dpDato.valueProperty().addListener((obs, oldValue, newValue) -> {
            updateOpretKnap();
        });

        txfAlkoProcent.textProperty().addListener((obs, oldValue, newValue) -> {
            updateOpretKnap();
        });

        txfVandKilde.textProperty().addListener((obs, oldValue, newValue) -> {
            updateOpretKnap();
        });

        txfVandLiter.textProperty().addListener((obs, oldValue, newValue) -> {
            updateOpretKnap();
        });
        btnOpretBlanding.setOnAction(event -> opretAction());


        updateFadComboBox();
    }

    public void updateOpretKnap() {
        btnOpretBlanding.setDisable(txfNavn.getText().isBlank() || dpDato.getValue() == null || txfAlkoProcent.getText().isBlank()
                || valgteFade.isEmpty() || (!txfVandKilde.getText().isBlank() && txfVandLiter.getText().isBlank()));
    }

    public void updateFadComboBox() {
        cbFad1.getItems().clear();
        for (Fad fad : Storage.getFade()) {
            if (Controller.beregnLiterTilbageFad(fad) > 0) {
                cbFad1.getItems().add(fad);
            }
        }

    }

    private void updateTilføjedeFadeListView() {
        lvwTilføjedeFade.getItems().clear();

        for (Fad fad : valgteFade.keySet()) {
            int antalLiter = valgteFade.get(fad);

            lvwTilføjedeFade.getItems().add("Fad-ID: " + fad.getFadId() + "  -  " + antalLiter + " liter");
        }
        updateOpretKnap();
    }

    private void updateSamletLiter() {
        int samletLiter = 0;

        for (int antalLiter : valgteFade.values()) {
            samletLiter += antalLiter;
        }

        lblSamletLiter.setText("Samlet: " + samletLiter + " liter");
    }

    public void fjernAction() {
        int index = lvwTilføjedeFade.getSelectionModel().getSelectedIndex();

        if (index == -1) {
            return;
        }

        ArrayList<Fad> fade = new ArrayList<>(valgteFade.keySet());

        Fad fad = fade.get(index);

        valgteFade.remove(fad);

        updateTilføjedeFadeListView();
        updateSamletLiter();
    }

    public void tilføjAction() {
        Fad fad = cbFad1.getValue();
        String antalLiterTekst = txfAntalLiter.getText().trim();
        int antalLiter;

        if (fad == null || antalLiterTekst.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne med (*))");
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
        if (antalLiter <= 0) {
            GuiAlert.visFejl("Ugyldigt antal liter",
                    "Antal liter skal være større end 0");
            return;
        }

        if (antalLiter > Controller.beregnLiterTilbageFad(fad)) {
            GuiAlert.visFejl("Utilstrækkeligt indhold",
                    "Fadet indeholder kun " + fad.getIndholdLiter() + " liter");
            return;
        }
        valgteFade.put(fad, antalLiter);
        updateTilføjedeFadeListView();
        updateSamletLiter();
        cbFad1.setValue(null);
        txfAntalLiter.clear();
    }

    public void opretAction() {
        LocalDate dato = dpDato.getValue();
        String navn = txfNavn.getText().trim();
        String alkoProcentTekst = txfAlkoProcent.getText().trim();
        double alkoProcent;
        String vandLiterTekst = txfVandLiter.getText().trim();
        double vandLiter = 0;
        String vandkilde = txfVandKilde.getText().trim();
        String beskrivelse = txaBeskrivelse.getText().trim();


        if (dato == null
                || navn.isEmpty() || alkoProcentTekst.isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle obligatoriske felter");
            alert.setContentText("Udfyld blanding-ID, dato, navn, alkoholprocent og antal liter vand");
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

        if (!vandkilde.isBlank()) {
            try {
                vandLiter = Double.parseDouble(vandLiterTekst);
            } catch (NumberFormatException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("'Antal liter vand' skal være et tal");
                alert.showAndWait();
                return;
            }
        }

        if (valgteFade.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Ingen fade tilføjet");
            alert.setContentText("Du skal tilføje mindst ét fad til blandingen");
            alert.showAndWait();
            return;
        }

        try {
            Blanding blanding = Controller.opretBlanding(dato, navn, alkoProcent,
                    vandLiter, vandkilde, beskrivelse);

            for (Fad fad : valgteFade.keySet()) {
                int antalLiter = valgteFade.get(fad);

                Controller.tilføjFadTilBlanding(blanding, fad, antalLiter);
            }

        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Blanding kunne ikke oprettes", e.getMessage());
            return;
        }

        dpDato.setValue(null);
        txfNavn.clear();
        txfAlkoProcent.clear();
        txfVandLiter.clear();
        txfVandKilde.clear();
        txaBeskrivelse.clear();

        valgteFade.clear();

        updateTilføjedeFadeListView();
        updateFadComboBox();
        updateSamletLiter();
    }
}
