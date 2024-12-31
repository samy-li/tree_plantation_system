package trees;

public class Pommier extends Tree implements ArbreAFleurs, ArbreOrnamental, ArbreOmbre {
    private int fruitCount;                // Nombre de fruits produits par le pommier
    private String couleurFleur;           // Couleur des fleurs
    private String typeFleur;              // Type des fleurs 
    private String formeFleur;             // Forme des fleurs
    private String parfumFleur;            // Description du parfum des fleurs
    private int periodeFloraison;          // Période de floraison en mois
    private String couleurFeuillage;       // Couleur du feuillage
    private String formeArbre;             // Forme générale de l'arbre
    private double tailleCanopée;          // Taille de la canopée en mètres
    private String densiteFeuille;         // Densité du feuillage
    private boolean ombreDensifiee;        // Indique si l'arbre fournit une ombre dense
    private boolean adapteAuxZonesUrbaines; // Indique si l'arbre est adapté aux zones urbaines
    private String typeSystemeRacinaire;   // Type de système racinaire 


    /**
     * Constructeur de la classe Apple
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le pommier est localisé.
     * @param height La hauteur du pommier en mètres.
     * @param age L'âge du pommier en années.
     * @param condition L'état du pommier 
     * @param fruitCount Le nombre de fruits produits par le pommier.
     */
    public Pommier(int id,String type, String postalCode, double height, int age, String season, String condition, int fruitCount,
               String couleurFleur, String typeFleur, String formeFleur, String parfumFleur, int periodeFloraison,
               String couleurFeuillage, String formeArbre, double tailleCanopée, String densiteFeuille,
               boolean ombreDensifiee, boolean adapteAuxZonesUrbaines, String typeSystemeRacinaire) {

    super(id,type, postalCode, height, age, season, condition);

    
    this.fruitCount = fruitCount;
    this.couleurFleur = couleurFleur;
    this.typeFleur = typeFleur;
    this.formeFleur = formeFleur;
    this.parfumFleur = parfumFleur;
    this.periodeFloraison = periodeFloraison;
    this.couleurFeuillage = couleurFeuillage;
    this.formeArbre = formeArbre;
    this.tailleCanopée = tailleCanopée;
    this.densiteFeuille = densiteFeuille;
    this.ombreDensifiee = ombreDensifiee;
    this.adapteAuxZonesUrbaines = adapteAuxZonesUrbaines;
    this.typeSystemeRacinaire = typeSystemeRacinaire;
}

    public Pommier(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Pommier", postalCode, height, age, season, etat);
    }


    /**
     * Simule la récolte des fruits.
     */
    public void harvestFruits() {
        System.out.println("Le pommier " + getId() + " a produit " + fruitCount + " pommes.");
    }
    public void uniqueAction(){
        harvestFruits();
    }
    @Override
    public String obtenirTypeFleur() {
        return typeFleur;
    }
    @Override
    public String obtenirCouleurFleur() {
        return couleurFleur;
    }
    @Override
    public String obtenirFormeFleur() {
        return formeFleur;
    }
    @Override
    public String obtenirParfumFleur() {
        return parfumFleur;
    }
    @Override
    public int obtenirPeriodeFloraison() {
        return periodeFloraison;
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
    public double obtenirTailleCanopée() {
        return tailleCanopée;
    }
    @Override
    public String obtenirDensiteFeuille() {
        return densiteFeuille;
    }

    @Override
    public boolean fournitOmbreDensifiee() {
        return ombreDensifiee;
    }
    @Override
    public boolean estAdapteAuxZonesUrbaines() {
        return adapteAuxZonesUrbaines;
    }
    @Override
    public String obtenirTypeSystemeRacinaire() {
        return typeSystemeRacinaire;
    }

    public void afficherInformations() {
        System.out.println("Pommier ID " + getId());
        System.out.println("Hauteur est  " + getHeight() );
        System.out.println("Age: " + getAge() + " ans");
        System.out.println("Etat: " + getCondition());
        System.out.println("Fruits produits: " + fruitCount);
        System.out.println("Fleurs: Couleur - " + obtenirCouleurFleur() + ", Type - " + obtenirTypeFleur() +
                ", Forme - " + obtenirFormeFleur() + ", Parfum - " + obtenirParfumFleur());
        System.out.println("Période de floraison: " + obtenirPeriodeFloraison() + " mois");
        System.out.println("Feuillage: Couleur - " + obtenirCouleurFeuillage() + ", Densité - " + obtenirDensiteFeuille());
        System.out.println("Taille de la canopée: " + obtenirTailleCanopée() + " m");
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
        System.out.println("Ombre dense: " + (fournitOmbreDensifiee() ? "Oui" : "Non"));
        System.out.println("Adapté aux zones urbaines" + (estAdapteAuxZonesUrbaines() ? "Oui" : "Non"));
        System.out.println("Type de système racinaire  " + obtenirTypeSystemeRacinaire());
    }
}

