package trees;
/**
 * Classe représentant un Chêne.
 */
public class Oak extends Tree{
    private boolean producesAcorns;
 /**
     * Constructeur de la classe OakTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le chêne est localisé.
     * @param height La hauteur du chêne en mètres.
     * @param age L'âge du chêne en années.
     * @param condition L'état du chêne 
     * @param producesAcorns Indique si le chêne produit des glands.
     * @param woodType Le type de bois du chêne.
     * @param leavesPerBranch Le nombre de feuilles par branche.
     */
    public Oak(int id, String postalCode, double height, int age, String condition, boolean producesAcorns) {
        super(id, "Chêne", postalCode, height, age, "Automne", condition);
        this.producesAcorns = producesAcorns;
}

    public Oak(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Oak", postalCode, height, age, season, etat);
    }

    /**
     * Simule la production de glands.
     */
public void produceAcorns(){
    if (producesAcorns) {
        System.out.println("Le chêne " + getId() + " produit des glands.");
    } else {
        System.out.println("Le chêne " + getId() + " ne produit pas de glands.");
    }
}
}