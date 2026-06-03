package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PleaseProvideControllerClassName {

    @FXML
    private TextField honogTime;

    @FXML
    private TextField timeTime;

    @FXML
    private TextField txtTime;

    @FXML
    void tootsohTime(ActionEvent event) {
        try {
            String text = txtTime.getText().trim();
            int totalHours = Integer.parseInt(text);

            if (totalHours >= 0) {
                int honog = totalHours / 24;
                int tsag = totalHours % 24;

                honogTime.setText(String.valueOf(honog));
                timeTime.setText(String.valueOf(tsag));
            } else {
                honogTime.setText("Алдаа!");
                timeTime.setText("Алдаа!");
            }
        } catch (NumberFormatException e) {
            honogTime.setText("Алдаа!");
            timeTime.setText("Алдаа!");
        }
    }

}
