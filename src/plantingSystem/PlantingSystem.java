package plantingSystem;

import db.DataSet;
import organization.Organization;
import tasks.UserInputManager;
import tasks.UserTaskManager;
import trees.Tree;
import tasks.Task;
import users.Member;
import users.Team;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
import db.DataManager;
import users.User;

public class PlantingSystem {
    private ArrayList<Organization> organizations;
    private Scanner scanner;
    private UserTaskManager userTaskManager;
    ArrayList<Member> members;
    ArrayList<Task> tasks;
    ArrayList<Tree> trees;
    ArrayList<Team> teams;
    VolunteerPlantingSystem volunteerPlantingSystem;
    SystemAdminPlantingSystem systemAdminPlantingSystem;
    DataSet dataset;
    private boolean exit;


    public PlantingSystem(DataSet dataset) {
        this.organizations = dataset.getOrganizations();
        this.scanner = new Scanner(System.in);
        this.members = dataset.getMembers();
        this.tasks = dataset.getTasks();
        this.trees = dataset.getTrees();
        this.teams = dataset.getTeams();
        User currentUser = null;
        this.volunteerPlantingSystem = new VolunteerPlantingSystem(new UserTaskManager(new UserInputManager(this.scanner), dataset, new DataManager(dataset)), currentUser);

    }
    public void startSystem(User currentUser) {
        exit = false;
        int option = -1;
        while (!exit) {
            if (Objects.equals(currentUser.getRole(), "system-admin")) {
                   this.systemAdminPlantingSystem.startSystem();
                }
            else if(Objects.equals(currentUser.getRole(), "organisation-admin")) {
            while (!exit){
                System.out.println("\n--- Système de Plantation d'Arbres ---");
                System.out.println("1. Afficher les tâches d'une organisation");
                System.out.println("2. Afficher les tâches à réaliser d'une organisation");
                System.out.println("3. Afficher les tâches finalisées d'une organisation");
                option = scanner.nextInt();
                scanner.nextLine();
                switch (option) {
                    case 1:
                        afficherTachesOrganisation();
                        break;
                    case 2:
                        afficherTachesARealiserOrganisation();
                        break;
                    case 3:
                        afficherTachesFinaliseesOrganisation();
                        break;
                    default:
                        System.out.println("Option invalide. Veuillez réessayer.");
                }}
        }else if (Objects.equals(currentUser.getRole(), "team-admin")) {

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
            } else if (Objects.equals(currentUser.getRole(), "employee") || Objects.equals(currentUser.getRole(), "volunteer")) {
              this.volunteerPlantingSystem.startSystem();

            }


        }
    }

    private void afficherTachesARealiserEquipe() {
        System.out.println("Saisissez l'ID de l'équipe :");
        int teamId = scanner.nextInt();
        scanner.nextLine();


        Team team = DataManager.getTeamById(teamId, teams);


        if (team == null) {
            System.out.println("Aucune équipe trouvée avec cet ID.");
            return;
        }

        System.out.println("Tâches à réaliser pour l'équipe : " + team.getTeamName());


        for (Member member : team.getMembers()) {
            for (Task task : member.getTasks()) {

                if (task.getTaskState().equalsIgnoreCase("todo")) {


                    System.out.println("ID de la tâche : " + task.getTaskId());
                    System.out.println("Type de la tâche : " + task.getTaskType());
                    System.out.println("Nom de la tâche : " + task.getTaskName());
                    System.out.println("État : " + task.getTaskState());
                    System.out.println("Date d'attribution : " + task.getAttrDate());

                }
            }
        }
    }


        private void afficherTachesFinaliseesOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id,organizations);
        if(org != null) {
            for(Task task:org.getTasks()){
                if(task.getTaskState().equalsIgnoreCase("done")) {
                    System.out.println("ID de la tâche : " + task.getTaskId());
                    System.out.println("Type de la tâche : " + task.getTaskType());
                    System.out.println("Nom de la tâche : " + task.getTaskName());
                    System.out.println("Etat : " + task.getTaskState());
                    System.out.println("Date d'attribution : " + task.getAttrDate());
                }

            }

        }
    }

    private void afficherTachesARealiserOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id,organizations);
        if(org != null) {
            for(Task task:org.getTasks()){
                if(task.getTaskState().equalsIgnoreCase("todo")) {
                    System.out.println("ID de la tâche : " + task.getTaskId());
                    System.out.println("Type de la tâche : " + task.getTaskType());
                    System.out.println("Nom de la tâche : " + task.getTaskName());
                    System.out.println("Etat : " + task.getTaskState());
                    System.out.println("Date d'attribution : " + task.getAttrDate());
                }

            }

        }

    }

    private void afficherTachesOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id,organizations);
        if(org != null){
            for(Task task:org.getTasks()){
                System.out.println("ID de la tâche : " + task.getTaskId());
                System.out.println("Type de la tâche : " + task.getTaskType());
                System.out.println("Nom de la tâche : " + task.getTaskName());
                System.out.println("Etat : " + task.getTaskState());
                System.out.println("Date d'attribution : " + task.getAttrDate());

            }
        }
    }

    private void afficherTachesParZone() {
        System.out.println("Saisissez le code postal");
        String postalCode = scanner.nextLine();
        int taskCount = 0;
        for(Tree tree:trees){
            if(tree.getPostalCode().equalsIgnoreCase(postalCode)){

                if(!tree.getTasks().isEmpty()) {
                    System.out.println(" - Pour " + tree.getType() + " avec l'ID: " + tree.getId());
                    taskCount++;
                    for (Task task : tree.getTasks()) {
                        taskCount++;
                        System.out.println("ID tâche: " + task.getTaskId());
                        System.out.println("Nom tâche");
                        System.out.println("Etat tâche: " + task.getTaskState());
                    }
                }

            }

        }if(taskCount==0){
            System.out.println("Aucune tâche trouvée pour ce code postal");
        }
    }


    private void afficherInformationsMembre() {
        System.out.println("Saisissez l'ID du membre");
        int id = scanner.nextInt();
        Member member = DataManager.getMemberById(id, members);
        if(member != null) {
            System.out.println("ID du membre: " + member.getId());
            System.out.println("Nom du membre: " + member.getName());
            System.out.println("Code postal: " + member.getPostalCode());
        }else {
            System.out.println("Ce membre n'existe pas.");
        }
    }


    private void afficherInformationsArbre() {
        System.out.println("Saisissez l'ID de l'arbre");
        int id = scanner.nextInt();
        Tree t = null ;

        if(t != null){
            System.out.println("Type arbre : " + t.getType());
            System.out.println("Code postal: " + t.getPostalCode());
            System.out.println("Hauteur: " + t.getHeight());
            System.out.println("Age: " + t.getAge());
            System.out.println("Etat: " + t.getCondition());
        }
        else {
            System.out.println("Cet arbre n'existe pas.");
        }
    }

    private void ajouterEquipeAOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id,organizations);
        if (org != null) {
            System.out.println("Saisissez l'id de l'équipe");
            Team team = DataManager.getTeamById(id,teams);
            if(team != null){
                if(team.getOrganization().getId() != org.getId()){
                    team.setOrganization(org);
                    org.addTeam(team);
                }else{
                    System.out.println("Cette équipe est fait déjà partie de cette organisation");
                }
            }else {
                System.out.println("Cette équipe n'existe pas");
            }
        }else{
            System.out.println("Cette organisation n'existe pas");
        }
    }

    private void afficherTachesFinaliseesEquipe() {
        System.out.println("Saisissez l'ID de l'équipe :");
        int teamId = scanner.nextInt();
        scanner.nextLine(); 
    
        
        Team team = DataManager.getTeamById(teamId, teams);
    
        if (team == null) {
            System.out.println("Aucune équipe trouvée avec cet ID.");
            return;
        }
    
        System.out.println("Tâches finalisées pour l'équipe : " + team.getTeamName());
    
        
        for (Member member : team.getMembers()) {
            
            for (Task task : member.getTasks()) {
        
                if (task.getTaskState().equalsIgnoreCase("done")) {
                   
                    System.out.println("ID de la tâche : " + task.getTaskId());
                    System.out.println("Type de la tâche : " + task.getTaskType());
                    System.out.println("Nom de la tâche : " + task.getTaskName());
                    System.out.println("État : " + task.getTaskState());
                    System.out.println("Date d'attribution : " + task.getAttrDate());
                    System.out.println("Date de fin : " + task.getEndDate());
                
                }
            }
        }
    
        
    }
    
    private void afficherTachesEquipe() {
    }

    private void  ajouterNouvelleOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation à ajouter");
        int id = scanner.nextInt();
        if(DataManager.getOrganizationById(id,organizations) != null) {
            System.out.println("Saisissez le nom de l'organisation");
            String name = scanner.nextLine();
            System.out.println("Saisissez l'adresse de l'organisation");
            String address = scanner.nextLine();
            System.out.println( "Saisissez le numéro de téléphone de l'organisation");
            String telNumber = scanner.nextLine();
            System.out.println( "Saisissez l'adresse courriel de l'organisation");
            String email = scanner.nextLine();
            this.organizations.add(new Organization(id, name, address, telNumber, email));
        }else{
            System.out.println("Erreur :  une organisation avec le même ID existe déjà dans le système");
        }
    }

    private void ajouterMembre() {
    }

    
    private void affichageOrganisations() {
        System.out.println("Voici la liste des Organisations");
    
    
        if (organizations.isEmpty()) {
            System.out.println("Aucune organisation disponible pour le moment ");
            return;
        }
        for (Organization org : organizations) {
            System.out.println("ID : " + org.toString());
           
    
            System.out.println("Nombre d'équipes associées : " + org.getTeams().size());
    
        
            int numberOfMembers = 0;
            for (Team team : org.getTeams()) {
                numberOfMembers += team.getMembers().size();
            }
            System.out.println("Nombre de membres est " + numberOfMembers);
    
            
            int treesPlanted = 0;
            int treesMonitored = 0;
            for (Team team : org.getTeams()) {
                for (Member member : team.getMembers()) {
                    for (Tree t : member.getPlantedTrees()) {
                        treesPlanted++;
                    }
                    for (Task task : member.getTasks()) {
                        if (task.getTaskType().equalsIgnoreCase("surveillance")) {
                            treesMonitored++;
                        }
                    }
                }
            }
            System.out.println("Nombre d'arbres plantés : " + treesPlanted);
            System.out.println("Nombre d'arbres surveillés : " + treesMonitored);

        }
    }
    

    private void afficherListeOrganisations() {
    }

    private void afficherEquipesOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id, organizations);
        if (org != null) {
            for(Team team : org.getTeams()) {

                System.out.println("+ ID de la team: " + team.getId());
                System.out.println("+ Nom : " + team.getTeamName());
                System.out.println("");
            }
        }

    }

    private void rechercherOrganisationParID() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization org = DataManager.getOrganizationById(id, organizations);
        if (org != null) {
            System.out.println("ID de l'organisation : " + org.getId());
            System.out.println("Nom de l'organisation : " + org.getName());
            System.out.println("Type : " + org.getType());
            System.out.println("Personne à contacter : " + org.getContactPerson());
            System.out.println("Adresse de l'organisation : " + org.getAddress());
            System.out.println("Code postal : " + org.getPostalCode());
            System.out.println("Pays : " + org.getCountry());
            System.out.println("Courriel de l'organisation : " + org.getEmail());
            System.out.println("Numéro de téléphone : " + org.getTelNumber());
        }else {
            System.out.println("Cette organisation n'existe pas.");
        }

    }


    private void afficherListeArbresSurveillesParOrganisation() {
        System.out.println("Saisir l'ID de l'organisation");
        int id = scanner.nextInt();
        Organization organisation = DataManager.getOrganizationById(id,this.organizations);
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
        System.out.print("Entrez le nom de l'organisation : ");
        String organisationName = scanner.nextLine();
        Organization organization = findOrganization(organisationName);

        if (organization != null) {
            System.out.print("Choisissez un volontaire : ");
            String volunteerName = scanner.nextLine();
            Member member = findMemberInorganisation(organization, volunteerName);

            if (member != null){

                System.out.print("Entrez le type de l'arbre : ");
                String type = scanner.nextLine();
                System.out.print("Entrez l'âge de l'arbre : ");
                int age = scanner.nextInt();
                System.out.print("Entrez la hauteur de l'arbre en mètre : ");
                double height = scanner.nextDouble();
                scanner.nextLine(); 

            
                System.out.println("Arbre planté par " + member.getName());
            } else {
                System.out.println("Volontaire non trouvé dans cette organisation.");
            }
        } else {
            System.out.println("organisation non trouvée.");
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



    private void listTreesByOrganization() {
        System.out.print("Entrez le nom de l'organization : ");
        String organizationName = scanner.nextLine();
        Organization organization = findOrganization(organizationName);

        if (organization != null) {
            ArrayList<Tree> trees = organization.getPlantedTrees();
            if (trees.isEmpty()) {
                System.out.println("Aucun arbre planté par cette organization.");
            } else {
                System.out.println("Arbres plantés par " + organization.getName() );
                for (Tree tree : trees) {
                    System.out.println(tree.afficherDetails());
                }
            }
        } else {
            System.out.println("Organization non trouvée.");
        }
    }

    public void stopSystem(){
        this.exit = true;
    }
    

    public Organization findOrganizationById(int id) {
        for (Organization organization : organizations) {
            if (organization.getId() == id) {
                return organization;
            }
        }
        return null;
    }

    private Member findMemberInorganisation(Organization organization, String name) {
        for (Member member : organization.getMembers()) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

}