package trees;
/**
 * Classe représentant un Érable Japonais.
 */
 /**
     * Constructeur de la classe JapaneseMapleTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où l'érable japonais est localisé.
     * @param height La hauteur de l'érable japonais en mètres.
     * @param age L'âge de l'érable japonais en années.
     * @param condition L'état de l'érable japonais (ex. : bon, malade).
     * @param leafColor La couleur des feuilles de l'érable japonais.
     */
public class ErableJaponais extends Tree implements ArbreOrnamental, ArbreSculptural  {
    private String leafColor;               // Couleur des feuilles
    private String treeShape;               // Forme générale de l'arbre
    private String barkTexture;             // Texture de l'écorce
    private String growthMode;              // Mode de croissance de l'arbre
    private boolean isSuitableForArtisticPruning; // Adapté à la taille artistique


    public ErableJaponais(int id, String type,String postalCode, double height, int age,String season,String condition, String leafColor, 
    String treeShape, String barkTexture, String growthMode, boolean isSuitableForArtisticPruning) {
super(id, type,postalCode, height, age,season, condition);
this.leafColor = leafColor;
this.treeShape = treeShape;
this.barkTexture = barkTexture;
this.growthMode = growthMode;
this.isSuitableForArtisticPruning = isSuitableForArtisticPruning;
}

     public ErableJaponais(int id, String postalCode, double height, int age, String season, String etat) {
         super(id, "ErableJaponais", postalCode, height, age, season, etat);
     }

     /**
     * Affiche la couleur des feuilles de l'érable japonais.
     */
    public void displayLeafColor(){
        System.out.println("L'érable japonais " + getId() + " a des feuilles de couleur " + leafColor + ".");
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
    public String obtenirTextureEcaille() {
        return barkTexture;
    }
    @Override
    public String obtenirModeCroissance() {
        return growthMode;
    }
    @Override
    public boolean estAdaptePourLaTailleArtistique() {
        return isSuitableForArtisticPruning;
    }
    public void afficherInformations() {
        System.out.println("Érable Japonais ID " + getId());
        System.out.println("Hauteur : " + getHeight() + " mètres");
        System.out.println("Âge : " + getAge() + " ans");
        System.out.println("État : " + getCondition());
        displayLeafColor();
        System.out.println("Forme de l'arbre : " + obtenirFormeArbre());
        System.out.println("Texture de l'écorce : " + obtenirTextureEcaille());
        System.out.println("Mode de croissance : " + obtenirModeCroissance());
        System.out.println("Adapté à la taille artistique : " + (estAdaptePourLaTailleArtistique() ? "Oui" : "Non"));
    }
}
