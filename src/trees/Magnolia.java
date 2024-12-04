package trees;
/**
 * Classe représentant un Magnolia.
 */

public class Magnolia extends Tree {
    private String flowerColor;
     /**
     * Constructeur de la classe MagnoliaTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le magnolia est localisé.
     * @param height La hauteur du magnolia en mètres.
     * @param age L'âge du magnolia en années.
     * @param condition L'état du magnolia
     * @param flowerColor La couleur des fleurs.
     */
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
