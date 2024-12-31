package trees;
/**
 * Classe représentant un Érable.
 */  

public class Maple extends Tree {
    
    private boolean producesSap;
    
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
    public Maple(int id, String postalCode, double height, int age, String condition, boolean producesSap){
        
            super(id, "Érable", postalCode, height, age, "Printemps", condition);
            this.producesSap = producesSap;
    }

    public Maple(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Maple", postalCode, height, age, season, etat);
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
