package org.example.calculator;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

// This is the main driver. It only shows a button to open the calculator.
public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Main App");
        Button openCalcButton = new Button("Open Calculator");

        // When the button is clicked, create and show a new CalculatorWindow
        openCalcButton.setOnAction(e -> {
            CalculatorWindow calculator = new CalculatorWindow();
            calculator.show();
        });

        StackPane root = new StackPane(openCalcButton);
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}