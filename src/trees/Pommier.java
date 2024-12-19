package trees;

public class Pommier extends Tree implements ArbreAFleurs, ArbreOrnamental, ArbreOmbre {
    private int fruitCount;                // Nombre de fruits produits par le pommier
    private String couleurFleur;           // Couleur des fleurs
    private String typeFleur;              // Type des fleurs 
    private String formeFleur;             // Forme des fleurs
    private String parfumFleur;            // Description du parfum des fleurs
    private int periodeFloraison;          // Période de floraison en mois
    private String couleurFeuillage;       // Couleur du feuillage
    private String formeArbre;             // Forme générale de l'arbre
    private double tailleCanopée;          // Taille de la canopée en mètres
    private String densiteFeuille;         // Densité du feuillage
    private boolean ombreDensifiee;        // Indique si l'arbre fournit une ombre dense
    private boolean adapteAuxZonesUrbaines; // Indique si l'arbre est adapté aux zones urbaines
    private String typeSystemeRacinaire;   // Type de système racinaire 


    /**
     * Constructeur de la classe Apple
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le pommier est localisé.
     * @param height La hauteur du pommier en mètres.
     * @param age L'âge du pommier en années.
     * @param condition L'état du pommier 
     * @param fruitCount Le nombre de fruits produits par le pommier.
     */
    public Pommier(int id, String postalCode, double height, int age, String condition) {
        super(id, "Pommier", postalCode, height, age, "Automne", condition);
        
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
