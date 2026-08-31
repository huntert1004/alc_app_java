package view;

import java.util.ArrayList;
import controller.BatchController;
public class MainWindow {

    private final ArrayList<String> ingredientList = new ArrayList<String>();
    private final ObservableList<String> ingredientDisplay = FXCollections.observableArrayList();
    public MainWindow(){
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        ListView<String> ingredientListView = new ListView<>(ingredientDisplay);

        ingredientListView.setPrefHeight(150);

        grid.add(new Label("Ingredients:"),0,1);

        grid.add(ingredientListView,0,2,2,1);

        BatchController b = new BatchController();

        ingredientList = b.getBatchList();
        
        for(String il : ingredientList){
            ingredientDisplay.add(il);
        }

    }
}
