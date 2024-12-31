package trees;
/**
 * Classe représentant un Pin.
 */
public class Pin extends Tree implements ArbreBriseVent, ArbreOrnamental  {
    private int coneCount;             // Nombre de cônes produits par le pin
    private String couleurFeuillage;   // Couleur du feuillage
    private String formeArbre;         // Forme ornementale de l'arbre
    private String densiteCanopée;     // Densité de la canopée
    private String typeSystemeRacinaire; // Type de système racinaire
    private boolean croissanceRapide; // Indique si l'arbre croit rapidement
    private boolean priveeAnnéeEntiere; // Indique si l'arbre fournit de l'intimité toute l'année

    /**
     * Constructeur de la classe PineTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le pin est localisé.
     * @param height La hauteur du pin en mètres.
     * @param age L'âge du pin en années.
     * @param condition L'état du pin 
     * @param coneCount Le nombre de cônes produits par le pin.
     */
    public Pin(
        int id,
        String type,
        String postalCode,
        double height,
        int age,
        String season, 
        String condition,
        int coneCount,
        String couleurFeuillage,
        String formeArbre,
        String densiteCanopée,
        String typeSystemeRacinaire,
        boolean croissanceRapide,
        boolean priveeAnnéeEntiere
    ) {
        
        super(id,type, postalCode, height, age, season, condition);
        
        
        this.coneCount = coneCount;
        this.couleurFeuillage = couleurFeuillage;
        this.formeArbre = formeArbre;
        this.densiteCanopée = densiteCanopée;
        this.typeSystemeRacinaire = typeSystemeRacinaire;
        this.croissanceRapide = croissanceRapide;
        this.priveeAnnéeEntiere = priveeAnnéeEntiere;
    }

    public Pin(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Pin", postalCode, height, age, season, etat);
    }


    /**
     * Simule la chute des pommes de pin.
     */
    public void dropCones() {
        System.out.println("Le pin " + getId() + " laisse tomber " + coneCount + " pommes de pin.");
    }
    @Override
    public String obtenirCouleurFeuillage() {
        return couleurFeuillage;
    }
    @Override
    public String obtenirFormeArbre() {
        return formeArbre;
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
        return croissanceRapide;
    }
    @Override
    public boolean fournitIlPriveeAnnéeEntiere() {
        return priveeAnnéeEntiere;
    }
    public void afficherInformations() {
        System.out.println("Arbre " + super.afficherDetails());
        System.out.println("Nombre de cônes est  " + coneCount);
        System.out.println("Couleur du feuillage est  " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'arbre est " + obtenirFormeArbre());
        System.out.println("Densité de la canopée est  " + obtenirDensiteCanopée());
        System.out.println("Hauteur est  " + obtenirHauteur() + " m");
        System.out.println("Type de système racinaire: " + obtenirTypeSystemeRacinaire());
        System.out.println("Croissance rapide: " + (croitIlRapidement() ? "Oui" : "Non"));
        System.out.println("Fournit de l'intimité toute l'année: " + (fournitIlPriveeAnnéeEntiere() ? "Oui" : "Non"));
    }
}


