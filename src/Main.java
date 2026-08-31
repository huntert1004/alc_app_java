
import javafx.application.Application;
import javafx.stage.Stage;

import view.addBatch;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        addBatch batchView = new addBatch();

        primaryStage.setTitle("ALC App");
        primaryStage.setScene(batchView.getScene());
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}