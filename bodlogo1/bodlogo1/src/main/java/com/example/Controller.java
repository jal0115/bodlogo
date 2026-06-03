package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label urjverResult;

    @FXML
    private TextField userInput;

    @FXML
    private void bodohAction() {
        try {
            String text = userInput.getText().trim();
            int number = Integer.parseInt(text);

            if (number >= 10 && number <= 99) {
                int aravt = number / 10;
                int negj = number % 10;
                int urjver = aravt * negj;
                
                urjverResult.setText(String.valueOf(urjver));
            } else {
                urjverResult.setText("Алдаа!");
            }
        } catch (NumberFormatException e) {
            urjverResult.setText("Алдаа!");
        }
    }
}
