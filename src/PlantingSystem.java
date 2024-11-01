import java.util.ArrayList;
import java.util.List;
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
            System.out.println("5. Quitter");
            System.out.print("Sélectionnez une option : ");
            int option = scanner.nextInt(); 
            scanner.nextLine(); 
            switch (option) {
                case 1:
                    addAssociation();
                    break;
                case 2:
                    addVolunteerToAssociation();
                    break;
                case 3:
                    plantTree();
                    break;
                case 4:
                    listTreesByAssociation();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Fermeture du système.");
                    break;
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
            }
        }
    }

    private void plantTree() {
        System.out.print("Entrez le nom de l'association : ");
        String associationName = scanner.nextLine();
        Association association = findAssociation(associationName);

        if (association != null) {
            System.out.print("Choisissez un volontaire : ");
            String volunteerName = scanner.nextLine();
            Volunteer volunteer = findVolunteerInAssociation(association, volunteerName);

            if (volunteer != null){
                if (volunteer.getPlantedTree() != null) {
                    System.out.println("Ce volontaire a déjà planté un arbre.");
                    return;
                }
                System.out.print("Entrez le type de l'arbre : ");
                String type = scanner.nextLine();
                System.out.print("Entrez l'âge de l'arbre : ");
                int age = scanner.nextInt();
                System.out.print("Entrez la hauteur de l'arbre en mètre : ");
                double height = scanner.nextDouble();
                scanner.nextLine(); // Consume newline

                volunteer.plantTree(type, age, height);
                System.out.println("Arbre planté par " + volunteer.getName() + ": " + volunteer.getPlantedTree().getType());
            } else {
                System.out.println("Volontaire non trouvé dans cette association.");
            }
        } else {
            System.out.println("Association non trouvée.");
        }
    }

    private Association findAssociation(String name) {
        for (Association association : associations) {
            if (association.getName().equalsIgnoreCase(name)) {
                return association;
            }
        }
        return null;
    }

    private Volunteer findVolunteerInAssociation(Association association, String name) {
        for (Volunteer volunteer : association.getVolunteers()) {
            if (volunteer.getName().equalsIgnoreCase(name)) {
                return volunteer;
            }
        }
        return null;
    }

    private void listTreesByAssociation() {
        System.out.print("Entrez le nom de l'association : ");
        String associationName = scanner.nextLine();
        Association association = findAssociation(associationName);

        if (association != null) {
            List<Tree> trees = association.getPlantedTrees();
            if (trees.isEmpty()) {
                System.out.println("Aucun arbre planté par cette association.");
            } else {
                System.out.println("Arbres plantés par " + association.getName() + ":");
                for (Tree tree : trees) {
                    System.out.println(tree.afficherDetails());
                }
            }
        } else {
            System.out.println("Association non trouvée.");
        }
    }
    private void addAssociation() {
        System.out.print("Entrez le nom de l'association : "); // Demander le nom de l'association
            String name = scanner.nextLine(); // Lire le nom

        if (findAssociation(name) != null) {
            System.out.println("Une association avec ce nom existe déjà. Veuillez choisir un autre nom.");
            return;
        }
            Association newAssociation = new Association(name); // Créer une nouvelle association
            associations.add(newAssociation); // Ajouter à la liste des associations
            System.out.println("Association ajoutée avec succès : " + newAssociation.getName()); // Confirmer l'ajout
    }
      // Méthode pour ajouter un volontaire à une association spécifique
      private void addVolunteerToAssociation() { System.out.print("Entrez le nom de l'association : "); // Demander le nom de l'association
        String associationName = scanner.nextLine(); // Lire le nom de l'association
        Association association = findAssociation(associationName); // Trouver l'association par nom
        if (association != null) { // Si l'association est trouvée
            System.out.print("Entrez le nom du volontaire : "); // Demander le nom du volontaire
            String volunteerName = scanner.nextLine(); // Lire le nom du membre
            for (Association assoc : associations) {
                for (Volunteer volunteer : assoc.getVolunteers()) {
                    if (volunteer.getName().equalsIgnoreCase(volunteerName)) {
                        System.out.println("Ce volontaire est déjà inscrit dans une autre association.");
                        return;
                    }
                }
            }
            for (Volunteer volunteer : association.getVolunteers()) {
                if (volunteer.getName().equalsIgnoreCase(volunteerName)) {
                    System.out.println("Ce volontaire est déjà inscrit dans cette association.");
                    return;
                }
            }
            Volunteer newMember = new Volunteer(volunteerName); // Créer un nouveau volunteer
            association.addVolunteer(newMember); // Ajouter le membre à l'association
            System.out.println("Volontaire ajouté avec succès : " + newMember.getName()); // Confirmer l'ajout
        } else {
            System.out.println("Association non trouvée."); // Afficher un message si l'association n'est pas trouvée
        }}
    public static void main(String[] args) {
        PlantingSystem system = new PlantingSystem();
        system.startSystem();
    }
}