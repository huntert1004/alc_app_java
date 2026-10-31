package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;

public class Batch extends Model {
    private String name;
    private float og;
    private Float fg;                 // null until measured
    private Float abv;                // null until FG is set
    private Map<String, IngredientList> ingredient_list = new HashMap<>();
    private float ph;
    private float ta;
    private float rs;
    private float total_sd;
    private int fd;
    private int ad;
    private int sweetness;
    private int acidity;
    private int aroma;
    private int body;
    private int oq;
    private LocalDate date_created;

    public Batch(String n, float o, Map<String, IngredientList> il) {
        name = n;
        og = o;
        ingredient_list = il;
        date_created = LocalDate.now();
    }

    
    public String[] toCsvRow() {
        return new String[] {
            name,
            String.valueOf(og),
            fg == null ? "" : String.valueOf(fg),
            abv == null ? "" : String.valueOf(abv),
            String.valueOf(ph),
            String.valueOf(ta),
            String.valueOf(rs),
            String.valueOf(total_sd),
            String.valueOf(fd),
            String.valueOf(ad),
            String.valueOf(sweetness),
            String.valueOf(acidity),
            String.valueOf(aroma),
            String.valueOf(body),
            String.valueOf(oq),
            date_created.toString(),
            encodeIngredients(ingredient_list)
        };
    }

    
    public static Batch fromCsvRow(String[] r) {
        Map<String, IngredientList> ingredients =
                r.length > 16 ? decodeIngredients(r[16]) : new HashMap<>();

        Batch b = new Batch(r[0], Float.parseFloat(r[1]), ingredients);

        if (!r[2].isEmpty()) b.setFG(Float.parseFloat(r[2]));   
        b.setPH(Float.parseFloat(r[4]));
        b.setTA(Float.parseFloat(r[5]));
        b.setRS(Float.parseFloat(r[6]));
        b.setTotalSo2(Float.parseFloat(r[7]));
        b.setFermentationDays(Integer.parseInt(r[8]));
        b.setAgingDays(Integer.parseInt(r[9]));
        b.setSweetness(Integer.parseInt(r[10]));
        b.setAcidity(Integer.parseInt(r[11]));
        b.setAroma(Integer.parseInt(r[12]));
        b.setBody(Integer.parseInt(r[13]));
        b.setOverallQuality(Integer.parseInt(r[14]));
        b.setDateCreated(LocalDate.parse(r[15]));
        return b;
    }

    
    private static String encodeIngredients(Map<String, IngredientList> map) {
    StringBuilder sb = new StringBuilder();
    for (var e : map.entrySet()) {
        if (sb.length() > 0) sb.append(';');
            sb.append(e.getKey()).append('|')
            .append(e.getValue().getUnitLabel()).append('|')
            .append(e.getValue().getUnitAmount());
        }
        return sb.toString();
    }

    private static Map<String, IngredientList> decodeIngredients(String s) {
        Map<String, IngredientList> map = new HashMap<>();
        if (s == null || s.isBlank()) return map;
        for (String item : s.split(";")) {
            String[] p = item.split("\\|", -1);
            map.put(p[0], new IngredientList(p[1], Float.parseFloat(p[2])));
        }
        return map;
    }

    

    public String getName() { return name; }
    public float getOG() { return og; }
    public Map<String, IngredientList> getIngredientList() { return ingredient_list; }

    public LocalDate getDateCreated() { return date_created; }
    public void setDateCreated(LocalDate d) { date_created = d; }

    public Float getFG() { return fg; }
    public void setFG(float f) { fg = f; setABV(); }

    public Float getABV() { return abv; }
    public void setABV() { if (fg != null) abv = (og - fg) * 131.25f; }

    public float getPH() { return ph; }
    public void setPH(float p) { ph = p; }

    public float getTA() { return ta; }
    public void setTA(float t) { ta = t; }

    public float getRS() { return rs; }
    public void setRS(float r) { rs = r; }

    public float getTotalSo2() { return total_sd; }
    public void setTotalSo2(float t) { total_sd = t; }

    public int getFermentationDays() { return fd; }
    public void setFermentationDays(int f) { fd = f; }

    public int getAgingDays() { return ad; }
    public void setAgingDays(int a) { ad = a; }

    public int getSweetness() { return sweetness; }
    public void setSweetness(int s) { sweetness = s; }

    public int getAcidity() { return acidity; }
    public void setAcidity(int a) { acidity = a; }

    public int getAroma() { return aroma; }
    public void setAroma(int a) { aroma = a; }

    public int getBody() { return body; }
    public void setBody(int b) { body = b; }

    public int getOverallQuality() { return oq; }
    public void setOverallQuality(int q) { oq = q; }
}