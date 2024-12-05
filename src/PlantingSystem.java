import organization.Organization;
import trees.Tree;
import trees.Task;
import users.Member;
import users.Team;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class PlantingSystem {
    private ArrayList<Organization> organizations;
    private Scanner scanner;
    ArrayList<Member> members;
    ArrayList<Task> tasks;
    ArrayList<Tree> trees;
    ArrayList<Team> teams;
    public PlantingSystem(ArrayList<Member> members, ArrayList<Task> tasks, ArrayList<Tree> trees, ArrayList<Team> teams) {
        this.organizations = new ArrayList<>();
        this.scanner = new Scanner(System.in); 
    }
    public void startSystem(String role) {
        boolean exit = false;
        int option = -1;
        while (!exit) {
            if (Objects.equals(role, "system-admin")) {
                    System.out.println("\n--- Système de Plantation d'Arbres ---");
                    System.out.println("1. Afficher les arbres surveillés par une organisation");
                    System.out.println("2. Afficher les arbres surveillés par une équipe");
                    System.out.println("3. Afficher les arbres surveillés par un membre");
                    System.out.println("4. Ajouter un membre à une équipe");
                    System.out.println("5. Ajouter une nouvelle organisation");
                    System.out.println("6. Rechercher une organisation par ID");
                    System.out.println("7. Lister les équipes associées à une organisation");
                    System.out.println("8. Ajouter une équipe à une organisation");
                    System.out.println("9. Quitter");
                    System.out.print("Sélectionnez une option : ");
                    option = scanner.nextInt();
                    scanner.nextLine();
                    switch (option) {
                        case 1:
                            afficherListeArbresSurveillesParOrganisation();
                            break;
                        case 2:
                            afficherListeArbresSurveillesParEquipe();
                            break;
                        case 3:
                            afficherListeArbresSurveillesParMembre();
                            break;
                        case 4:
                            ajouterMembreAEquipe();
                            break;
                        case 5:
                            ajouterNouvelleOrganisation();
                            break;
                        case 6:
                            rechercherOrganisationParID();
                            break;
                        case 7:
                            afficherEquipesOrganisation();
                            break;
                        case 8:
                            afficherListeOrganisations(); // Méthode pour rechercher une organisation par ID
                            break;
                        case 9:
                            exit = true;
                            System.out.println("Fermeture du système.");
                            break;
                        default:
                            System.out.println("Option invalide. Veuillez réessayer.");
                    }
                }
            else if(Objects.equals(role, "organisation-admin")) {
            while (!exit){
                System.out.println("\n--- Système de Plantation d'Arbres ---");
                System.out.println("1. Afficher la liste des organisations et leurs informations");
                System.out.println("2. Ajouter un volontaire à une organisation");
                System.out.println("3. Ajouter une nouvelle organisation");
                option = scanner.nextInt();
                scanner.nextLine();
                switch (option) {
                    case 1:
                        affichageOrganisations();
                        break;
                    case 2:
                        ajouterMembre();
                        break;
                    case 3:
                        addOrganisation();
                        break;
                    default:
                        System.out.println("Option invalide. Veuillez réessayer.");
                }}
        }else if (Objects.equals(role, "team-admin")) {

                System.out.println("\n--- Système de Plantation d'Arbres ---");
                System.out.println("1. Afficher toutes les tâches d'une équipe");
                System.out.println("2. Afficher les tâches en attente pour une équipe");
                System.out.println("3. Afficher les tâches effectuées par une équipe");
                System.out.println("4. Ajouter une équipe à une organisation");
                option = scanner.nextInt();
                scanner.nextLine();
                switch (option) {
                    case 1:
                        afficherTachesEquipe();
                        break;
                    case 2:
                        afficherTachesARealiserEquipe();
                        break;
                    case 3:
                        afficherTachesFinaliseesEquipe();
                        break;
                    case 4:
                        ajouterEquipeAOrganisation();
                        break;
                    default:
                        System.out.println("Option invalide. Veuillez réessayer.");
                }
            } else if (Objects.equals(role, "employee") || Objects.equals(role, "volunteer")) {
                System.out.println("\n--- Système de Plantation d'Arbres ---");
                System.out.println("1. Rechercher un arbre par ID");
                System.out.println("2. Lister les tâches à associèes");
                System.out.println("3. Signlaer l'état d'un arbre");
                System.out.println("4. Effectuer une tâche sur un arbre");
                option = scanner.nextInt();
                scanner.nextLine();
                switch (option) {
                    case 1:
                        afficherInformationsArbre();
                        break;
                    case 2:
                        afficherTachesArbre();;
                        break;
                    case 3:
                        signalerEtatArbre();
                        break;
                    case 4:
                        performTaskOnTree(role);
                        break;
                    default:
                        System.out.println("Option invalide. Veuillez réessayer.");
                }


            }


        }
    }

    private void performTaskOnTree(String role) {
    }

    private void signalerEtatArbre() {
    }

    private void afficherTachesArbre() {
    }

    private void afficherInformationsArbre() {
    }

    private void ajouterEquipeAOrganisation() {
    }

    private void afficherTachesFinaliseesEquipe() {
    }

    private void afficherTachesARealiserEquipe() {
    }

    private void afficherTachesEquipe() {
    }

    private void addOrganisation() {
    }

    private void ajouterMembre() {
    }

    private void affichageOrganisations() {
    }

    private void afficherListeOrganisations() {
    }

    private void afficherEquipesOrganisation() {
    }

    private void rechercherOrganisationParID() {
    }

    private void ajouterNouvelleOrganisation() {
    }

    private void afficherListeArbresSurveillesParOrganisation() {
        System.out.println("Saisir l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization organisation = DataManager.getOrganisationById(id,this.organizations);
        if(organisation != null){
            if(organisation.getPlantedTrees().isEmpty()){
                System.out.println("Aucun arbre surveillé par cette organisation");

            }else {
                for(Tree tree:organisation.getPlantedTrees()){
                    System.out.println(tree.afficherDetails());
                }
            }}else {
            System.out.println("Cette organisation n'existe pas");
        }

    }


    private void afficherListeArbresSurveillesParEquipe()
    {
        System.out.println("Saisir l'ID de l'équipe");
        int id = scanner.nextInt();
        Team team = DataManager.getTeamById(id,this.teams);
        if(team != null){
            if(team.getPlantedTrees().isEmpty()){
                System.out.println("Aucun arbre surveillé par ce membre");

            }else {
                for(Tree tree:team.getPlantedTrees()){
                    System.out.println(tree.afficherDetails());
                }
            }}else {
            System.out.println("Ce membre n'existe pas");
        }
    }


    private void afficherListeArbresSurveillesParMembre()
    {
        System.out.println("Saisir l'ID du membre");
        int id = scanner.nextInt();
        Member member = DataManager.getMemberById(id,this.members);
        if(member != null){
            if(member.getPlantedTrees().isEmpty()){
                System.out.println("Aucun arbre surveillé par ce membre");

            }else {
                for(Tree tree:member.getPlantedTrees()){
                    System.out.println(tree.afficherDetails());
                }
            }}else {
            System.out.println("Ce membre n'existe pas");
        }

    }


    private void ajouterMembreAEquipe() {
        System.out.println("Saisissez l'ID de l'équipe");
        int id = scanner.nextInt();
        Team team = getTeamById(id);
        if(team == null){
            System.out.println("Cette équipe n'existe pas.");
        }else {
            System.out.println("Saisissez l'ID du membre");
            int memberId = scanner.nextInt();
            System.out.println("Saisissez le nom du membre");
            String name = scanner.nextLine();
            System.out.println("Saisissez le rôle du membre");
            String role = scanner.nextLine();
            team.addMember(new Member(memberId, name, role));
        }
    }

    public Team getTeamById(int teamId) {
        for(Team t:this.teams){
            if (t.getId() == teamId) {
                return t;
            }
        }
        return null;
    }


    private void plantTree() {
        System.out.print("Entrez le nom de l'organization : ");
        String organizationName = scanner.nextLine();
        Organization organization = findOrganization(organizationName);

        if (organization != null) {
            System.out.print("Choisissez un volontaire : ");
            String volunteerName = scanner.nextLine();
            Volunteer volunteer = findVolunteerInOrganization(organization, volunteerName);

            if (volunteer != null){

                System.out.print("Entrez le type de l'arbre : ");
                String type = scanner.nextLine();
                System.out.print("Entrez l'âge de l'arbre : ");
                int age = scanner.nextInt();
                System.out.print("Entrez la hauteur de l'arbre en mètre : ");
                double height = scanner.nextDouble();
                scanner.nextLine(); // Consume newline

                volunteer.plantTree(type, age, height);
                System.out.println("Arbre planté par " + volunteer.getName());
            } else {
                System.out.println("Volontaire non trouvé dans cette organization.");
            }
        } else {
            System.out.println("Organization non trouvée.");
        }
    }

    private Organization findOrganization(String name) {
        for (Organization organization : organizations) {
            if (organization.getName().equalsIgnoreCase(name)) {
                return organization;
            }
        }
        return null;
    }

    private Volunteer findVolunteerInOrganization(Organization organization, String name) {
        for (Volunteer volunteer : organization.getVolunteers()) {
            if (volunteer.getName().equalsIgnoreCase(name)) {
                return volunteer;
            }
        }
        return null;
    }

    private void listTreesByOrganization() {
        System.out.print("Entrez le nom de l'organization : ");
        String organizationName = scanner.nextLine();
        Organization organization = findOrganization(organizationName);

        if (organization != null) {
            List<Tree> trees = organization.getPlantedTrees();
            if (trees.isEmpty()) {
                System.out.println("Aucun arbre planté par cette organization.");
            } else {
                System.out.println("Arbres plantés par " + organization.getName() + ":");
                for (Tree tree : trees) {
                    System.out.println(tree.afficherDetails());
                }
            }
        } else {
            System.out.println("Organization non trouvée.");
        }
    }
    private void addOrganization() {
        System.out.print("Entrez le nom de l'organization : "); // Demander le nom de l'organization
            String name = scanner.nextLine(); // Lire le nom

        if (findOrganization(name) != null) {
            System.out.println("Une organization avec ce nom existe déjà. Veuillez choisir un autre nom.");
            return;
        }
            Organization newOrganization = new Organization(name); // Créer une nouvelle organization
            organizations.add(newOrganization); // Ajouter à la liste des organizations
            System.out.println("Organization ajoutée avec succès : " + newOrganization.getName()); // Confirmer l'ajout
    }
      // Méthode pour ajouter un volontaire à une organization spécifique
      private void addVolunteerToOrganization() { System.out.print("Entrez le nom de l'organization : "); // Demander le nom de l'organization
        String organizationName = scanner.nextLine(); // Lire le nom de l'organization
        Organization organization = findOrganization(organizationName); // Trouver l'organization par nom
        if (organization != null) { // Si l'organization est trouvée
            System.out.print("Entrez le nom du volontaire : "); // Demander le nom du volontaire
            String volunteerName = scanner.nextLine(); // Lire le nom du membre
            for (Organization assoc : organizations) {
                for (Volunteer volunteer : assoc.getVolunteers()) {
                    if (volunteer.getName().equalsIgnoreCase(volunteerName)) {
                        System.out.println("Ce volontaire est déjà inscrit dans une organization.");
                        return;
                    }
                }
            }
            for (Volunteer volunteer : organization.getVolunteers()) {
                if (volunteer.getName().equalsIgnoreCase(volunteerName)) {
                    System.out.println("Ce volontaire est déjà inscrit dans cette organization.");
                    return;
                }
            }
            Volunteer newMember = new Volunteer(volunteerName); // Créer un nouveau volunteer
            organization.addVolunteer(newMember); // Ajouter le membre à l'organization
            System.out.println("Volontaire ajouté avec succès : " + newMember.getName()); // Confirmer l'ajout
        } else {
            System.out.println("Organization non trouvée."); // Afficher un message si l'organization n'est pas trouvée
        }}
    public static void main(String[] args) {
        PlantingSystem system = new PlantingSystem();
        system.startSystem();
    }
}