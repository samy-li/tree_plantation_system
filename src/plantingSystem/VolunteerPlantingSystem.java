package plantingSystem;

import tasks.UserTaskManager;
import users.User;
import java.util.Scanner;

public class VolunteerPlantingSystem {
    private UserTaskManager taskManager;
    private Scanner scanner;
    private User user;
    public VolunteerPlantingSystem(UserTaskManager taskManager, User user) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
        this.user = user;
    }
    public void startSystem() {
        int option;
        option = getOption(scanner);
        switch (option) {
            case 1:
                taskManager.afficherInformationsArbre();
                break;
            case 2:
                taskManager.afficherTachesArbre();;
                break;
            case 3:
                taskManager.signalerEtatArbre();
                break;
            case 4:
                taskManager.performTaskOnTree(user);
                break;
            case 5:
                taskManager.plantTree();
            default:
                System.out.println("Option invalide. Veuillez réessayer.");
        }

    }

    public static int getOption(Scanner scanner) {
        int option;
        System.out.println("\n--- Système de Plantation d'Arbres ---");
        System.out.println("1. Rechercher un arbre par ID");
        System.out.println("2. Lister les tâches associèes à un arbre");
        System.out.println("3. Signlaer l'état d'un arbre");
        System.out.println("4. Effectuer une tâche sur un arbre");
        System.out.println("5. Planter un arbre");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

}
