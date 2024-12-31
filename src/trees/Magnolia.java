package trees;
/**
 * Classe représentant un Magnolia.
 */

public class Magnolia extends Tree implements ArbreAFleurs, ArbreOrnamental, ArbreSculptural{

    private String flowerType;           // Type de fleurs (e.g., "Grande fleur")
    private String flowerColor;          // Couleur des fleurs
    private String flowerShape;          // Forme des fleurs
    private String flowerFragrance;      // Parfum des fleurs
    private int floweringPeriod;         // Période de floraison en mois
    private String foliageColor;         // Couleur du feuillage
    private String treeShape;            // Forme générale de l'arbre
    private String barkTexture;          // Texture de l'écorce
    private String growthMode;           // Mode de croissance de l'arbre
    private boolean artisticPruning;     // Indique si l'arbre est adapté à la taille artistique


     /**
     * Constructeur de la classe MagnoliaTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le magnolia est localisé.
     * @param height La hauteur du magnolia en mètres.
     * @param age L'âge du magnolia en années.
     * @param condition L'état du magnolia
     * @param flowerColor La couleur des fleurs.
     */
    public Magnolia(
        int id,String type, String postalCode, double height, int age,String season, String condition,
        String flowerType, String flowerColor, String flowerShape, String flowerFragrance, int floweringPeriod,
        String foliageColor, String treeShape, String barkTexture, String growthMode, boolean artisticPruning
    ) {
        super(id, type,postalCode, height, age, season,condition);
        this.flowerType = flowerType;
        this.flowerColor = flowerColor;
        this.flowerShape = flowerShape;
        this.flowerFragrance = flowerFragrance;
        this.floweringPeriod = floweringPeriod;
        this.foliageColor = foliageColor;
        this.treeShape = treeShape;
        this.barkTexture = barkTexture;
        this.growthMode = growthMode;
        this.artisticPruning = artisticPruning;
    }

    public Magnolia(int id, String postalCode, double height, int age, String season, String etat) {
        super(id,"Magnolia", postalCode, height,age, season, etat );
    }


    /**
     * Simule la floraison du magnolia.
     */
    public void bloom(){
        System.out.println("Le magnolia " + getId() + " fleurit avec des fleurs de couleur " + flowerColor );
    }
    @Override
    public String obtenirTypeFleur() {
        return flowerType;
    }
    @Override
    public String obtenirCouleurFleur() {
        return flowerColor;
    }
    @Override
    public String obtenirFormeFleur() {
        return flowerShape;
    }
    @Override
    public String obtenirParfumFleur() {
        return flowerFragrance;
    }
    @Override
    public int obtenirPeriodeFloraison() {
        return floweringPeriod;
    }
    @Override
    public String obtenirCouleurFeuillage() {
        return foliageColor;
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
        return artisticPruning;
    }
    public void afficherInformations() {
        System.out.println("Magnolia ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Type de fleurs: " + obtenirTypeFleur());
        System.out.println("Couleur des fleurs: " + obtenirCouleurFleur());
        System.out.println("Forme des fleurs: " + obtenirFormeFleur());
        System.out.println("Parfum des fleurs: " + obtenirParfumFleur());
        System.out.println("Période de floraison: " + obtenirPeriodeFloraison() + " mois");
        System.out.println("Couleur du feuillage: " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
        System.out.println("Texture de l'écorce: " + obtenirTextureEcaille());
        System.out.println("Mode de croissance: " + obtenirModeCroissance());
        System.out.println("Adapté à la taille artistique: " + (estAdaptePourLaTailleArtistique() ? "Oui" : "Non"));
    }
}
