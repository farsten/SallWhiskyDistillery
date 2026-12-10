package gui;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

import java.util.ArrayList;

public class FaneComposite extends TabPane implements OpdaterbarComponent {
    //samme rækkefølge som fanerne
    private final ArrayList<OpdaterbarComponent> faneIndhold = new ArrayList<>();

    public FaneComposite() {
        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);
    }

    public void tilføjFane(String titel, OpdaterbarComponent indhold) {
        Tab fane = new Tab();
        Label label = new Label(titel);
        fane.setGraphic(label);
        //alle komponenter er en TabPane eller GridPane
        fane.setContent((Node) indhold);
        visSomValgt(label, false);

        //styling og opdatering ved skift af fane
        fane.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            visSomValgt(label, isSelected);
            if (isSelected) {
                indhold.opdater();
            }
        });

        faneIndhold.add(indhold);
        getTabs().add(fane);

        //første fane vælges automatisk
        visSomValgt(label, fane.isSelected());
    }

    //kun den valgte fane
    @Override
    public void opdater() {
        int valgt = getSelectionModel().getSelectedIndex();
        if (valgt >= 0) {
            faneIndhold.get(valgt).opdater();
        }
    }

    private void visSomValgt(Label label, boolean erValgt) {
        if (erValgt) {
            label.setStyle("-fx-font-weight: bold;" + "-fx-text-fill: #B96F49;");
        } else {
            label.setStyle("-fx-font-weight: normal;" + "-fx-text-fill: black;");
        }
    }
}
