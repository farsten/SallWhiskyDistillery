package gui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Fad;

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
        Label lblLiterPrFad = new Label("Antal liter pr. fad");
        add(lblBlandingID,0,1);
        add(lblNavn,2,1);
        add(lblDato,0,3);
        add(lblAlkoProcent,2,3);
        add(lblVandKilde, 0, 5);
        add(lblLiterVand, 2,5);
        add(lblBeskrivelse, 0,7);
        add(lblFade,4,1);
        add(lblLiterPrFad,4,3,2,1);

        // TextFields, DatePicker og TextArea for blandingID, navn, dato, alkoholprocent, vandkilde, vandliter og beskrivelse
        txfBlandingID = new TextField();
        txfNavn = new TextField();
        dpDato = new DatePicker();
        txfAlkoProcent = new TextField();
        txfVandKilde = new TextField();
        txfVandLiter = new TextField();
        txaBeskrivelse = new TextArea();
        cbFad1 = new ComboBox<>();
        txfAntalLiter = new TextField();

        add(txfBlandingID, 0,2);
        add(txfNavn, 2,2);
        add(dpDato, 0,4);
        add(txfAlkoProcent, 2,4);
        add(txfVandKilde,0,6);
        add(txfVandLiter, 2,6);
        add(txaBeskrivelse,0,8,3,2);
        txaBeskrivelse.setPrefSize(400,150);
        add(cbFad1, 4,2);
        cbFad1.setPrefWidth(200);
        add(txfAntalLiter,4,4);


        //Button for tilføjelse af fad og for oprettelse
        Button btnTilføjFad = new Button("Tilføj");
        add(btnTilføjFad,10,4);
        Button btnOpretBlanding = new Button("Opret");
        add(btnOpretBlanding,10,10);

    }
    public void tilføjAction(){
        Fad fad = cbFad1.getValue();
        String antalLiterTekst = txfAntalLiter.getText().trim();
        int antalLiter;

        if(cbFad1 == null || antalLiterTekst.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Manglende information");
            alert.setHeaderText("Husk at udfylde alle felter");
            alert.setContentText("Udfyld felterne fad og antal liter");
            alert.showAndWait();
            return;
        }
        try{
            antalLiter = Integer.parseInt(antalLiterTekst);
        } catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("'Antal liter' skal være et tal");

            alert.showAndWait();
            return;
        }

    }
}
