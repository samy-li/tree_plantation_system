package trees;

public class Bouleau extends Tree implements ArbreOrnamental, ArbreOmbre{
    
    private String barkTexture;             // Texture de l'écorce
    private int coldResistance;             // Résistance au froid 
    private String leafColor;              // Couleur des feuilles
    private double canopySize;             // Taille de la canopée en mètres
    private String leafDensity;            // Densité du feuillage
    private boolean denseShade;            // Indique si l'arbre fournit une ombre dense
    private boolean urbanAdaptation;       // Adaptation aux zones urbaines
    private String rootSystemType;         // Type de système racinaire
    private String treeShape;              // Forme générale de l'arbre
    public Bouleau(int id, String postalCode, double height, int age, String condition,
    String barkTexture, int coldResistance, String leafColor, double canopySize, 
    String leafDensity, boolean denseShade, boolean urbanAdaptation, String rootSystemType, 
    String treeShape) {
super(id, "Bouleau", postalCode, height, age, "Hiver", condition);
this.barkTexture = barkTexture;
this.coldResistance = coldResistance;
this.leafColor = leafColor;
this.canopySize = canopySize;
this.leafDensity = leafDensity;
this.denseShade = denseShade;
this.urbanAdaptation = urbanAdaptation;
this.rootSystemType = rootSystemType;
this.treeShape = treeShape;
}
     /**
     * Simule la perte de l'écorce du bouleau.
     */
    public void shedBark() {
        System.out.println("Le bouleau " + getId() + " perd son écorce avec une texture " + barkTexture + ".");
    }
    
    public void testColdResistance() {
    if (coldResistance >= 8) {

            
        System.out.println("Le bouleau " + getId() + " est très résistant au froid.");
    } else {
        System.out.println("Le bouleau " + getId() + " ne résiste pas bien au froid.");
    }

}
public void uniqueAction(){
shedBark();
        testColdResistance();}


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
            return canopySize;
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
        System.out.println("Bouleau ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Texture de l'écorce: " + barkTexture);
        System.out.println("Résistance au froid: " + (coldResistance >= 8 ? "Élevée" : "Faible"));
        System.out.println("Couleur des feuilles: " + obtenirCouleurFeuillage());
        System.out.println("Taille de la canopée: " + obtenirTailleCanopée() + " m");
        System.out.println("Densité de feuillage: " + obtenirDensiteFeuille());
        System.out.println("Ombre dense: " + (fournitOmbreDensifiee() ? "Oui" : "Non"));
        System.out.println("Adapté aux zones urbaines: " + (estAdapteAuxZonesUrbaines() ? "Oui" : "Non"));
        System.out.println("Type de système racinaire: " + obtenirTypeSystemeRacinaire());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
    }
}
