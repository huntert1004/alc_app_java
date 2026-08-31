package controller;

import model.Batch;

import java.util.Map;
import java.util.HashMap;


public class BatchController {

    public void submit(String n, float og, Map<String, Float> ingredient_list) {
        Batch b = new Batch(n, og, ingredient_list);
        b.save();
    }


};