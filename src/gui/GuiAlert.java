package gui;

import javafx.scene.control.Alert;

public class GuiAlert {
    public static void visFejl(String overskrift, String besked) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(overskrift);
        alert.setContentText(besked);
        alert.showAndWait();
    }
}
