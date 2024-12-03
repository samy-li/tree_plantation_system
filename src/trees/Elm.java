package trees;

public class Elm extends Tree {
    private int shadeCoverage;
    private double leafSize;
    public Elm(int id, String postalCode, double height, int age, String condition, int shadeCoverage, double leafSize){
        super(id, "Orme", postalCode, height, age, "Printemps", condition);
        this.shadeCoverage = shadeCoverage;
        this.leafSize = leafSize;
    }
}
