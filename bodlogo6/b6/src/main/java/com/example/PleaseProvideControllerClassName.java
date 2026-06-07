package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PleaseProvideControllerClassName {

    @FXML
    private TextField txtInput;

    @FXML
    private TextField txtResult;

    @FXML
    void bodohNiilber(ActionEvent event) {
        String rawInput = txtInput.getText();

        if (rawInput.contains(" ") || rawInput.contains("\n") || rawInput.contains("\r")) {
            txtResult.setText("aldaatai ugugdul");
            return;
        }

        if (rawInput.isEmpty()) {
            txtResult.setText("ta too oruulna uu");
            return;
        }

        try {
            double parsedDouble = Double.parseDouble(rawInput);
            
            if (parsedDouble != (int) parsedDouble) {
                txtResult.setText("natural too oruulna uu");
                return;
            }

            int n = (int) parsedDouble;

            if (n <= 0) {
                txtResult.setText("natural too oruulna uu");
                return;
            }

            if (rawInput.length() >= 7) {
                txtResult.setText("too heterhii ih baina");
                return;
            }

            long sum = ((long) n * (n + 1)) / 2;
            txtResult.setText(String.valueOf(sum));

        } catch (NumberFormatException e) {
            txtResult.setText("ta too oruulna uu");
        }
    }
}
