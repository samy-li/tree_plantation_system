package trees;
/**
 * Classe représentant un Pin.
 */
public class Pine extends Tree {
    private int coneCount;
    /**
     * Constructeur de la classe PineTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le pin est localisé.
     * @param height La hauteur du pin en mètres.
     * @param age L'âge du pin en années.
     * @param condition L'état du pin 
     * @param coneCount Le nombre de cônes produits par le pin.
     */
    public Pine(int id, String postalCode, double height, int age, String condition, int coneCount) {
        super(id, "Pin", postalCode, height, age, "Hiver", condition);
        this.coneCount = coneCount;
    }
    
    /**
     * Simule la chute des pommes de pin.
     */
    public void dropCones() {
        System.out.println("Le pin " + getId() + " laisse tomber " + coneCount + " pommes de pin.");
    }

}
