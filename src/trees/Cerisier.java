package trees;

public class Cerisier extends Tree implements ArbreAFleurs, ArbreOrnamental {
    
    private boolean isFragrant;
    private String typeFleur;
    private String couleurFleur;
    private String formeFleur;
    private String parfumFleur;
    private int periodeFloraison;
    private String couleurFeuillage;
    private String formeArbre;
    
    public Cerisier(int id,String type, String postalCode, double height, int age, String season,String condition, String bloomingSeason, 
                    boolean isFragrant, String typeFleur, String couleurFleur, String formeFleur, 
                    String parfumFleur, int periodeFloraison, String couleurFeuillage, String formeArbre) {
        super(id,type,  postalCode, height, age, season, condition);
        
        this.isFragrant = isFragrant;
        this.typeFleur = typeFleur;
        this.couleurFleur = couleurFleur;
        this.formeFleur = formeFleur;
        this.parfumFleur = parfumFleur;
        this.periodeFloraison = periodeFloraison;
        this.couleurFeuillage = couleurFeuillage;
        this.formeArbre = formeArbre;
    }

    public Cerisier(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Cerisier",  postalCode, height, age, season, etat);
    }

    public void diffuseParfum(){
        if (isFragrant) {
            System.out.println("Le cerisier " + getId() + " diffuse un doux parfum.");
        } else {
            System.out.println("Le cerisier " + getId() + " n'a pas de parfum.");
        }
    }
    public void uniqueAction() {
        diffuseParfum();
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
    public String obtenirFormeFleur() {
        return formeFleur; 
    }
    public void afficherInformations() {
        System.out.println("Arbre: " + super.afficherDetails());
        System.out.println("Type de Fleur est  " + obtenirTypeFleur());
        System.out.println("Couleur de Fleur est  " + obtenirCouleurFleur());
        System.out.println("Forme de Fleur est  " + obtenirFormeFleur());
        System.out.println("Parfum de Fleur est  " + obtenirParfumFleur());
        System.out.println("Période de Floraison est  " + obtenirPeriodeFloraison() );
        System.out.println("Couleur du Feuillage " + obtenirCouleurFeuillage());
        System.out.println("Forme de l'Arbre " + obtenirFormeArbre());
    }
}

