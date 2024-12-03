package trees;
/**
 * Classe représentant un Magnolia.
 */

public class Magnolia extends Tree {
    private String flowerColor;
    public Magnolia(int id, String postalCode, double height, int age, String condition, String flowerColor){
        super(id, "Magnolia", postalCode, height, age, "Printemps", condition);
        this.flowerColor = flowerColor;
    }
     /**
     * Simule la floraison du magnolia.
     */
    public void bloom(){
        System.out.println("Le magnolia " + getId() + " fleurit avec des fleurs de couleur " + flowerColor );
    }
}
