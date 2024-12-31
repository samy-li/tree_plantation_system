package trees;

/**
 * Classe représentant un Manguier.
 * Hérite de la classe abstraite Tree.
 */
public class Manguier extends Tree implements ArbreAFleurs, ArbreOrnamental  {
    private static final int IDEAL_TEMPERATURE = 10;
    private double fruitSize;            // Taille moyenne des mangues en grammes
    private String leafColor;           // Couleur des feuilles
    private String treeShape;           // Forme générale de l'arbre
    private String flowerType;          // Type de fleur
    private String flowerColor;         // Couleur des fleurs
    private String flowerShape;         // Forme des fleurs
    private String flowerFragrance;     // Parfum des fleurs
    private int floweringPeriod;        // Période de floraison en mois
    /**
     * Constructeur de la classe MangoTree.
     *
     * @param id L'identifiant unique de l'arbre.
     * @param postalCode Le code postal où le manguier est localisé.
     * @param height La hauteur du manguier en mètres.
     * @param age L'âge du manguier en années.
     * @param condition L'état actuel du manguier
     * @param fruitSize La taille moyenne des mangues produites en grammes.
     */
    public Manguier(int id,String type, String postalCode, double height, int age, String season,String condition, double fruitSize,
                    String leafColor, String treeShape, String flowerType, String flowerColor,
                    String flowerShape, String flowerFragrance, int floweringPeriod) {
        super(id, type, postalCode, height, age,season, condition);

        if (fruitSize < 0) {
            throw new IllegalArgumentException("La taille des fruits doit être positive.");
        }
        if (floweringPeriod <= 0 || floweringPeriod > 12) {
            throw new IllegalArgumentException("La période de floraison doit être entre 1 et 12 mois.");
        }

        this.fruitSize = fruitSize;
        this.leafColor = leafColor;
        this.treeShape = treeShape;
        this.flowerType = flowerType;
        this.flowerColor = flowerColor;
        this.flowerShape = flowerShape;
        this.flowerFragrance = flowerFragrance;
        this.floweringPeriod = floweringPeriod;
    }

    public Manguier(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Manguier", postalCode, height, age, season, etat);
    }

    /**
     * Définit une nouvelle taille moyenne pour les mangues.
     *
     * @param fruitSize La nouvelle taille moyenne des mangues en grammes.
     */
    public void setFruitSize(double fruitSize) {
        if (fruitSize < 0) {
            throw new IllegalArgumentException("La taille des fruits doit être positive.");
        }
        this.fruitSize = fruitSize;
    }
    /**
     * Obtient la taille moyenne des mangues produites par le manguier.
     *
     * @return La taille moyenne des mangues en grammes.
     */
    public double getFruitSize(){
        return fruitSize;
    }
    /**
     * Simule la production de mangues par le manguier.
     */
    public void produceMangoes(){
        System.out.println("Le manguier ID: " + getId() + " produit des mangues de " + fruitSize + " grammes.");
    }
    /**
     * Teste l'adaptation climatique du manguier en fonction de la température actuelle.
     *
     * @param currentTemperature La température actuelle en °C.
     */
    public void testClimateAdaptation(double currentTemperature) {
        if (currentTemperature >= IDEAL_TEMPERATURE - 5 && currentTemperature <= IDEAL_TEMPERATURE + 5) {
            System.out.println("Le manguier ID: " + getId() + " s'adapte bien au climat actuel de " + currentTemperature + "°C.");
        } else {
            System.out.println("Le manguier ID: " + getId() + " a des difficultés à s'adapter au climat de " + currentTemperature + "°C.");
        }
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
    public void afficherInformations() {
        System.out.println("Manguier ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Couleur des feuilles: " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
        System.out.println("Type de fleur: " + obtenirTypeFleur());
        System.out.println("Couleur des fleurs: " + obtenirCouleurFleur());
        System.out.println("Forme des fleurs: " + obtenirFormeFleur());
        System.out.println("Parfum des fleurs: " + obtenirParfumFleur());
        System.out.println("Période de floraison: " + obtenirPeriodeFloraison() + " mois");
        System.out.println("Taille des fruits: " + fruitSize + " grammes");
    }

}

