import java.util.ArrayList;
import java.util.Scanner;
public class PlantingSystem {
    private ArrayList<Association> associations;
    private Scanner scanner;
    public PlantingSystem() {
        this.associations = new ArrayList<>();
        this.scanner = new Scanner(System.in); 
    }
    public void startSystem() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Système de Plantation d'Arbres ---");
            System.out.println("1. Ajouter une nouvelle association");
            System.out.println("2. Ajouter un volontaire à une association");
            System.out.println("3. Planter un arbre");
            System.out.println("4. Lister tous les arbres plantés par une association");
            System.out.println("5. Lister les volontaires d'une association");
            System.out.println("6. Quitter");
            System.out.print("Sélectionnez une option : ");
            int option = scanner.nextInt(); 
            scanner.nextLine(); 
            switch (option) {
                case 1 -> addAssociation();
                case 2 -> addVolunteerToAssociation();
                case 3 -> plantTree();
                case 4 -> listTreesByAssociation();
                case 5 -> {
                    exit = true;
                    System.out.println("Fermeture du système.");
                }
                default -> System.out.println("Option invalide. Veuillez réessayer.");
            }
        }
    }
    private void addAssociation() {}
}