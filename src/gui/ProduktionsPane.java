package gui;

import javafx.scene.control.*;

public class ProduktionsPane extends TabPane {

    public ProduktionsPane() {
        initContent();
    }

    private void initContent() {

        // UNDERFANER

        Tab markOgMaltTab = new Tab("Registrér mark og maltbatch");
        Tab destilleringTab = new Tab("Registrér destillering");

        getTabs().addAll(markOgMaltTab, destilleringTab);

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

        RegistrérDestilleringsPane destilleringsPane = new RegistrérDestilleringsPane();
        destilleringTab.setContent(destilleringsPane);
        destilleringTab.selectedProperty().addListener((obs, oldValue, isSelected) -> {
            if(isSelected) {
                destilleringsPane.updateMaltBatchComboBox();
            }
        });

        // STYLING
        farverPåTabs(markOgMaltTab);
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

