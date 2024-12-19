package trees;

public class Cedre extends Tree {
    private String woodAroma;
    /**
     * Constructeur de la classe CedarTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le cèdre est localisé.
     * @param height La hauteur du cèdre en mètres.
     * @param age L'âge du cèdre en années.
     * @param condition L'état du cèdre
     * @param woodAroma L'odeur du bois du cèdre.
     */
    public Cedre(int id, String postalCode, double height, int age, String condition, String woodAroma) {
        super(id, "Cèdre", postalCode, height, age, "Automne", condition);
        this.woodAroma = woodAroma;
    }
     /**
     * Décrit l'arôme du bois du cèdre.
     */
    public void describeAroma(){
        System.out.println("Le cèdre " + getId() + " a une odeur de bois : " + woodAroma + ".");
    }
    public void uniqueAction() {
        describeAroma();
    } 
}
