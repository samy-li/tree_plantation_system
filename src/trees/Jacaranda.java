package trees;

public class Jacaranda extends Tree {
    private String flowerColor;
    private String leafShape;
    public Jacaranda(int id, String postalCode, double height, int age, String condition, String flowerColor, String leafShape){
        super(id, "Jacaranda", postalCode, height, age, "Printemps", condition);
        this.flowerColor = flowerColor;
        this.leafShape = leafShape;
    }
    /**
     * Simule la floraison du jacaranda.
     */
    public void flower(){
        System.out.println("Le jacaranda " + getId() + " fleurit avec des fleurs de couleur " + flowerColor + ".");
    }
    /**
     * Décrit la forme des feuilles du jacaranda.
     */
    public void describeLeaves() {}
}
