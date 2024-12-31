package trees;
/**
 * Classe représentant un Orme.
 */

public class Orme extends Tree  implements ArbreOmbre, ArbreOrnamental{
    private int shadeCoverage;             // Couverture d'ombre en m²
    private double leafSize;               // Taille des feuilles en cm
    private String leafColor;              // Couleur des feuilles
    private String treeShape;              // Forme de l'arbre
    private String leafDensity;            // Densité du feuillage
    private boolean denseShade;            // Indique si l'arbre fournit une ombre dense
    private boolean urbanAdaptation;       // Adaptation aux zones urbaines
    private String rootSystemType;         // Type de système racinaire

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
    public Orme(int id,String type, String postalCode, double height, int age, String season,String condition, int shadeCoverage, double leafSize,
    String leafColor, String treeShape, String leafDensity, boolean denseShade, boolean urbanAdaptation, String rootSystemType) {
super(id, type,postalCode, height, age,season,  condition);
this.shadeCoverage = shadeCoverage;
this.leafSize = leafSize;
this.leafColor = leafColor;
this.treeShape = treeShape;
this.leafDensity = leafDensity;
this.denseShade = denseShade;
this.urbanAdaptation = urbanAdaptation;
this.rootSystemType = rootSystemType;
}

    public Orme(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Orme", postalCode, height, age, season, etat);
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
    @Override
    public String obtenirCouleurFeuillage() {
        return leafColor;
    }
    @Override
    public String obtenirFormeArbre() {
        return treeShape;
    }
    @Override
public double obtenirTailleCanopée() {
    return getHeight() * 0.8; 
}
@Override
public String obtenirDensiteFeuille() {
    return leafDensity;
}
@Override
public boolean fournitOmbreDensifiee() {
    return denseShade;
}
@Override
public boolean estAdapteAuxZonesUrbaines() {
    return urbanAdaptation;
}
@Override
    public String obtenirTypeSystemeRacinaire() {
        return rootSystemType;
    }
    public void afficherInformations() {
        System.out.println("Orme ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Couverture d'ombre: " + shadeCoverage + " m²");
        System.out.println("Taille des feuilles: " + leafSize + " cm");
        System.out.println("Couleur des feuilles: " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
        System.out.println("Densité de feuillage: " + obtenirDensiteFeuille());
        System.out.println("Ombre dense: " + (fournitOmbreDensifiee() ? "Oui" : "Non"));
        System.out.println("Adapté aux zones urbaines: " + (estAdapteAuxZonesUrbaines() ? "Oui" : "Non"));
        System.out.println("Type de système racinaire: " + obtenirTypeSystemeRacinaire());
        System.out.println("Taille de la canopée: " + obtenirTailleCanopée() + " m");
    }
}

