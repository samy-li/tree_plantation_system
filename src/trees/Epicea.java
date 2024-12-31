package trees;

public class Epicea extends Tree implements ArbreBriseVent, ArbreOrnamental {
    /**
 * Classe représentant un Épicéa.
 */
private int coneProduction; // Nombre de cônes produits par l'épicéa
private String typeSystemeRacinaire; // Le type du système racinaire

private String densiteCanopée; // Densité de la canopée
private boolean croitIlRapidement; // Indique si l'épicéa croît rapidement
private boolean fournitIlPriveeAnnéeEntiere; // Indique si l'épicéa fournit une privacy toute l'année
private String couleurFeuillage; // Couleur du feuillage
private String formeArbre; // Forme générale de l'arbre

     /**
     * Constructeur de la classe SpruceTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'épicéa est localisé.
     * @param height La hauteur de l'épicéa en mètres.
     * @param age L'âge de l'épicéa en années.
     * @param condition L'état de l'épicéa
     * @param coneProduction Le nombre de cônes produits par l'épicéa.
     */

    
     public Epicea(int id,String type, String postalCode, double height, int age,String season, String condition, int coneProduction,
                  String densiteCanopée, boolean croitIlRapidement, boolean fournitIlPriveeAnnéeEntiere,
                  String couleurFeuillage, String formeArbre, String typeSystemeRacinaire) {
        super(id, type, postalCode, height, age, season,condition);
        this.coneProduction = coneProduction;
        this.densiteCanopée = densiteCanopée;
        this.croitIlRapidement = croitIlRapidement;
        this.fournitIlPriveeAnnéeEntiere = fournitIlPriveeAnnéeEntiere;
        this.couleurFeuillage = couleurFeuillage;
        this.formeArbre = formeArbre;
        this.typeSystemeRacinaire = typeSystemeRacinaire; 
    }

    public Epicea(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Epicea", postalCode, height, age, season, etat);
    }

    /**
     * Simule la production de cônes.
     */
    public void produceCones(){
        System.out.println("L'épicéa " + getId() + " produit " + coneProduction + " cônes cette année.");

    }
     /**
     * Teste la résilience de l'épicéa en hiver en fonction de son état.
     */
    public void checkWinterResilience(){
        if ("Excellent".equalsIgnoreCase(getCondition()) || "Bon".equalsIgnoreCase(getCondition())) {
            System.out.println("L'épicéa " + getId() + " est résilient face aux conditions hivernales.");
        } else {
            System.out.println("L'épicéa " + getId() + " nécessite des soins pour survivre à l'hiver.");
        }
    }
    @Override
    public String obtenirDensiteCanopée() {
        return densiteCanopée;
    }
    @Override
    public double obtenirHauteur() {
        return getHeight();
    }
    @Override
    public String obtenirTypeSystemeRacinaire() {
        return typeSystemeRacinaire; 
    }
    @Override
    public boolean croitIlRapidement() {
        return croitIlRapidement;
    }
    @Override
    public boolean fournitIlPriveeAnnéeEntiere() {
        return fournitIlPriveeAnnéeEntiere;
    }
    @Override
    public String obtenirCouleurFeuillage() {
        return couleurFeuillage;
    }
    @Override
    public String obtenirFormeArbre() {
        return formeArbre;
    }
     // Méthode pour afficher les informations de l'épicéa
     public void afficherInformations() {
        System.out.println("Épicéa ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("Condition: " + getCondition());
        System.out.println("Production de cônes: " + coneProduction);
        System.out.println("Densité de la canopée: " + obtenirDensiteCanopée());
        System.out.println("Croît-il rapidement " + (croitIlRapidement ? "Oui" : "Non"));
        System.out.println("Fournit-il de la privacy toute l'année? " + (fournitIlPriveeAnnéeEntiere ? "Oui" : "Non"));
        System.out.println("Couleur du feuillage: " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
        System.out.println("Système racinaire: " + obtenirTypeSystemeRacinaire());
    }

}
