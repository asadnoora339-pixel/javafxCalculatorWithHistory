/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package lab.prog;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;

public class Calculator extends Application {

    private TextField num1Field, num2Field;
    private Label resultLabel;
    private ArrayList<String> history = new ArrayList<>();
    private ListView<String> historyList;

    @Override
    public void start(Stage stage) {

        Label label1 = new Label("Number 1:");
        Label label2 = new Label("Number 2:");

        num1Field = new TextField();
        num2Field = new TextField();

        num1Field.setPrefWidth(180);
        num2Field.setPrefWidth(180);

        num1Field.setPromptText("Enter first number");
        num2Field.setPromptText("Enter second number");

        HBox row1 = new HBox(15, label1, num1Field);
        HBox row2 = new HBox(15, label2, num2Field);

        row1.setAlignment(Pos.CENTER);
        row2.setAlignment(Pos.CENTER);

        Button addBtn = new Button("+");
        Button subBtn = new Button("-");
        Button mulBtn = new Button("*");
        Button divBtn = new Button("/");

        addBtn.setPrefWidth(60);
        subBtn.setPrefWidth(60);
        mulBtn.setPrefWidth(60);
        divBtn.setPrefWidth(60);

        HBox operations = new HBox(10, addBtn, subBtn, mulBtn, divBtn);
        operations.setAlignment(Pos.CENTER);

        resultLabel = new Label();

        Button clearBtn = new Button("Clear");
        Button historyBtn = new Button("History");

        clearBtn.setPrefWidth(100);
        historyBtn.setPrefWidth(100);

        HBox bottomBtns = new HBox(10, clearBtn, historyBtn);
        bottomBtns.setAlignment(Pos.CENTER);

        historyList = new ListView<>();
        historyList.setPrefHeight(100);
        historyList.setVisible(false);

        addBtn.setOnAction(e -> calculate("+"));
        subBtn.setOnAction(e -> calculate("-"));
        mulBtn.setOnAction(e -> calculate("*"));
        divBtn.setOnAction(e -> calculate("/"));

        clearBtn.setOnAction(e -> {
            num1Field.clear();
            num2Field.clear();
            resultLabel.setText("");
        });

        historyBtn.setOnAction(e -> {
            historyList.getItems().clear();
            historyList.getItems().addAll(history);
            historyList.setVisible(!historyList.isVisible());
        });

        Region topSpace = new Region();
        topSpace.setPrefHeight(40);

        VBox layout = new VBox(12,
                topSpace,
                row1,
                row2,
                operations,
                resultLabel,
                bottomBtns,
                historyList
        );

        layout.setPadding(new Insets(15, 25, 15, 25));
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 380, 320);
        stage.setScene(scene);
        stage.setTitle("JavaFX Calculator With History");
        stage.show();
    }

    private void calculate(String op) {
        try {
            double n1 = Double.parseDouble(num1Field.getText());
            double n2 = Double.parseDouble(num2Field.getText());
            double result = 0;

            switch (op) {
                case "+": result = n1 + n2; break;
                case "-": result = n1 - n2; break;
                case "*": result = n1 * n2; break;
                case "/":
                    if (n2 == 0) {
                        resultLabel.setText("Result: Cannot divide by zero");
                        return;
                    }
                    result = n1 / n2;
                    break;
            }

            resultLabel.setText("Result: " + result);
            history.add(n1 + " " + op + " " + n2 + " = " + result);

        } catch (Exception e) {
            resultLabel.setText("Invalid input");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}