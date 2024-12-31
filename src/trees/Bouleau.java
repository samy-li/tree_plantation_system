package trees;

public class Bouleau extends Tree implements ArbreOrnamental, ArbreOmbre {

    private TreeAttributes attributes;
    public Bouleau(int id,String type, String postalCode, double height, int age,String season, String condition, TreeAttributes attributes) {
        super(id, type, postalCode, height, age, season, condition); // Exemple : type "Bouleau" et saison "Unknown"
        this.attributes = attributes;
    }

    public Bouleau(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Bouleau", postalCode, height, age, season, etat);
    }


    /**
     * Simule la perte de l'écorce du bouleau.
     */
    public void shedBark() {
        System.out.println("Le bouleau " + getId() + " perd son écorce avec une texture " + attributes.getBarkTexture() + ".");
    }

    /**
     * Teste la résistance au froid du bouleau.
     */
    public void testColdResistance() {
        if (attributes.getColdResistance() >= 8) {
            System.out.println("Le bouleau " + getId() + " est très résistant au froid.");
        } else {
            System.out.println("Le bouleau " + getId() + " ne résiste pas bien au froid.");
        }
    }

   

    @Override
    public String obtenirCouleurFeuillage() {
        return attributes.getLeafColor();
    }

    @Override
    public String obtenirFormeArbre() {
        return attributes.getTreeShape();
    }

    @Override
    public double obtenirTailleCanopée() {
        if(attributes != null)
            return attributes.getCanopySize();
        return 0;
    }

    @Override
    public String obtenirDensiteFeuille() {
        return attributes.getLeafDensity();
    }

    @Override
    public boolean fournitOmbreDensifiee() {
        return attributes.isDenseShade();
    }

    @Override
    public boolean estAdapteAuxZonesUrbaines() {
        return attributes.isUrbanAdaptation();
    }

    @Override
    public String obtenirTypeSystemeRacinaire() {
        return attributes.getRootSystemType();
    }

    /**
     * Affiche les informations détaillées sur le bouleau.
     */
    public void afficherInformations() {
        System.out.println("Bouleau ID " + getId());
        System.out.println("Hauteur: " + getHeight() + " m");
        System.out.println("Âge: " + getAge() + " ans");
        System.out.println("État: " + getCondition());
        System.out.println("Texture de l'écorce: " + attributes.getBarkTexture());
        System.out.println("Résistance au froid: " + (attributes.getColdResistance() >= 8 ? "Élevée" : "Faible"));
        System.out.println("Couleur des feuilles: " + obtenirCouleurFeuillage());
        System.out.println("Taille de la canopée: " + obtenirTailleCanopée() + " m");
        System.out.println("Densité de feuillage: " + obtenirDensiteFeuille());
        System.out.println("Ombre dense: " + (fournitOmbreDensifiee() ? "Oui" : "Non"));
        System.out.println("Adapté aux zones urbaines: " + (estAdapteAuxZonesUrbaines() ? "Oui" : "Non"));
        System.out.println("Type de système racinaire: " + obtenirTypeSystemeRacinaire());
        System.out.println("Forme de l'arbre: " + obtenirFormeArbre());
    }
}

