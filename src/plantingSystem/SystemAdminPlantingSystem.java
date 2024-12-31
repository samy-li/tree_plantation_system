package plantingSystem;

import tasks.SystemAdminTaskManager;
import java.util.Scanner;

public class SystemAdminPlantingSystem {

    private SystemAdminTaskManager taskManager;
    private Scanner scanner;
    private PlantingSystem plantingSystem;

    public SystemAdminPlantingSystem(PlantingSystem plantingSystem, SystemAdminTaskManager taskManager) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
        this.plantingSystem = plantingSystem;
    }

    public void startSystem() {

        int option;
        option = getOption(scanner);
        switch (option) {
            case 1:
                taskManager.afficherInformationsMembre();
                break;
            case 2:
                taskManager.obtenirTachesMembre();
                break;
            case 3:
                taskManager.obtenirTachesARealiserMembre();
                break;
            case 4:
                taskManager.obtenirTachesFinaliseesMembre();
                break;
            case 5:
                taskManager.afficherTachesParZone();
                break;
            case 6:
                taskManager.afficherListeArbresSurveillesParOrganisation();
                break;
            case 7:
                taskManager.afficherListeArbresSurveillesParEquipe();
                break;
            case 8:
                taskManager.afficherListeArbresSurveillesParMembre();
                break;
            case 9:
                taskManager.ajouterMembreAEquipe();
                break;
            case 10:
                taskManager.ajouterNouvelleOrganisation();
                break;
            case 11:
                taskManager.rechercherOrganisationParID();
                break;
            case 12:
                taskManager.afficherEquipesOrganisation();
                break;
            case 13:
                taskManager.ajouterEquipeAOrganisation();
                break;
            case 14:
                taskManager.affichageOrganisations();
                break;
            case 15:
                taskManager.ajouterArbre();
                break;
            case 16:
                taskManager.plantTree();
                break;
            case 17:
                taskManager.afficherCaracterArbres();
                break;
            case 18:
                taskManager.mettreAjourTaches();
                break;
            case 19:
                plantingSystem.stopSystem();
                System.out.println("Fermeture du système.");
                break;

            default:
                System.out.println("Option invalide. Veuillez réessayer.");
        }

    }

    public static int getOption(Scanner scanner) {
        int option;
        System.out.println("\n--- Système de Plantation d'Arbres ---");
        System.out.println("1. Rechercher un membre par ID");
        System.out.println("2. Lister les tâches de ce membre");
        System.out.println("3. Lister les tâches à réaliser par ce membre");
        System.out.println("4. Lister les tâches finalisées ce membre");
        System.out.println("5. Lister les tâches par code postal");
        System.out.println("6. Afficher les arbres surveillés par une organisation");
        System.out.println("7. Afficher les arbres surveillés par une équipe");
        System.out.println("8. Afficher les arbres surveillés par un membre");
        System.out.println("9. Ajouter un membre à une équipe");
        System.out.println("10. Ajouter une nouvelle organisation");
        System.out.println("11. Rechercher une organisation par ID");
        System.out.println("12. Lister les équipes associées à une organisation");
        System.out.println("13. Ajouter une équipe à une organisation");
        System.out.println("14. afficher de la liste des organisations avec leurs informations détaillées");
        System.out.println("15. Ajouter un arbre au système");
        System.out.println("16. Planter un arbre");
        System.out.println("17. Afficher les caractéristiques des arbres");
        System.out.println("18. Mettre à jour les tâches");
        System.out.println("19. Quitter");
        System.out.print("Sélectionnez une option : ");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

}
