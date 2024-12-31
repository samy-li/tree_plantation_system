package trees;

public class Spruce extends Tree {
    /**
 * Classe représentant un Épicéa.
 */
    private int coneProduction;

     /**
     * Constructeur de la classe SpruceTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'épicéa est localisé.
     * @param height La hauteur de l'épicéa en mètres.
     * @param age L'âge de l'épicéa en années.
     * @param condition L'état de l'épicéa
     * @param coneProduction Le nombre de cônes produits par l'épicéa.
     */

    public Spruce(int id, String postalCode, double height, int age, String condition, int coneProduction) {
        super(id, "Épicéa", postalCode, height, age, "Hiver", condition);
        this.coneProduction = coneProduction;
    }

    public Spruce(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Spruce", postalCode, height, age, season, etat);
    }

    /**
     * Simule la production de cônes.
     */
    public void produceCones(){
        System.out.println("L'épicéa " + getId() + " produit " + coneProduction + " cônes cette année.");

    }
     /**
     * Teste la résilience de l'épicéa en hiver en fonction de son état.
     */
    public void checkWinterResilience(){
        if ("Excellent".equalsIgnoreCase(getCondition()) || "Bon".equalsIgnoreCase(getCondition())) {
            System.out.println("L'épicéa " + getId() + " est résilient face aux conditions hivernales.");
        } else {
            System.out.println("L'épicéa " + getId() + " nécessite des soins pour survivre à l'hiver.");
        }
    }
}
