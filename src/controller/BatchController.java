package controller;

import model.Batch;
import model.IngredientList;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;


public class BatchController {
    private final Map<String, IngredientList> ingredientList = new HashMap<>();

    public void submit(String n, float og, Map<String, IngredientList> ingredient_list) {
        Batch b = new Batch();
        b.setName(n);
        b.setOG(og);
        b.setIngredienList(ingredient_list);
        b.save();
    }

    public ArrayList<String> getBatchList(){
        Batch b = new Batch();
        return b.getBatches();
    }
    public Batch getBatch(int id){
        Batch b = new Batch();
        b.load(id);
        return b;

    }
    public void addIngredient(String name, float amount, String label) {
        ingredientList.put(name, new IngredientList(label, amount));
    }


};