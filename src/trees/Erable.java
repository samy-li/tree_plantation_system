package trees;
/**
 * Classe représentant un Érable.
 */  

public class Erable extends Tree   implements ArbreOmbre, ArbreOrnamental, ArbreAFleurs{
    
    private boolean producesSap;
    private boolean producesFlowers;  // Si l'arbre produit des fleurs
    private double tailleCanopée;     // Taille de la canopée pour l'ombre
    private String densiteFeuille;    // Densité des feuilles pour l'ombre
    private boolean ombreDensifiee;   // Si l'arbre fournit une ombre dense
    private boolean adapteAuxZonesUrbaines;  // Si l'arbre est adapté aux zones urbaines
    private String typeSystemeRacinaire;     // Type du système racinaire
    private String couleurFeuillage;         // Couleur du feuillage pour l'ornement
    private String formeArbre;              // Forme de l'arbre pour l'ornement
    private String typeFleur;               // Type de fleur si produit des fleurs
    private String couleurFleur;            // Couleur de la fleur si l'arbre en produit
    private String formeFleur;              // Forme de la fleur
    private String parfumFleur;             // Parfum de la fleur
    private int periodeFloraison;           // Période de floraison


    
    /**
     * Constructeur de la classe MapleTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'érable est localisé.
     * @param height La hauteur de l'érable en mètres.
     * @param age L'âge de l'érable en années.
     * @param condition L'état de l'érable (ex. : bon, malade).
     * @param producesSap Indique si l'érable produit de la sève.
     */
    public Erable(int id, String postalCode, double height, int age, String condition, boolean producesSap){
        
            super(id, "Érable", postalCode, height, age, "Printemps", condition);
            this.producesSap = producesSap;
    }
     /**
     * Simule la production de sève.
     */
    public void produceSap(){
        if (producesSap) {
            System.out.println("L'érable " + getId() + " produit de la sève.");
        } else {
            System.out.println("L'érable " + getId() + " ne produit pas de sève.");
        }
    }
}
