package trees;
/**
 * Classe représentant un Sapin.
 */

public class Fir extends Tree {
    private boolean usedForHolidays;
    private double needleLength;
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
    public Fir(int id, String postalCode, double height, int age, String condition, boolean usedForHolidays, double needleLength){
        super(id, "Sapin", postalCode, height, age, "Hiver", condition);
        this.usedForHolidays = usedForHolidays;
        this.needleLength = needleLength;
    }

    public Fir(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Fir", postalCode, height, age, season, etat);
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

