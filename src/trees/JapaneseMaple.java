package trees;
/**
 * Classe représentant un Érable Japonais.
 */
 /**
     * Constructeur de la classe JapaneseMapleTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'érable japonais est localisé.
     * @param height La hauteur de l'érable japonais en mètres.
     * @param age L'âge de l'érable japonais en années.
     * @param condition L'état de l'érable japonais (ex. : bon, malade).
     * @param leafColor La couleur des feuilles de l'érable japonais.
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
