package trees;
/**
 * Classe représentant un Cornouiller.
 */
 /**
     * Constructeur de la classe DogwoodTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le cornouiller est localisé.
     * @param height La hauteur du cornouiller en mètres.
     * @param age L'âge du cornouiller en années.
     * @param condition L'état du cornouiller 
     * @param barkColor La couleur de l'écorce.
     */
public class Dogwood extends Tree {
    
    private String flowerColor; // Couleur des fleurs
    private String barkColor;
    public Dogwood (int id, String postalCode, double height, int age, String condition, String barkColor){
        super(id, "Cornouiller", postalCode, height, age, "Printemps", condition);
        this.barkColor = barkColor; }
        /**
     * Décrit la couleur de l'écorce.
     */
    public void describeBark() {
        System.out.println("Le cornouiller " + getId() + " a une écorce de couleur " + barkColor + ".");
      }
     /**
     * Simule la floraison du cornouiller et affiche la couleur de ses fleurs.
     */
    public void flower() {
        System.out.println("Le cornouiller " + getId() + " est en pleine floraison avec des fleurs de couleur " + flowerColor + ".");
    }
}
