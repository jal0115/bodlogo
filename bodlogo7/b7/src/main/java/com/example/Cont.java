package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Cont {

    @FXML
    private Button btnBodoh;

    @FXML
    private TextField txtInput;

    @FXML
    private TextField txtResult;

    @FXML
    void bodohNiilber(ActionEvent event) {
        String rawInput = txtInput.getText();

        if (rawInput.contains(" ") || rawInput.contains("\n") || rawInput.contains("\r")) {
            txtResult.setText("алдаатай өгөгдөл");
            return;
        }

        if (rawInput.isEmpty()) {
            txtResult.setText("алдаатай өгөгдөл");
            return;
        }

        try {
            double parsedDouble = Double.parseDouble(rawInput);
            
            if (parsedDouble != (int) parsedDouble) {
                txtResult.setText("алдаатай өгөгдөл");
                return;
            }

            int n = (int) parsedDouble;

            if (n < 1 || n > 50) {
                txtResult.setText("алдаатай өгөгдөл");
                return;
            }

            long answer = 1;
            for (int i = 1; i <= 5; i++) {
                answer = answer * (n + i) / i;
            }

            txtResult.setText(String.valueOf(answer));

        } catch (NumberFormatException e) {
            txtResult.setText("алдаатай өгөгдөл");
        }
    }
}
