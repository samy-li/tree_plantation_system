package trees;

public class Apple extends Tree  {
    private int fruitCount;

    /**
     * Constructeur de la classe AppleTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le pommier est localisé.
     * @param height La hauteur du pommier en mètres.
     * @param age L'âge du pommier en années.
     * @param condition L'état du pommier 
     * @param fruitCount Le nombre de fruits produits par le pommier.
     */
    public Apple(int id, String postalCode, double height, int age, String etat, int fruitCount) {
        super(id, "Pommier", postalCode, height, age, "Automne", etat);
        this.fruitCount = fruitCount;
    }
   /**
     * Simule la récolte des fruits.
     */
    public void harvestFruits() {
        System.out.println("Le pommier " + getId() + " a produit " + fruitCount + " pommes.");
    }
    public void uniqueAction(){
        harvestFruits();
    }
}
