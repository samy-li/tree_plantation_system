package trees;

public class Cedre extends Tree implements ArbreBriseVent, ArbreOrnamental  {
    private String woodAroma;            // Odeur du bois du cèdre
    private String couleurFeuillage;     // Couleur du feuillage
    private String formeArbre;           // Forme ornementale de l'arbre
    private String densiteCanopée;       // Densité de la canopée
    private String typeSystemeRacinaire; // Type de système racinaire
    private boolean croissanceRapide;   // Indique si le cèdre a une croissance rapide
    private boolean priveeAnnéeEntiere; // Fournit-il de l'intimité toute l'année
    /**
     * Constructeur de la classe CedarTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le cèdre est localisé.
     * @param height La hauteur du cèdre en mètres.
     * @param age L'âge du cèdre en années.
     * @param condition L'état du cèdre
     * @param woodAroma L'odeur du bois du cèdre.
     */
    public Cedre(
        int id,
        String type,
        String postalCode,
        double height,
        int age,
        String season,
        String condition,
        String woodAroma,
        String couleurFeuillage,
        String formeArbre,
        String densiteCanopée,
        String typeSystemeRacinaire,
        boolean croissanceRapide,
        boolean priveeAnnéeEntiere
    ) {
        
        super(id, type, postalCode, height, age, season, condition);
    
        
        this.woodAroma = woodAroma;
        this.couleurFeuillage = couleurFeuillage;
        this.formeArbre = formeArbre;
        this.densiteCanopée = densiteCanopée;
        this.typeSystemeRacinaire = typeSystemeRacinaire;
        this.croissanceRapide = croissanceRapide;
        this.priveeAnnéeEntiere = priveeAnnéeEntiere;
    }

    public Cedre(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, postalCode, height, age, season);
    }

    /**
     * Décrit l'arôme du bois du cèdre.
     */
    public void describeAroma(){
        System.out.println("Le cèdre " + getId() + " a une odeur de bois : " + woodAroma + ".");
    }
    public void uniqueAction() {
        describeAroma();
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
        System.out.println("Arbre  " + super.afficherDetails());
        System.out.println("Odeur du bois est " + woodAroma);
        System.out.println("Couleur du feuillage: " + obtenirCouleurFeuillage());
        System.out.println("Forme ornementale de l'arbre est " + obtenirFormeArbre());
        System.out.println("Densité de la canopée est  " + obtenirDensiteCanopée());
        System.out.println("Hauteur est  " + obtenirHauteur() + " m");
        System.out.println("Type de système racinaire: " + obtenirTypeSystemeRacinaire());
        System.out.println("Croissance rapide: " + (croitIlRapidement() ? "Oui" : "Non"));
        System.out.println("Fournit de l'intimité toute l'année: " + (fournitIlPriveeAnnéeEntiere() ? "Oui" : "Non"));
    }
}
