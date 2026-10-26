package view;
import javafx.scene.layout.VBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Button;
import javafx.stage.Stage;
public class MainWindow {
    private TableView table = new TableView();
    public MainWindow(){
        Vbox main_layout = Vbox(10);
        main_layout.setAlignment(Pos.CENTER);
        TableColumn drink_name_col = new TableColumn("Drink Name");
        TableColumn abv_col = new TableColumn("ABV");
        TableColumn date_col = new TableColumn("Bottled Date");
        TableColumn<Button> buttonColumn = new TableColumn<>("Action");

        buttonColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures< Button>, ObservableValue<Button>>() {
            @Override
            public ObservableValue<Button> call(CellDataFeatures<Person, Button> features) {
                Button btn = new Button("Click Me");
                btn.setOnAction(event -> {
                    System.out.println("Button clicked for: " + features.getValue().getName());
                });
                return new SimpleObjectProperty<>(btn);
            }
        });

        
        
        table.getColumns().addAll(drink_name_col, abv_col, date_col, buttonColumn);
    }
}
