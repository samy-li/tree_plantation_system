package trees;

import trees.*;

public class Main {
    public static void main(String[] args) {
        // Test with CerisierFleurs (Arbre avec Fleurs et Ornemental)
        ArbreAFleurs cerisierFleurs = new Cerisier();
        System.out.println("Cerisier en Fleurs:");
        System.out.println("Type de Fleur: " + cerisierFleurs.obtenirTypeFleur());
        System.out.println("Couleur de Fleur: " + cerisierFleurs.obtenirCouleurFleur());
        System.out.println("Forme de Fleur: " + cerisierFleurs.obtenirFormeFleur());
        System.out.println("Parfum de Fleur: " + cerisierFleurs.obtenirParfumFleur());
        System.out.println("Periode de Floraison: " + cerisierFleurs.obtenirPeriodeFloraison() + " jours");

        // Using instanceof to check if cerisierFleurs is an instance of ArbreOrnamental
        if (cerisierFleurs instanceof ArbreOrnamental) {
            ArbreOrnamental arbreOrnamental = (ArbreOrnamental) cerisierFleurs;
            System.out.println("\nCerisier en Fleurs (Ornemental):");
            System.out.println("Couleur de Feuillage: " + arbreOrnamental.obtenirCouleurFeuillage());
            System.out.println("Forme de l'Arbre: " + arbreOrnamental.obtenirFormeArbre());
        }
        
        // Test with Chene (Arbre Ombre et Sculptural)
        ArbreOmbre chene = new Chene();
        System.out.println("\nChene:");
        System.out.println("Taille de la Canopée: " + chene.obtenirTailleCanopée() + " m");
        System.out.println("Densité des Feuilles: " + chene.obtenirDensiteFeuille());
        System.out.println("Fournit Ombre Densifiée: " + chene.fournitOmbreDensifiee());
        System.out.println("Adapté aux Zones Urbaines: " + chene.estAdapteAuxZonesUrbaines());
        System.out.println("Type de Système Racinaire: " + chene.obtenirTypeSystemeRacinaire());
        
        ArbreSculptural cheneSculptural = new Chene();
        System.out.println("\nChene (Sculptural):");
        System.out.println("Forme de l'Arbre: " + cheneSculptural.obtenirFormeArbre());
        System.out.println("Texture de l'Ecorce: " + cheneSculptural.obtenirTextureEcaille());
        System.out.println("Mode de Croissance: " + cheneSculptural.obtenirModeCroissance());
        System.out.println("Adapté pour Taille Artistique: " + cheneSculptural.estAdaptePourLaTailleArtistique());

        // Using instanceof to check if cheneSculptural is an instance of ArbreBriseVent
        if (cheneSculptural instanceof ArbreBriseVent) {
            ArbreBriseVent arbreBriseVent = (ArbreBriseVent) cheneSculptural;
            System.out.println("\nChene (Brise-Vent):");
            System.out.println("Densité de Canopée: " + arbreBriseVent.obtenirDensiteCanopée());
            System.out.println("Hauteur: " + arbreBriseVent.obtenirHauteur() + " m");
            System.out.println("Type de Système Racinaire: " + arbreBriseVent.obtenirTypeSystemeRacinaire());
            System.out.println("Croît-il Rapidement: " + arbreBriseVent.croitIlRapidement());
            System.out.println("Fournit-il de la Privacité Année Entière: " + arbreBriseVent.fournitIlPriveeAnnéeEntiere());
        }
    }
    public void afficherCaracterArbres() {
        for (Object arbre : dataset.getArbres()) {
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
}
