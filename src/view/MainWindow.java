package view;

<<<<<<< HEAD
<<<<<<< HEAD
public class MainWindow {
    
=======
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Batch;
import java.time.LocalDate;

/** Pure UI: a table with an "Add Brew" button underneath. No logic. */
public class MainWindow {
=======
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Batch;
import java.time.LocalDate;

/** Pure UI: a table with an "Add Brew" button underneath. No logic. */
public class MainWindow {
>>>>>>> main

    private final Scene scene;
    private final TableView<Batch> table = new TableView<>();
    private final Button addBrewButton = new Button("Add Brew");

    public MainWindow() {
        TableColumn<Batch, String> nameCol = new TableColumn<>("Drink Name");
        nameCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getName()));

        TableColumn<Batch, Float> ogCol = new TableColumn<>("Original Gravity");
        ogCol.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getOG()));

        TableColumn<Batch, LocalDate> dateCreatedCol = new TableColumn<>("Date Created");
        dateCreatedCol.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getDateCreated()));

        // Add more columns here later (ABV, Bottled Date, ...)
        table.getColumns().add(nameCol);
        table.getColumns().add(ogCol);
        table.getColumns().add(dateCreatedCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        VBox.setVgrow(table, Priority.ALWAYS);

        VBox root = new VBox(10, table, addBrewButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));

        scene = new Scene(root, 600, 450);
    }

    public Scene getScene() { return scene; }
    public TableView<Batch> getTable() { return table; }
    public Button getAddBrewButton() { return addBrewButton; }
<<<<<<< HEAD
>>>>>>> 58c05f1 (added functionality to save to csv)
=======
>>>>>>> main
}
