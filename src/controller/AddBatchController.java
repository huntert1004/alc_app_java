package controller;

import java.util.HashMap;
import java.util.Map;
import model.Batch;
import repository.BatchRepository;
import model.IngredientList;
import view.AddBatch;


public class AddBatchController {

    private final BatchRepository repo;
    private final AddBatch view;
    private final Map<String, IngredientList> ingredients = new HashMap<>();

    public AddBatchController(BatchRepository repo, AddBatch view) {
        this.repo = repo;
        this.view = view;

        view.getAddIngredientButton().setOnAction(e -> addIngredient());
        view.getSaveButton().setOnAction(e -> saveBatch());
    }

    private void addIngredient() {
        String name = view.getIngredientField().getText().trim();
        String amountText = view.getAmountField().getText().trim();
        String label = view.getLabelField().getText().trim();

        if (name.isEmpty() || amountText.isEmpty()) return;

        try {
            float amount = Float.parseFloat(amountText);
            ingredients.put(name, new IngredientList(label, amount));
            view.getIngredientDisplay().add(name + " - " + amountText + " " + label);

            view.getIngredientField().clear();
            view.getAmountField().clear();
            view.getLabelField().clear();
        } catch (NumberFormatException ex) {
            System.out.println("Amount must be a number.");
        }
    }

    private void saveBatch() {
        try {
            String name = view.getNameField().getText().trim();
            float og = Float.parseFloat(view.getOgField().getText().trim());

            repo.add(new Batch(name, og, new HashMap<>(ingredients)));
            view.close();
        } catch (NumberFormatException ex) {
            System.out.println("OG must be a number.");
        }
    }
}
