package trees;

public class Jacaranda extends Tree {
    private String flowerColor;
    private String leafShape;
    
    /**
     * Constructeur de la classe JacarandaTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le jacaranda est localisé.
     * @param height La hauteur du jacaranda en mètres.
     * @param age L'âge du jacaranda en années.
     * @param condition L'état du jacaranda 
     * @param flowerColor La couleur des fleurs.
     * @param leafShape La forme des feuilles.
     */
    public Jacaranda(int id,String type, String postalCode, double height, int age,String season, String condition, String flowerColor, String leafShape){
        super(id, type,postalCode, height, age,  season,condition);
        this.flowerColor = flowerColor;
        
    }

    public Jacaranda(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Jacaranda", postalCode, height, age, season, etat);
    }

    /**
     * Simule la floraison du jacaranda.
     */
    public void flower(){
        System.out.println("Le jacaranda " + getId() + " fleurit avec des fleurs de couleur " + flowerColor + ".");
    }
    /**
     * Décrit la forme des feuilles du jacaranda.
     */
    public void describeLeaves() {
        System.out.println("Les feuilles du jacaranda " + getId() + " ont une forme " + leafShape + ".");
    }
}
