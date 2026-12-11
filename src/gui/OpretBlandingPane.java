package gui;

import controller.Controller;

import javafx.scene.control.*;
import javafx.util.StringConverter;
import model.Blanding;
import model.Fad;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class OpretBlandingPane extends FormularLeaf {
    //navn, dato, alkoholprocent, vandKilde, vandLiter og beskrivelse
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
    // fad -> antal liter fra fadet
    private Map<Fad, Double> valgteFade = new LinkedHashMap<>();


    public OpretBlandingPane() {
        initContent();
    }

    private void initContent() {
        //Overskrift
        Label lblOverskrift = opretOverskrift("Opret blanding");
        add(lblOverskrift, 0, 0);

        //Labels for navn, dato, alkoholprocent, vandKilde, vandLiter og beskrivelse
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
        Label lblBlandFade = opretOverskrift("Vælg fadindhold til blanding");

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
        add(lblBlandFade, 6, 0, 4, 1);


        // TextFields, DatePicker og TextArea for navn, dato, alkoholprocent, vandkilde, vandliter og beskrivelse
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


        opdater();
    }

    @Override
    public void opdater() {
        updateFadComboBox();
    }

    public void updateOpretKnap() {
        btnOpretBlanding.setDisable(erTom(txfNavn) || erTom(dpDato) || erTom(txfAlkoProcent)
                || valgteFade.isEmpty() || (!erTom(txfVandKilde) && erTom(txfVandLiter)));
    }

    private void updateFadComboBox() {
        cbFad1.getItems().clear();
        for (Fad fad : Controller.getFade()) {
            if (Controller.beregnLiterTilbageFad(fad) > 0) {
                cbFad1.getItems().add(fad);
            }
        }

    }

    private void updateTilføjedeFadeListView() {
        lvwTilføjedeFade.getItems().clear();

        for (Fad fad : valgteFade.keySet()) {
            double antalLiter = valgteFade.get(fad);

            lvwTilføjedeFade.getItems().add("Fad-ID: " + fad.getFadId() + "  -  " + antalLiter + " liter");
        }
        updateOpretKnap();
    }

    private void updateSamletLiter() {
        double samletLiter = 0;

        for (double antalLiter : valgteFade.values()) {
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
        if (erTom(cbFad1) || erTom(txfAntalLiter)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        Double antalLiter = læsDecimaltal(txfAntalLiter, "Antal liter fra fad");
        if (antalLiter == null) {
            return;
        }
        if (antalLiter <= 0) {
            GuiAlert.visFejl("Ugyldigt antal liter",
                    "Antal liter skal være større end 0");
            return;
        }

        //kan ikke tage mere, end der er tilbage
        Fad fad = cbFad1.getValue();
        double literTilbage = Controller.beregnLiterTilbageFad(fad);
        if (antalLiter > literTilbage) {
            GuiAlert.visFejl("Utilstrækkeligt indhold",
                    "Fadet har kun " + literTilbage + " liter tilbage");
            return;
        }
        valgteFade.put(fad, antalLiter);
        updateTilføjedeFadeListView();
        updateSamletLiter();
        ryd(cbFad1);
        ryd(txfAntalLiter);
    }

    public void opretAction() {
        if (erTom(dpDato) || erTom(txfNavn) || erTom(txfAlkoProcent)) {
            GuiAlert.visUdfyldAlleFelter();
            return;
        }

        Double alkoProcent = læsDecimaltal(txfAlkoProcent, "Alkoholprocent");
        if (alkoProcent == null) {
            return;
        }

        //uden vandkilde = intet vand
        double vandLiter = 0;
        String vandkilde = txfVandKilde.getText().trim();
        if (!vandkilde.isBlank()) {
            Double literVand = læsDecimaltal(txfVandLiter, "Antal liter vand");
            if (literVand == null) {
                return;
            }
            vandLiter = literVand;
        }

        if (valgteFade.isEmpty()) {
            GuiAlert.visInfo("Ingen fade tilføjet", "Du skal tilføje mindst ét fad til blandingen");
            return;
        }

        LocalDate dato = dpDato.getValue();
        String navn = txfNavn.getText().trim();
        String beskrivelse = txaBeskrivelse.getText().trim();

        //fadene tjekkes, før blandingen gemmes
        for (Fad fad : valgteFade.keySet()) {
            if (!fad.erKlarTilTapning(dato)) {
                GuiAlert.visFejl("Blanding kunne ikke oprettes",
                        "Fad nr. " + fad.getFadId() + " har ikke lagret i mindst 3 år");
                return;
            }
        }

        try {
            Blanding blanding = Controller.opretBlanding(dato, navn, alkoProcent,
                    vandLiter, vandkilde, beskrivelse);

            for (Fad fad : valgteFade.keySet()) {
                Controller.tilføjFadTilBlanding(blanding, fad, valgteFade.get(fad));
            }

        } catch (IllegalArgumentException e) {
            GuiAlert.visFejl("Blanding kunne ikke oprettes", e.getMessage());
            return;
        }

        ryd(dpDato);
        ryd(txfNavn);
        ryd(txfAlkoProcent);
        ryd(txfVandLiter);
        ryd(txfVandKilde);
        ryd(txaBeskrivelse);

        valgteFade.clear();

        updateTilføjedeFadeListView();
        updateFadComboBox();
        updateSamletLiter();
    }
}
