package trees;

public class Orange extends Tree {
    private int annualYield;
    private String fruitQuality;
    public Orange(int id, String postalCode, double height, int age, String condition, int annualYield, String fruitQuality) {
        super(id, "Oranger", postalCode, height, age, "Printemps", condition);
        this.annualYield = annualYield;
        this.fruitQuality = fruitQuality;
    }
    public void harvestOranges() {
        System.out.println("L'oranger " + getId() + " a produit " + annualYield + " kg d'oranges de qualité " + fruitQuality + ".");
    }
    
}
