package trees;
/**
 * Classe représentant un Sapin.
 */

public class Fir extends Tree {
    private boolean usedForHolidays;
    private double needleLength;
    public Fir(int id, String postalCode, double height, int age, String condition, boolean usedForHolidays, double needleLength){
        super(id, "Sapin", postalCode, height, age, "Hiver", condition);
        this.usedForHolidays = usedForHolidays;
        this.needleLength = needleLength;
    }
}

