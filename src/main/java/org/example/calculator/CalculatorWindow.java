package org.example.calculator;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorWindow {

    public void show() {
        Stage stage = new Stage(); // Create a NEW stage (window)
        stage.setTitle("Simple Calculator");

        // --- All the UI code is the same ---
        TextField num1Field = new TextField();
        num1Field.setPromptText("First number");
        TextField num2Field = new TextField();
        num2Field.setPromptText("Second number");
        Label resultLabel = new Label("Result:");
        Button addButton = new Button("+");
        Button subtractButton = new Button("-");
        Button multiplyButton = new Button("*");
        Button divideButton = new Button("/");

        addButton.setOnAction(e -> calculate(num1Field, num2Field, resultLabel, "+"));
        subtractButton.setOnAction(e -> calculate(num1Field, num2Field, resultLabel, "-"));
        multiplyButton.setOnAction(e -> calculate(num1Field, num2Field, resultLabel, "*"));
        divideButton.setOnAction(e -> calculate(num1Field, num2Field, resultLabel, "/"));

        HBox inputRow1 = new HBox(10, new Label("Number 1:"), num1Field);
        HBox inputRow2 = new HBox(10, new Label("Number 2:"), num2Field);
        HBox buttonRow = new HBox(10, addButton, subtractButton, multiplyButton, divideButton);

        VBox rootLayout = new VBox(15, inputRow1, inputRow2, buttonRow, resultLabel);
        rootLayout.setPadding(new Insets(20));

        Scene scene = new Scene(rootLayout, 400, 220);
        stage.setScene(scene);
        stage.show(); // Show the new window
    }

    // The calculate method stays the same
    private void calculate(TextField num1Field, TextField num2Field, Label resultLabel, String operator) {
        // ... (calculation logic is the same as in Option 1)
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());
            double result = 0;
            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": if (num2 == 0) { resultLabel.setText("Error: Div by zero"); return; } result = num1 / num2; break;
            }
            resultLabel.setText(String.format("Result: %.4f", result));
        } catch (NumberFormatException e) {
            resultLabel.setText("Error: Invalid numbers.");
        }
    }
}