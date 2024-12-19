package trees;
/**
 * Classe représentant un Sapin.
 */

public class Sapin extends Tree implements ArbreBriseVent, ArbreOrnamental {
    private boolean usedForHolidays;  // Indique si le sapin est utilisé pour les décorations de Noël
    private double needleLength;     // La longueur des aiguilles en cm
    private String densiteCanopée;  // Densité de la canopée 
    private boolean croitIlRapidement; // Croissance rapide du sapin
    private boolean fournitIlPriveeAnnéeEntiere; // Fournit-il une privacy toute l'année ?
    private String couleurFeuillage; // Couleur du feuillage
    private String formeArbre;      // Forme de l'arbre 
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
    public Sapin(int id, String postalCode, double height, int age, String condition, boolean usedForHolidays, double needleLength){
        super(id, "Sapin", postalCode, height, age, "Hiver", condition);
        this.usedForHolidays = usedForHolidays;
        this.needleLength = needleLength;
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
   

}

