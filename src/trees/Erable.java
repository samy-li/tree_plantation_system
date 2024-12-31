package trees;
/**
 * Classe représentant un Érable.
 */  

public class Erable extends Tree   implements ArbreOmbre, ArbreOrnamental, ArbreAFleurs{
    
    private boolean producesSap;
    private boolean producesFlowers;  // Si l'arbre produit des fleurs
    private double tailleCanopée;     // Taille de la canopée pour l'ombre
    private String densiteFeuille;    // Densité des feuilles pour l'ombre
    private boolean ombreDensifiee;   // Si l'arbre fournit une ombre dense
    private boolean adapteAuxZonesUrbaines;  // Si l'arbre est adapté aux zones urbaines
    private String typeSystemeRacinaire;     // Type du système racinaire
    private String couleurFeuillage;         // Couleur du feuillage pour l'ornement
    private String formeArbre;              // Forme de l'arbre pour l'ornement
    private String typeFleur;               // Type de fleur si produit des fleurs
    private String couleurFleur;            // Couleur de la fleur si l'arbre en produit
    private String formeFleur;              // Forme de la fleur
    private String parfumFleur;             // Parfum de la fleur
    private int periodeFloraison;           // Période de floraison


    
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
    public Erable(int id, String type,String postalCode, double height, int age,String season, String condition, String bloomingSeason,
    boolean producesFlowers, double tailleCanopée, String densiteFeuille, boolean ombreDensifiee,
    boolean adapteAuxZonesUrbaines, String typeSystemeRacinaire, String couleurFeuillage,
    String formeArbre, String typeFleur, String couleurFleur, String formeFleur, 
    String parfumFleur, int periodeFloraison) {
super(id,type,postalCode, height, age, season, condition);

this.producesFlowers = producesFlowers;
this.tailleCanopée = tailleCanopée;
this.densiteFeuille = densiteFeuille;
this.ombreDensifiee = ombreDensifiee;
this.adapteAuxZonesUrbaines = adapteAuxZonesUrbaines;
this.typeSystemeRacinaire = typeSystemeRacinaire;
this.couleurFeuillage = couleurFeuillage;
this.formeArbre = formeArbre;
this.typeFleur = typeFleur;
this.couleurFleur = couleurFleur;
this.formeFleur = formeFleur;
this.parfumFleur = parfumFleur;
this.periodeFloraison = periodeFloraison;
}

    public Erable(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Erable", postalCode, height, age, season, etat);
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
    @Override
    public String obtenirCouleurFeuillage() {
        return couleurFeuillage;
    }
    @Override
    public String obtenirFormeArbre() {
        return formeArbre;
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
    
    public void diffuserParfum() {
        if (producesFlowers) {
            System.out.println("L'érable diffuse un parfum ");
        } else {
            System.out.println("L'érable ne diffuse pas de parfum");
        }
    }
    public void afficherInformations() {
        System.out.println("Arbre: " + super.afficherDetails());
        System.out.println("Taille de la Canopée" + obtenirTailleCanopée() );
        System.out.println("Densité des Feuilles " + obtenirDensiteFeuille());
        System.out.println("Fournit une Ombre Densifiée " + (fournitOmbreDensifiee() ? "Oui" : "Non"));
        System.out.println("Adapté aux Zones Urbaines " + (estAdapteAuxZonesUrbaines() ? "Oui" : "Non"));
        System.out.println("Type de Système Racinaire " + obtenirTypeSystemeRacinaire());
        System.out.println("Couleur du Feuillage:" + obtenirCouleurFeuillage());
        System.out.println("Forme de l'Arbre:" + obtenirFormeArbre());
        System.out.println("Type de Fleur " + obtenirTypeFleur());
        System.out.println("Couleur de la Fleur " + obtenirCouleurFleur());
        System.out.println("Forme de la Fleur " + obtenirFormeFleur());
        System.out.println("Parfum de la Fleur " + obtenirParfumFleur());
        System.out.println("Période de Floraison" + obtenirPeriodeFloraison() );
    }
}
