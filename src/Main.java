
import controller.MainController;
import javafx.application.Application;
import javafx.stage.Stage;
import repository.BatchRepository;
import view.MainWindow;
 
public class Main extends Application {
 
    @Override
    public void start(Stage primaryStage) {
        BatchRepository repo = new BatchRepository();   // model
        MainWindow view = new MainWindow();             // view
        new MainController(repo, view);                 // controller wires them
 
        primaryStage.setTitle("ALC App");
        primaryStage.setScene(view.getScene());
        primaryStage.show();
    }
 
    public static void main(String[] args) {
        launch(args);
    }
}