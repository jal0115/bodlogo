package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PleaseProvideControllerClassName {

    @FXML
    private TextField txtP;

    @FXML
    private TextField txtAp;

    @FXML
    private TextField txtQ;

    @FXML
    private TextField txtAq;

    @FXML
    private TextField txtN;

    @FXML
    private TextField txtNResult;

    @FXML
    void bodohN(ActionEvent event) {
        int p = Integer.parseInt(txtP.getText());
        double ap = Double.parseDouble(txtAp.getText());
        int q = Integer.parseInt(txtQ.getText());
        double aq = Double.parseDouble(txtAq.getText());
        int n = Integer.parseInt(txtN.getText());

        if (p == q) {
            txtNResult.setText("Aldaatai ogogdol");
            return;
        }

        double d = (aq - ap) / (q - p);
        double result = ap + (n - p) * d;

        txtNResult.setText(String.valueOf(result));
    }
}
