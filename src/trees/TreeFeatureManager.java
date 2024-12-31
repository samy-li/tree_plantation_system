package trees;

import db.DataSet;

public class TreeFeatureManager {
    private DataSet dataset;
    public TreeFeatureManager(DataSet dataset) {
        this.dataset = dataset;

    }


    public void afficherCaracterArbres() {
        for (Object arbre : dataset.getTrees()) {
            if (arbre instanceof ArbreAFleurs) {
                ArbreAFleurs arbreFleurs = (ArbreAFleurs) arbre;
                System.out.println("\nArbre avec Fleurs:");
                System.out.println("Type de Fleur: " + arbreFleurs.obtenirTypeFleur());
                System.out.println("Couleur de Fleur: " + arbreFleurs.obtenirCouleurFleur());
                System.out.println("Forme de Fleur: " + arbreFleurs.obtenirFormeFleur());
                System.out.println("Parfum de Fleur: " + arbreFleurs.obtenirParfumFleur());
                System.out.println("Periode de Floraison: " + arbreFleurs.obtenirPeriodeFloraison() + " jours");
            }

            if (arbre instanceof ArbreOmbre) {
                ArbreOmbre arbreOmbre = (ArbreOmbre) arbre;
                System.out.println("\nArbre Ombre:");
                System.out.println("Taille de la Canopée: " + arbreOmbre.obtenirTailleCanopée() + " m");
                System.out.println("Densité des Feuilles: " + arbreOmbre.obtenirDensiteFeuille());
                System.out.println("Fournit Ombre Densifiée: " + arbreOmbre.fournitOmbreDensifiee());
                System.out.println("Adapté aux Zones Urbaines: " + arbreOmbre.estAdapteAuxZonesUrbaines());
                System.out.println("Type de Système Racinaire: " + arbreOmbre.obtenirTypeSystemeRacinaire());
            }

            if (arbre instanceof ArbreSculptural) {
                ArbreSculptural arbreSculptural = (ArbreSculptural) arbre;
                System.out.println("\nArbre Sculptural:");
                System.out.println("Forme de l'Arbre: " + arbreSculptural.obtenirFormeArbre());
                System.out.println("Texture de l'Ecorce: " + arbreSculptural.obtenirTextureEcaille());
                System.out.println("Mode de Croissance: " + arbreSculptural.obtenirModeCroissance());
                System.out.println("Adapté pour Taille Artistique: " + arbreSculptural.estAdaptePourLaTailleArtistique());
            }

            if (arbre instanceof ArbreBriseVent) {
                ArbreBriseVent arbreBriseVent = (ArbreBriseVent) arbre;
                System.out.println("\nArbre Brise-Vent:");
                System.out.println("Densité de Canopée: " + arbreBriseVent.obtenirDensiteCanopée());
                System.out.println("Hauteur: " + arbreBriseVent.obtenirHauteur() + " m");
                System.out.println("Type de Système Racinaire: " + arbreBriseVent.obtenirTypeSystemeRacinaire());
                System.out.println("Croît-il Rapidement: " + arbreBriseVent.croitIlRapidement());
                System.out.println("Fournit-il de la Privacité Année Entière: " + arbreBriseVent.fournitIlPriveeAnnéeEntiere());
            }
        }
    }
}
