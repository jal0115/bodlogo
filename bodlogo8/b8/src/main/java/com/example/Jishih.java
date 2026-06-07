package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class Jishih {

    @FXML
    private TextField txtInput;

    @FXML
    private TextField txtResult;

    @FXML
    void jishihTwo(ActionEvent event) {
        String rawInput = txtInput.getText().trim();

        if (rawInput.isEmpty()) {
            txtResult.setText("алдаатай өгөгдөл");
            return;
        }

        String[] parts = rawInput.split("\\s+");

        if (parts.length != 2) {
            txtResult.setText("алдаатай өгөгдөл");
            return;
        }

        try {
            double num1 = Double.parseDouble(parts[0]);
            double num2 = Double.parseDouble(parts[1]);

            if (num1 == (int) num1 && num2 == (int) num2) {
                int n1 = (int) num1;
                int n2 = (int) num2;
                txtResult.setText(String.valueOf(Math.min(n1, n2)));
            } else {
                txtResult.setText(String.valueOf(Math.min(num1, num2)));
            }

        } catch (NumberFormatException e) {
            txtResult.setText("алдаатай өгөгдөл");
        }
    }
}
