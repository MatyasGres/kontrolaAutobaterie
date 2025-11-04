package gres.kontrolaautobaterie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Label lblvnitrniodpor;

    @FXML
    private TextField napeti1;

    @FXML
    private TextField napeti2;

    @FXML
    private TextField proud1;

    @FXML
    private TextField proud2;

    @FXML
    void OnBtnSpocitej(ActionEvent event) {
        lblvnitrniodpor.setText("zatím nic\r\n ale ohmuv zakon je R = R * I");
    }

}
