package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class RGB7116Controller {

    @FXML private RadioButton rb5;
    @FXML private RadioButton rb4;
    @FXML private RadioButton rb3;
    @FXML private RadioButton rb2;
    @FXML private TextField resultField;

    private ToggleGroup scoreGroup;

    @FXML
    public void initialize() {
        scoreGroup = new ToggleGroup();
        rb5.setToggleGroup(scoreGroup);
        rb4.setToggleGroup(scoreGroup);
        rb3.setToggleGroup(scoreGroup);
        rb2.setToggleGroup(scoreGroup);
    }

    @FXML
    private void handleConvert() {
        RadioButton selected = (RadioButton) scoreGroup.getSelectedToggle();
        if (selected == null) {
            resultField.setText("Тоо сонгоно уу!");
            return;
        }
        int value = Integer.parseInt(selected.getText());
        String result;
        if (value == 5) result = "Onts";
        else if (value == 4) result = "Sain";
        else if (value == 3) result = "Dund";
        else result = "Muu";

        resultField.setText(result);
    }
}
