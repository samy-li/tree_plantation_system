package trees;
/**
 * Classe représentant un Sapin.
 */

public class Sapin extends Tree implements ArbreBriseVent, ArbreOrnamental {
    private boolean usedForHolidays;    // Indique si le sapin est utilisé pour les décorations de Noël
    private double needleLength;        // Longueur des aiguilles en cm
    private String leafColor;           // Couleur des aiguilles 
    private String treeShape;           // Forme générale de l'arbre
    private String canopyDensity;       // Densité de la canopée
    private boolean fastGrowth;         // Croissance rapide (oui/non)
    private boolean allYearWindBlock;   // Indique si le sapin est efficace pour bloquer le vent toute l'année

    private String rootSystemType; // Type du système racinaire

     /**
     * Constructeur de la classe FirTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le sapin est localisé.
     * @param height La hauteur du sapin en mètres.
     * @param age L'âge du sapin en années.
     * @param condition L'état du sapin 
     * @param usedForHolidays Indique si le sapin est utilisé pour les décorations de Noël.
     * @param needleLength La longueur des aiguilles en cm.
     */
    public Sapin(int id, String type,String postalCode, double height, int age, String season,String condition, boolean usedForHolidays,
             double needleLength, String leafColor, String treeShape, String canopyDensity, boolean fastGrowth,
             boolean allYearWindBlock, String rootSystemType) {
    super(id,type ,postalCode, height, age, season, condition);
    this.usedForHolidays = usedForHolidays;
    this.needleLength = needleLength;
    this.leafColor = leafColor;
    this.treeShape = treeShape;
    this.canopyDensity = canopyDensity;
    this.fastGrowth = fastGrowth;
    this.allYearWindBlock = allYearWindBlock;
    this.rootSystemType = rootSystemType; 
}

    public Sapin(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Sapin", postalCode, height, age, season, etat);
    }

    /**
     * Simule l'utilisation du sapin pour les décorations de Noël.
     */
    public void decorateForHolidays(){
        if (usedForHolidays) {
            System.out.println("Le sapin " + getId() + " est utilisé pour les décorations de Noël.");
        } else {
            System.out.println("Le sapin " + getId() + " n'est pas utilisé pour les décorations de Noël.");
        }
    }
    /**
     * Mesure la longueur des aiguilles du sapin.
     */
    public void measureNeedles(){
        System.out.println("Les aiguilles du sapin " + getId() + " mesurent " + needleLength + " cm.");
    }
    @Override
    public String obtenirTypeSystemeRacinaire() {
        return rootSystemType; 
    }
    
    @Override
    public String obtenirCouleurFeuillage() {
        return leafColor;
    }
    @Override
    public String obtenirFormeArbre() {
        return treeShape;
    }
    @Override
    public String obtenirDensiteCanopée() {
        return canopyDensity;
    }
    @Override
    public double obtenirHauteur() {
        return getHeight();
    }
    @Override
    public boolean croitIlRapidement() {
        return fastGrowth;
    }
    @Override
    public boolean fournitIlPriveeAnnéeEntiere() {
        return allYearWindBlock;
    }
    public void afficherInformations() {
        System.out.println("Sapin ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Utilisé pour Noël: " + (usedForHolidays ? "Oui" : "Non"));
        System.out.println("Longueur des aiguilles: " + needleLength + " cm");
        System.out.println("Couleur des aiguilles: " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
        System.out.println("Densité de la canopée: " + obtenirDensiteCanopée());
        System.out.println("Croissance rapide: " + (croitIlRapidement() ? "Oui" : "Non"));
        System.out.println("Bloque le vent toute l'année: " + (fournitIlPriveeAnnéeEntiere() ? "Oui" : "Non"));
    }
}

