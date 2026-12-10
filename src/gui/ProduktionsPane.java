package gui;

import javafx.scene.control.*;

public class ProduktionsPane extends TabPane {

    public ProduktionsPane() {
        initContent();
    }

    private void initContent() {

        // UNDERFANER

        Tab markOgMaltTab = new Tab("Registrér mark og maltbatch");
        Tab medarbejderTab = new Tab("Opret medarbejder");
        Tab destilleringTab = new Tab("Registrér destillering");

        getTabs().addAll(markOgMaltTab, medarbejderTab, destilleringTab);

        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);

        getSelectionModel().select(markOgMaltTab);

        // INDHOLD I UNDERFANERNE
        RegistrérMarkOgMaltPane maltPane = new RegistrérMarkOgMaltPane();
        markOgMaltTab.setContent(maltPane);

        //Efter oprettelse af mark, fremgår ny mark i comboBox på markOgMaltTab
        markOgMaltTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                maltPane.updateVælgMarkComboBox();
            }
        });

        OpretMedarbejderPane opretMedarbejderPane = new OpretMedarbejderPane();
        medarbejderTab.setContent(opretMedarbejderPane);


        RegistrérDestilleringsPane destilleringsPane = new RegistrérDestilleringsPane();
        destilleringTab.setContent(destilleringsPane);

        //Efter oprettelse af maltbatch, fremgår nyt maltbatch i destilleringsTab
        destilleringTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                destilleringsPane.updateMaltBatchComboBox();
            }
        });
        destilleringTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if (isSelected) {
                destilleringsPane.updateDestilleringsAnsvarlig();
            }
        });

        // STYLING
        farverPåTabs(markOgMaltTab);
        farverPåTabs(medarbejderTab);
        farverPåTabs(destilleringTab);
    }

    private void farverPåTabs(Tab tab) {

        Label label = new Label(tab.getText());
        tab.setText(null);
        tab.setGraphic(label);

        if (tab.isSelected()) {
            label.setStyle("-fx-font-weight: bold;" + "-fx-text-fill: #B96F49;"
            );
        } else {
            label.setStyle("-fx-font-weight: normal;" + "-fx-text-fill: black;");
        }

        tab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
                    if (isSelected) {
                        label.setStyle("-fx-font-weight: bold;" + "-fx-text-fill: #B96F49;");
                    } else {
                        label.setStyle("-fx-font-weight: normal;" + "-fx-text-fill: black;");
                    }
                }
        );
    }
}

