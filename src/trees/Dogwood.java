package trees;
/**
 * Classe représentant un Cornouiller.
 */
public class Dogwood extends Tree {
    private String barkColor;
    public Dogwood (int id, String postalCode, double height, int age, String condition, String barkColor){
        super(id, "Cornouiller", postalCode, height, age, "Printemps", condition);
        this.barkColor = barkColor; 
    }
    
}
