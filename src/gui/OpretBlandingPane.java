package gui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class OpretBlandingPane extends GridPane {
    //blandingID, navn, dato, alkoholprocent, vandKilde, vandLiter og beskrivelse
    TextField txfBlandingID;
    TextField txfNavn;
    DatePicker dpDato;
    TextField txfAlkoProcent;
    TextField txfVandKilde;
    TextField txfVandLiter;
    TextArea txaBeskrivelse;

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
        add(lblBlandingID,0,1);
        add(lblNavn,2,1);
        add(lblDato,0,3);
        add(lblAlkoProcent,2,3);
        add(lblVandKilde, 0, 5);
        add(lblLiterVand, 2,5);
        add(lblBeskrivelse, 0,7);

        // TextFields, DatePicker og TextArea for blandingID, navn, dato, alkoholprocent, vandkilde, vandliter og beskrivelse
        txfBlandingID = new TextField();
        txfNavn = new TextField();
        dpDato = new DatePicker();
        txfAlkoProcent = new TextField();
        txfVandKilde = new TextField();
        txfVandLiter = new TextField();
        txaBeskrivelse = new TextArea();
        add(txfBlandingID, 0,2);
        add(txfNavn, 2,2);
        add(dpDato, 0,4);
        add(txfAlkoProcent, 2,4);
        add(txfVandKilde,0,6);
        add(txfVandLiter, 2,6);
        add(txaBeskrivelse,0,8,3,2);
        txaBeskrivelse.setPrefSize(400,150);

        //Button for oprettelse
        Button btnOpretBlanding = new Button("Opret");
        add(btnOpretBlanding,4,10);

    }
}
