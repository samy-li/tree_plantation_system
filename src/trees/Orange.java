package trees;
/**
 * Classe représentant un Oranger.
 */

public class Orange extends Tree {
    private int annualYield;
    private String fruitQuality;
     /**
     * Constructeur de la classe OrangeTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'oranger est localisé.
     * @param height La hauteur de l'oranger en mètres.
     * @param age L'âge de l'oranger en années.
     * @param condition L'état de l'oranger 
     * @param annualYield La production annuelle en kilo
     * @param fruitQuality La qualité des oranges.
     */
    public Orange(int id, String postalCode, double height, int age, String condition, int annualYield, String fruitQuality) {
        super(id, "Oranger", postalCode, height, age, "Printemps", condition);
        this.annualYield = annualYield;
        this.fruitQuality = fruitQuality;
    }
    /**
     * Simule la récolte des oranges.
     */
    public void harvestOranges() {
        System.out.println("L'oranger " + getId() + " a produit " + annualYield + " kg d'oranges de qualité " + fruitQuality );
    }
    
}
