package trees;
/**
 * Classe représentant un Oranger.
 */

public class Orange extends Tree  implements ArbreAFleurs, ArbreOrnamental{
    private int annualYield;              // Production annuelle en kilos
    private String fruitQuality;          // Qualité des oranges
    private String flowerType;            // Type de fleurs
    private String flowerColor;           // Couleur des fleurs
    private String flowerShape;           // Forme des fleurs
    private String flowerFragrance;       // Parfum des fleurs
    private int floweringPeriod;          // Période de floraison en mois
    private String foliageColor;          // Couleur du feuillage
    private String treeShape;             // Forme générale de l'arbre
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
    public Orange(int id, String type,String postalCode, double height, int age,String season, String condition, int annualYield, String fruitQuality,
    String flowerType, String flowerColor, String flowerShape, String flowerFragrance,
    int floweringPeriod, String foliageColor, String treeShape) {
super(id,type,  postalCode, height, age, season, condition);
this.annualYield = annualYield;
this.fruitQuality = fruitQuality;
this.flowerType = flowerType;
this.flowerColor = flowerColor;
this.flowerShape = flowerShape;
this.flowerFragrance = flowerFragrance;
this.floweringPeriod = floweringPeriod;
this.foliageColor = foliageColor;
this.treeShape = treeShape;
}

    public Orange(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Orange",  postalCode, height, age, season, etat);
    }

    /**
     * Simule la récolte des oranges.
     */
    public void harvestOranges() {
        System.out.println("L'oranger " + getId() + " a produit " + annualYield + " kg d'oranges de qualité " + fruitQuality );
    }
    @Override
    public String obtenirTypeFleur() {
        return flowerType;
    }
    @Override
    public String obtenirCouleurFleur() {
        return flowerColor;
    }
    @Override
    public String obtenirFormeFleur() {
        return flowerShape;
    }
    @Override
    public String obtenirParfumFleur() {
        return flowerFragrance;
    }
    @Override
    public int obtenirPeriodeFloraison() {
        return floweringPeriod;
    }
    @Override
    public String obtenirCouleurFeuillage() {
        return foliageColor;
    }
    @Override
    public String obtenirFormeArbre() {
        return treeShape;
    }
    public void displayTreeInfo() {
        System.out.println("Oranger ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Production annuelle: " + annualYield + " kg");
        System.out.println("Qualité des fruits: " + fruitQuality);
        System.out.println("Type de fleurs: " + flowerType);
        System.out.println("Couleur des fleurs: " + flowerColor);
        System.out.println("Forme des fleurs: " + flowerShape);
        System.out.println("Parfum des fleurs: " + flowerFragrance);
        System.out.println("Période de floraison: " + floweringPeriod + " mois");
        System.out.println("Couleur du feuillage: " + foliageColor);
        System.out.println("Forme de l'arbre: " + treeShape);
    }

}
