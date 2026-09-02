package view;

import controller.BatchController;
import java.util.HashMap;
import java.util.Map;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class EditBatch{
    public EditBatch(int id){

        // Filling the object with data from database with the idenifier id
        BatchController bc = new BatchController();
        bc.getBatch(id);
        
        // Then rendering ui

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label name = new Label("Drink Name:");
        grid.add(name, 0, 1);

        TextField nameTextField = new TextField();
        grid.add(nameTextField, 1, 1);
        nameTextField.setText(bc.getName());

        Label og = new Label("Original Gravity:");
        grid.add(og, 0, 2);

        TextField ogTextField = new TextField();
        grid.add(ogTextField, 1, 2);
        ogTextField.setText(bc.getOG());

        Label ingredientNameLabel = new Label("Ingredient:");

        TextField ingredientNameTextField = new TextField();

        grid.add(ingredientNameLabel, 0, 3);
        grid.add(ingredientNameTextField, 1, 3);

        // -------------------------
        // Ingredient Amount
        // -------------------------

        Label ingredientAmountLabel = new Label("Amount:");

        TextField ingredientAmountTextField = new TextField();

        grid.add(ingredientAmountLabel, 0, 4);
        grid.add(ingredientAmountTextField, 1, 4);


        // -------------------------
        // Ingredient Label
        // -------------------------

        Label ingredientLabel = new Label("Label:");

        TextField ingredientLabelTextField = new TextField();

        grid.add(ingredientLabel, 0, 5);
        grid.add(ingredientLabelTextField, 1, 5);

        // -------------------------
        // Add Ingredient Button
        // -------------------------

        Button addIngredientButton = new Button("Add Ingredient");

        grid.add(addIngredientButton, 1, 6);

        // -------------------------
        // Ingredient List
        // -------------------------

        ListView<String> ingredientListView = new ListView<>(ingredientDisplay);

        ingredientListView.setPrefHeight(150);

        grid.add(new Label("Ingredients:"),0,6);

        grid.add(ingredientListView,0,7,2,1);
        
         
        // -------------------------
        // Add Ingredient Action
        // -------------------------

        addIngredientButton.setOnAction(e -> {

            String ingredientName = ingredientNameTextField.getText().trim();

            String amountText = ingredientAmountTextField.getText().trim();

            String amountLabel = ingredientLabelTextField.getText().trim();

            if (ingredientName.isEmpty() || amountText.isEmpty()) {
                return;
            }

            try {

                float amount = Float.parseFloat(amountText);

                // Add to your Map
                ingredientList.put(ingredientName,new IngredientList(amountLabel,amount));

                // Add to the visible UI list
                ingredientDisplay.add(ingredientName + " - " + amountText + " " + amountLabel);

                // Clear fields
                ingredientNameTextField.clear();
                ingredientAmountTextField.clear();
                ingredientLabelTextField.clear();

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Amount must be a number.");
            }
        });

        // -------------------------
        // Save Batch Button
        // -------------------------

        Button saveButton = new Button("Save Batch");

        HBox saveButtonBox = new HBox(10);

        saveButtonBox.setAlignment(
                Pos.BOTTOM_RIGHT);

        saveButtonBox.getChildren().add(
                saveButton);

        grid.add(saveButtonBox,1,8);

        saveButton.setOnAction(e -> {

            try {

                String batchName = nameTextField.getText();

                float ogValue = Float.parseFloat(ogTextField.getText());

                BatchController b = new BatchController();
                b.submit(batchName, ogValue, ingredientList);

                

            } catch (NumberFormatException exception) {

                System.out.println("OG must be a number.");
            }
        });

        scene = new Scene(grid,500,600);
        // figure out how im gonna call this scene from the original stage
        stage.setScene(scene);
        stage.show();
    }
    
}