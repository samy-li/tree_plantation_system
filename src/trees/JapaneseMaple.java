package trees;
/**
 * Classe représentant un Érable Japonais.
 */

public class JapaneseMaple extends Tree {
    private String leafColor;

    public JapaneseMaple(int id, String postalCode, double height, int age, String condition, String leafColor){
        super(id, "Érable Japonais", postalCode, height, age, "Automne", condition);
        this.leafColor = leafColor;
    }
     /**
     * Affiche la couleur des feuilles de l'érable japonais.
     */
    public void displayLeafColor(){
        System.out.println("L'érable japonais " + getId() + " a des feuilles de couleur " + leafColor + ".");
    }
}
