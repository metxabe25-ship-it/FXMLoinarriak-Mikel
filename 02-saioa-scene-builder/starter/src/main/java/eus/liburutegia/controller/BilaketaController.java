package eus.liburutegia.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class BilaketaController {

    @FXML
    private ToggleGroup formatuaDP;

    @FXML
    private Button bilatubtn;

    @FXML
    private RadioButton digitalarb;

    @FXML
    private CheckBox eskuragarrichk;

    @FXML
    private Button garbitubtn;

    @FXML
    private ComboBox<String> generoacmb;

    @FXML
    private RadioButton papereanrb;

    @FXML
    private TextField testuatxt;

    @FXML
    private Label urtealbl;

    @FXML
    private Slider urteasld;

    @FXML
    private Label mezualbl;

    @FXML
    void bilatu(ActionEvent event) {
        String esku;
        String testua = testuatxt.getText();
        String generoa = generoacmb.getValue();
        String urtea = urtealbl.getText();
        String formatua = ((RadioButton) formatuaDP.getSelectedToggle()).getText();
        boolean eskuragarria = eskuragarrichk.isSelected();
        if(eskuragarria) {  esku = "Eskuragarri";
        }else{  esku = "Ez dago eskuragarri";}
        mezualbl.setText("Bilatzen: "+ testua +" | "+ generoa +" | "+ urtea +"-tik | "+ formatua +" | "+ esku );
    }

    @FXML
    void garbitu(ActionEvent event) {
        testuatxt.clear();
        generoacmb.getSelectionModel().selectFirst();
        urteasld.setValue(2000);
        papereanrb.setSelected(true);
        eskuragarrichk.setSelected(false);
        mezualbl.setText("");
    }

    @FXML
    private void initialize() {
        generoacmb.getItems().addAll(
                "Guztiak",
                "Eleberria",
                "Poesia",
                "Komedia",
                "Fiksioa"
        );

        generoacmb.setValue("Guztiak");

        urtealbl.setText(String.valueOf((int) urteasld.getValue()));

        urteasld.valueProperty().addListener((observable, zaharra, berria) -> {
            urtealbl.setText(String.valueOf(berria.intValue()));
        });
    }


}
