package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RGB7120Controller {

    @FXML
    private TextField input1;
    @FXML
    private TextField input2;
    @FXML
    private TextField input3;
    @FXML
    private Label resultLabel;
    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        resultLabel.setText("");
        errorLabel.setText("");
    }

    @FXML
    private void handleCheck() {
        errorLabel.setText("");
        resultLabel.setText("");

        String s1 = input1.getText().trim();
        String s2 = input2.getText().trim();
        String s3 = input3.getText().trim();

        // Хоосон эсэх шалгах
        if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
            showError("Бүх талбарыг бөглөнө үү!");
            return;
        }

        // Натурал тоо эсэх шалгах
        int a, b, c;
        try {
            a = Integer.parseInt(s1);
            b = Integer.parseInt(s2);
            c = Integer.parseInt(s3);
        } catch (NumberFormatException e) {
            showError("Зөвхөн бүхэл тоо оруулна уу! (жишээ: 3 4 5)");
            return;
        }

        // Натурал тоо (эерэг бүхэл) эсэх шалгах
        if (a <= 0 || b <= 0 || c <= 0) {
            showError("Натурал тоо оруулна уу! (1-ээс их)");
            return;
        }

        // Гурвалжин байгуулах боломжтой эсэх
        boolean isTriangle = (a + b > c) && (a + c > b) && (b + c > a);

        if (isTriangle) {
            resultLabel.setText("YES");
            resultLabel.setStyle("-fx-text-fill: #2ecc71; -fx-font-size: 22px; -fx-font-weight: bold;");
        } else {
            resultLabel.setText("NO");
            resultLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 22px; -fx-font-weight: bold;");
        }
    }

    private void showError(String message) {
        errorLabel.setText("⚠ " + message);
        errorLabel.setStyle("-fx-text-fill: #e67e22; -fx-font-size: 13px;");
        resultLabel.setText("");
    }

    @FXML
    private void handleClear() {
        input1.clear();
        input2.clear();
        input3.clear();
        resultLabel.setText("");
        errorLabel.setText("");
    }
}
