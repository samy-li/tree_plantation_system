package plantingSystem;

import tasks.OrganizationAdminTaskManager;
import tasks.SystemAdminTaskManager;

import java.util.Scanner;

public class OrganizationAdminPlantingSystem {

    private OrganizationAdminTaskManager taskManager;
    private Scanner scanner;
    private PlantingSystem plantingSystem;

    public OrganizationAdminPlantingSystem(PlantingSystem plantingSystem, OrganizationAdminTaskManager taskManager) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
        this.plantingSystem = plantingSystem;
    }

    public void startSystem() {
    
        int option = getOption(scanner);
        scanner.nextLine();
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
                taskManager.afficherTachesOrganisation();
                break;
            case 7:
                taskManager.afficherTachesARealiserOrganisation();
                break;
            case 8:
                taskManager.afficherTachesFinaliseesOrganisation();
            case 9:
                taskManager.plantTree();
            case 10:
                taskManager.ajouterArbre();
                break;
            case 11:
                taskManager.afficherCaracterArbres();

            default:
                System.out.println("Option invalide. Veuillez réessayer.");
        }

    }
    public static int getOption(Scanner scanner) {
        int option;
        System.out.println("1. Rechercher un membre par ID");
        System.out.println("2. Lister les tâches de ce membre");
        System.out.println("3. Lister les tâches à réaliser par ce membre");
        System.out.println("4. Lister les tâches finalisées ce membre");
        System.out.println("5. Lister les tâches par code postal");
        System.out.println("6. Afficher les tâches d'une organisation");
        System.out.println("7. Afficher les tâches à réaliser d'une organisation");
        System.out.println("8. Afficher les tâches finalisées d'une organisation");
        System.out.println("9. Planter un arbre");
        System.out.println("10. Ajouter un arbre au système");
        System.out.println("11. Afficher les caractéristiques des arbres");

        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }
}
