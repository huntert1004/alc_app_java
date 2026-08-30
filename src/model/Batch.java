public class Batch{

private string name;
private float og;
private float fg;
private Map<String, Float> ingredient_list;
private int abv;
private float ph;
private float ta; //Titratable acidity Definintion: This measures the total amount of titratable acids in the beverage.
private float rs; //Reidentail Sugar Definition: The amount of sugar left over after fermentation. (could be int)
private float free_sd; //Free Sulfer Dioxide Definition: The amount of free sulfur dioxide currently available in the beverage.
private float total_sd; //Total Sulfur Dioxide
private int fd; //Fermentation Days 
private int ad; //Amount of Days aged
private int sweetness; // a rating between 1 - 10
private int acidity; // a rating between 1 - 10
private int aroma; // a rating between 1 - 10
private int body; // a rating between 1 - 10
private int oq; //Overall Quality Definition: a rating between 1 - 10

public Batch(string n, float o, Map<String, Float> il){
    ingredient_list = il;
    name = n;
    og = o;

}
public String getName() {
        return name;
}

public Map<String, Float> getIngredientList() {
        return ingredientList;
}
public void setFG(float f){
    fg = f;
    setABV();

}
public float getFG(){
    return fg;
}
public void setABV(){
    if (og != null && fg != null){
        abv = (og - fg) * 131.25f;
    }
    else{
        // Either og or fg is null
    }
}
public float getABV(){
    return abv;
}

public void setPH(float p){
    ph = p;
}

public float getPH(){
    return ph;
}

public float getTA(){
    return ta;
}

public void setTA(float t){
    ta = t;
}

public void setRS(float r){
    rs = r;
}
public float getRS(){
    return rs;
}
public float getOG() {
        return og;
    }


     // -------------------------
    // Total SO2
    // -------------------------

    public void setTotalSo2(float t) {
        totalSo2 = t;
    }

    public float getTotalSo2() {
        return totalSo2;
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



};