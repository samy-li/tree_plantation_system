package plantingSystem;


import tasks.SystemAdminTaskManager;
import tasks.TeamAdminTaskManager;

import java.util.Scanner;

public class TeamAdminPlantingSystem {
    private TeamAdminTaskManager taskManager;
    private Scanner scanner;
    private PlantingSystem plantingSystem;

    public TeamAdminPlantingSystem(PlantingSystem plantingSystem, TeamAdminTaskManager taskManager) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
        this.plantingSystem = plantingSystem;
    }
    public void startSystem(){
    int option;
    option = getOption(scanner);
                switch (option) {
        case 1:
            taskManager.afficherTachesEquipe();
            break;
        case 2:
            taskManager.afficherTachesARealiserEquipe();
            break;
        case 3:
            taskManager.afficherTachesFinaliseesEquipe();
            break;
        case 4:
            taskManager.ajouterEquipeAOrganisation();
            break;
        default:
            System.out.println("Option invalide. Veuillez réessayer.");
    }}
    public static int getOption(Scanner scanner) {
        int option;
        System.out.println("\n--- Système de Plantation d'Arbres ---");
        System.out.println("1. Afficher toutes les tâches d'une équipe");
        System.out.println("2. Afficher les tâches en attente pour une équipe");
        System.out.println("3. Afficher les tâches effectuées par une équipe");
        System.out.println("4. Ajouter une équipe à une organisation");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }
}
