
package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import model.IngredientList;

import java.sql.*;

public class Batch extends Model {

    private String name;
    private Float og;
    private Float fg;
    private Map<String, IngredientList> ingredient_list = new HashMap<>();
    private Float abv;
    private float ph;
    private float ta; // Titratable acidity Definintion: This measures the total amount of titratable
                      // acids in the beverage.
    private float rs; // Reidentail Sugar Definition: The amount of sugar left over after
                      // fermentation. (could be int)
    private float free_sd; // Free Sulfer Dioxide Definition: The amount of free sulfur dioxide currently
                           // available in the beverage.
    private float total_sd; // Total Sulfur Dioxide
    private int fd; // Fermentation Days
    private int ad; // Amount of Days aged
    private int sweetness; // a rating between 1 - 10
    private int acidity; // a rating between 1 - 10
    private int aroma; // a rating between 1 - 10
    private int body; // a rating between 1 - 10
    private int oq; // Overall Quality Definition: a rating between 1 - 10

    public void setName(String n) {
        name = n;
    }

    public void setOG(Float o) {
        og = o;
    }

    public void setIngredienList(Map<String, IngredientList> il) {
        ingredient_list = il;
    }

    public String getName() {
        return name;
    }

    public Map<String, IngredientList> getIngredientList() {
        return ingredient_list;
    }

    public void setFG(float f) {
        fg = f;
        setABV();

    }

    public float getFG() {
        return fg;
    }

    public void setABV() {
        if (fg != null) {
            abv = (og - fg) * 131.25f;
        }
    }

    public float getABV() {
        return abv;
    }

    public void setPH(float p) {
        ph = p;
    }

    public float getPH() {
        return ph;
    }

    public float getTA() {
        return ta;
    }

    public void setTA(float t) {
        ta = t;
    }

    public void setRS(float r) {
        rs = r;
    }

    public float getRS() {
        return rs;
    }

    public float getOG() {
        return og;
    }

    // -------------------------
    // Total SO2
    // -------------------------

    public void setTotalSo2(float t) {
        total_sd = t;
    }

    public float getTotalSo2() {
        return total_sd;
    }

    // -------------------------
    // Fermentation Days
    // -------------------------

    public void setFermentationDays(int f) {
        fd = f;
    }

    public int getFermentationDays() {
        return fd;
    }

    // -------------------------
    // Aging Days
    // -------------------------

    public void setAgingDays(int a) {
        ad = a;
    }

    public int getAgingDays() {
        return ad;
    }

    // -------------------------
    // Sweetness
    // -------------------------

    public void setSweetness(int s) {
        sweetness = s;
    }

    public int getSweetness() {
        return sweetness;
    }

    // -------------------------
    // Acidity
    // -------------------------

    public void setAcidity(int a) {
        acidity = a;
    }

    public int getAcidity() {
        return acidity;
    }

    // -------------------------
    // Aroma
    // -------------------------

    public void setAroma(int a) {
        aroma = a;
    }

    public int getAroma() {
        return aroma;
    }

    // -------------------------
    // Body
    // -------------------------

    public void setBody(int b) {
        body = b;
    }

    public int getBody() {
        return body;
    }

    // -------------------------
    // Overall Quality
    // -------------------------

    public void setOverallQuality(int q) {
        oq = q;
    }

    public int getOverallQuality() {
        return oq;
    }

    public void save() {

        String batchSql = """
                INSERT INTO Batches (Name, OriginalGravity)
                VALUES (?, ?)
                """;

        String ingredientSql = """
                INSERT INTO Ingredients (batch_id, name, unit_amount, unit_label)
                VALUES (?, ?, ?, ?)
                """;

        try {
            connection.setAutoCommit(false);

            try (PreparedStatement batchStatement = connection.prepareStatement(
                    batchSql,
                    Statement.RETURN_GENERATED_KEYS)) {

                batchStatement.setString(1, name);
                batchStatement.setFloat(2, og);

                batchStatement.executeUpdate();

                try (ResultSet generatedKeys = batchStatement.getGeneratedKeys()) {

                    if (generatedKeys.next()) {
                        id = generatedKeys.getInt(1);
                    } else {
                        throw new SQLException(
                                "Creating batch failed, no ID obtained.");
                    }
                }
            }

            try (PreparedStatement ingredientStatement = connection.prepareStatement(ingredientSql)) {

                for (Map.Entry<String, IngredientList> ingredient : ingredient_list.entrySet()) {

                    IngredientList details = ingredient.getValue();

                    ingredientStatement.setInt(1, id);
                    ingredientStatement.setString(2, ingredient.getKey());
                    ingredientStatement.setFloat(3, details.getUnitAmount());
                    ingredientStatement.setString(4, details.getUnitLabel());

                    ingredientStatement.addBatch();
                }

                ingredientStatement.executeBatch();
            }

            connection.commit();

        } catch (SQLException e) {

            try {
                connection.rollback();
            } catch (SQLException rollbackException) {
                rollbackException.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }

    public void load(int batchId) {

        String batchSql = """
                SELECT *
                FROM Batches
                WHERE id = ?
                """;

        String ingredientSql = """
                SELECT name, unit_amount, unit_label
                FROM Ingredients
                WHERE batch_id = ?
                """;

        try {
            // -------------------------
            // Load Batch
            // -------------------------
            try (PreparedStatement batchStatement = connection.prepareStatement(batchSql)) {

                batchStatement.setInt(1, batchId);

                try (ResultSet result = batchStatement.executeQuery()) {

                    if (!result.next()) {
                        throw new SQLException(
                                "Batch with ID " + batchId + " not found.");
                    }

                    id = result.getInt("ID");

                    name = result.getString("Name");

                    og = result.getFloat("OriginalGravity");

                    fg = result.getObject("FinalGravity", Float.class);

                    abv = result.getFloat("ABV");

                    ph = result.getFloat("pH");

                    total_sd = result.getFloat("TotalSulfur");

                    ta = result.getFloat("TitratableAcidity");

                    rs = result.getFloat("ResidiualSugar");

                    free_sd = result.getFloat("FreeSulfur");

                    fd = result.getInt("FermantationDays");

                    ad = result.getInt("AgeDays");

                    sweetness = result.getInt("Sweetness");

                    acidity = result.getInt("Acidity");

                    aroma = result.getInt("Aroma");

                    body = result.getInt("Body");

                    oq = result.getInt("OverallQuality");
                }
            }

            // -------------------------
            // Load Ingredients
            // -------------------------
            // ingredient_list = new HashMap<>();

            try (PreparedStatement ingredientStatement = connection.prepareStatement(ingredientSql)) {

                ingredientStatement.setInt(1, batchId);

                try (ResultSet result = ingredientStatement.executeQuery()) {

                    while (result.next()) {

                        String ingredientName = result.getString("name");
                        float amount = result.getFloat("unit_amount");
                        String unit_label = result.getString("unit_label");
                        IngredientList il = new IngredientList(unit_label, amount);
                        ingredient_list.put(
                                ingredientName,
                                il);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public ArrayList<String> getBatches() {
        ArrayList<String> batches = new ArrayList<String>();
        String batchString = """
                SELECT Name
                FROM Batches;
                """;

        try (PreparedStatement batchStatement = connection.prepareStatement(batchString)) {
            try (ResultSet result = batchStatement.executeQuery()) {
                while (result.next()) {
                    batches.add(result.getString("Name"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return batches;
    }

};
