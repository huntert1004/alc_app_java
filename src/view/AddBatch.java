package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/** The "Add Brew" popup window. Pure UI: exposes its controls, does no logic. */
public class AddBatch {

    private final Stage stage = new Stage();

    private final TextField nameField = new TextField();
    private final TextField ogField = new TextField();
    private final TextField ingredientField = new TextField();
    private final TextField amountField = new TextField();
    private final TextField labelField = new TextField();
    private final Button addIngredientButton = new Button("Add Ingredient");
    private final Button saveButton = new Button("Save Batch");
    private final ObservableList<String> ingredientDisplay = FXCollections.observableArrayList();
    private final ListView<String> ingredientListView = new ListView<>(ingredientDisplay);

    public AddBatch() {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));

        grid.add(new Label("Drink Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Original Gravity:"), 0, 1);
        grid.add(ogField, 1, 1);
        grid.add(new Label("Ingredient:"), 0, 2);
        grid.add(ingredientField, 1, 2);
        grid.add(new Label("Amount:"), 0, 3);
        grid.add(amountField, 1, 3);
        grid.add(new Label("Label:"), 0, 4);
        grid.add(labelField, 1, 4);
        grid.add(addIngredientButton, 1, 5);

        grid.add(new Label("Ingredients:"), 0, 6);
        ingredientListView.setPrefHeight(150);
        grid.add(ingredientListView, 0, 7, 2, 1);

        HBox saveBox = new HBox(saveButton);
        saveBox.setAlignment(Pos.BOTTOM_RIGHT);
        grid.add(saveBox, 1, 8);

        stage.setTitle("Add Brew");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(grid, 500, 600));
    }

    public void show() { stage.show(); }
    public void close() { stage.close(); }

    public TextField getNameField() { return nameField; }
    public TextField getOgField() { return ogField; }
    public TextField getIngredientField() { return ingredientField; }
    public TextField getAmountField() { return amountField; }
    public TextField getLabelField() { return labelField; }
    public Button getAddIngredientButton() { return addIngredientButton; }
    public Button getSaveButton() { return saveButton; }
    public ObservableList<String> getIngredientDisplay() { return ingredientDisplay; }
}
