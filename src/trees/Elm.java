package trees;
/**
 * Classe représentant un Orme.
 */

public class Elm extends Tree {
    private int shadeCoverage;
    private double leafSize;
    /**
     * Constructeur de la classe ElmTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'orme est localisé.
     * @param height La hauteur de l'orme en mètres.
     * @param age L'âge de l'orme en années.
     * @param condition L'état de l'orme 
     * @param shadeCoverage La couverture d'ombre en m².
     * @param leafSize La taille des feuilles en cm.
     */
    public Elm(int id, String postalCode, double height, int age, String condition, int shadeCoverage, double leafSize){
        super(id, "Orme", postalCode, height, age, "Printemps", condition);
        this.shadeCoverage = shadeCoverage;
        this.leafSize = leafSize;
    }

    public Elm(int id, String postalCode, double height, int age, String season, String etat) {

        super(id, "Elm", postalCode, height, age, season, etat);
    }

    /**
     * Simule la couverture d'ombre par l'orme.
     */
    public void provideShade(){
        System.out.println("L'orme " + getId() + " couvre une zone de " + shadeCoverage + " m² avec son ombre.");
    }
    /**
     * Simule la chute des feuilles de l'orme.
     */
    public void dropLeaves() {
        System.out.println("L'orme " + getId() + " a laissé tomber des feuilles de taille " + leafSize + " cm.");
    }
}
