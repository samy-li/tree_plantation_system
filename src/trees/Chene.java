package trees;
/**
 * Classe représentant un Chêne.
 */
public class Chene extends Tree implements ArbreOmbre, ArbreSculptural {
    private boolean producesAcorns;
    private double tailleCanopée;
    private String densiteFeuille;
    private boolean ombreDensifiee;
    private boolean adapteAuxZonesUrbaines;
    private String typeSystemeRacinaire;
    private String formeArbre;
    private String textureEcaille;
    private String modeCroissance;
    private boolean adaptePourLaTailleArtistique;
 /**
     * Constructeur de la classe OakTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le chêne est localisé.
     * @param height La hauteur du chêne en mètres.
     * @param age L'âge du chêne en années.
     * @param condition L'état du chêne 
     * @param producesAcorns Indique si le chêne produit des glands.
     * @param woodType Le type de bois du chêne.
     * @param leavesPerBranch Le nombre de feuilles par branche.
     */

     public Chene(int id,String type, String postalCode, double height, int age,String season, String condition, boolean producesAcorns,
     double tailleCanopée, String densiteFeuille, boolean ombreDensifiee, boolean adapteAuxZonesUrbaines,
     String typeSystemeRacinaire, String formeArbre, String textureEcaille, String modeCroissance,
     boolean adaptePourLaTailleArtistique) {

super(id, type, postalCode, height, age, season, condition);


this.producesAcorns = producesAcorns;
this.tailleCanopée = tailleCanopée;
this.densiteFeuille = densiteFeuille;
this.ombreDensifiee = ombreDensifiee;
this.adapteAuxZonesUrbaines = adapteAuxZonesUrbaines;
this.typeSystemeRacinaire = typeSystemeRacinaire;
this.formeArbre = formeArbre;
this.textureEcaille = textureEcaille;
this.modeCroissance = modeCroissance;
this.adaptePourLaTailleArtistique = adaptePourLaTailleArtistique;
}

    public Chene(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Chene", postalCode, height, age, season, etat);
    }

    /**
     * Simule la production de glands.
     */
public void produceAcorns(){
    if (producesAcorns) {
        System.out.println("Le chêne " + getId() + " produit des glands.");
    } else {
        System.out.println("Le chêne " + getId() + " ne produit pas de glands.");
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
public String obtenirFormeArbre() {
    return formeArbre;
}
@Override
public String obtenirTextureEcaille() {
    return textureEcaille;
}
@Override
    public String obtenirModeCroissance() {
        return modeCroissance;
    }
    @Override
    public boolean estAdaptePourLaTailleArtistique() {
        return adaptePourLaTailleArtistique;
    }
    public void afficherInformations() {
        System.out.println("Arbre: " + super.afficherDetails());
        System.out.println("Taille de la Canopée rst  " + obtenirTailleCanopée() + " m");
        System.out.println("Densité des Feuilles est" + obtenirDensiteFeuille());
        System.out.println("Ombre Densifiée est  " + (fournitOmbreDensifiee() ? "Oui" : "Non"));
        System.out.println("est il adaptee aux Zones Urbaines: " + (estAdapteAuxZonesUrbaines() ? "Oui" : "Non"));
        System.out.println("Type de Système Racinaire est " + obtenirTypeSystemeRacinaire());
        System.out.println("Forme de l'Arbre est " + obtenirFormeArbre());
        System.out.println("Texture de l'Écorce est " + obtenirTextureEcaille());
        System.out.println("Mode de Croissance est  " + obtenirModeCroissance());
        System.out.println("wat il adaptee la Taille Artistique " + (estAdaptePourLaTailleArtistique() ? "Oui" : "Non"));
    }
}