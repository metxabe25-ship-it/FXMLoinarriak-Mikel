package eus.liburutegia.controller;

import eus.liburutegia.Pantaila;
import eus.liburutegia.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LiburuFormController {

    // Eremuen izenak FXMLko fx:id-ekin bat etorri behar dira. Aldaketak
    @FXML private TextField izenburuaField;
    @FXML private TextField egileaField;
    @FXML private TextField urteaField;
    @FXML private Label mezuaLabel;

    // FXMLLoaderrek deitzen du, eremu guztiak injektatu ondoren.
    @FXML
    private void initialize() {
        mezuaLabel.setText("Bete datuak eta sakatu Gorde.");
    }

    // FXMLan: onAction="#gorde". Aldaketak
    @FXML
    private void gorde() throws IOException {
        String mezua = "Gordeta: " + izenburuaField.getText()
                + " (" + egileaField.getText()
                + ", " + urteaField.getText() + ")";

        BilaketaController controller =
                (BilaketaController) SceneManager.aldatu(Pantaila.BILAKETA);

        controller.mezuaErakutsi(mezua);
    }

    @FXML
    private void atzera() throws IOException {
        SceneManager.aldatu(Pantaila.BILAKETA);
    }
}
