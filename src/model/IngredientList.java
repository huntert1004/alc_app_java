package model;

public class IngredientList {
    final String unit_label;
    final Float unit_amount;

    public IngredientList(String ul, Float ua) {
        unit_amount = ua;
        unit_label = ul;
    }

    public String getUnitLabel() {
        return unit_label;
    }

    public Float getUnitAmount() {
        return unit_amount;
    }
    
}
