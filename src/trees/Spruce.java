package trees;

public class Spruce extends Tree {
    private int coneProduction;
    public Spruce(int id, String postalCode, double height, int age, String condition, int coneProduction) {
        super(id, "Épicéa", postalCode, height, age, "Hiver", condition);
        this.coneProduction = coneProduction;
    }
    public void produceCones(){
        System.out.println("L'épicéa " + getId() + " produit " + coneProduction + " cônes cette année.");

    }
}
