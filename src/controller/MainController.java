package controller;
 
import repository.BatchRepository;
import view.AddBatch;
import view.MainWindow;
 
/** Connects the main window to the model. */
public class MainController {
 
    private final BatchRepository repo;
    private final MainWindow view;
 
    public MainController(BatchRepository repo, MainWindow view) {
        this.repo = repo;
        this.view = view;
 
        
        view.getTable().setItems(repo.getBatches());
 
        view.getAddBrewButton().setOnAction(e -> openAddBatch());
    }
 
    private void openAddBatch() {
        AddBatch addView = new AddBatch();
        new AddBatchController(repo, addView);
        addView.show();
    }
}