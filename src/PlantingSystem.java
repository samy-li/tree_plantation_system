import organization.Organization;
import trees.Tree;
import trees.Task;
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
    ArrayList<Member> members;
    ArrayList<Task> tasks;
    ArrayList<Tree> trees;
    ArrayList<Team> teams;
    public enum TreeState {
        EXCELLENT("excellent"),
        BON("bon"),
        MAUVAIS("mauvais"),
        MALADE("malade"),
        A_REtirer("à retirer"),
        MORT("mort");

        public final String state;
        TreeState(String state) {
            this.state = state;
        }

        public String getState() {
            return state;
        }
    }

    public PlantingSystem(ArrayList<Member> members, ArrayList<Task> tasks, ArrayList<Tree> trees, ArrayList<Team> teams, ArrayList<Organization> organizations) {
        this.organizations = organizations;
        this.scanner = new Scanner(System.in);
        this.members = members;
        this.tasks = tasks;
        this.trees = trees;
        this.teams = teams;
    }
    public void startSystem(User currentUser) {
        boolean exit = false;
        int option = -1;
        while (!exit) {
            if (Objects.equals(currentUser.getRole(), "system-admin")) {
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
                    System.out.println("14. Quitter");
                    System.out.print("Sélectionnez une option : ");
                    option = scanner.nextInt();
                    scanner.nextLine();
                    switch (option) {
                        case 1:
                            afficherInformationsMembre();
                            break;
                        case 2:
                            obtenirTachesMembre();
                            break;
                        case 3:
                            obtenirTachesARealiserMembre();
                            break;
                        case 4:
                            obtenirTachesFinaliseesMembre();
                            break;
                        case 5:
                            afficherTachesParZone();
                            break;
                        case 6:
                            afficherListeArbresSurveillesParOrganisation();
                            break;
                        case 7:
                            afficherListeArbresSurveillesParEquipe();
                            break;
                        case 8:
                            afficherListeArbresSurveillesParMembre();
                            break;
                        case 9:
                            ajouterMembreAEquipe();
                            break;
                        case 10:
                            ajouterNouvelleOrganisation();
                            break;
                        case 11:
                            rechercherOrganisationParID();
                            break;
                        case 12:
                            afficherEquipesOrganisation();
                            break;
                        case 13:
                            ajouterEquipeAOrganisation();
                            break;
                        case 14:
                            exit = true;
                            System.out.println("Fermeture du système.");
                            break;
                        default:
                            System.out.println("Option invalide. Veuillez réessayer.");
                    }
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
                        performTaskOnTree(currentUser);
                        break;
                    default:
                        System.out.println("Option invalide. Veuillez réessayer.");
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

    
    private void obtenirTachesARealiserMembre() {
    }

    private void obtenirTachesMembre() {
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

    private void performTaskOnTree(User currentUser) {
        System.out.println("Saisissez l'id de l'arbre");
        int id = scanner.nextInt();
        Tree tree = DataManager.getTreeById(id, trees);
        if (tree != null) {
            if (!tree.getTasks().isEmpty()) {
                System.out.println("Voici la liste des tâches disponibles à effectuer: ");
                if (Objects.equals(currentUser.getRole(), "volunteer")) {
                    int taskCount = 0;
                    for (Task task : tree.getTasks()) {

                        if (task.getTaskType().equalsIgnoreCase("basic") && task.getTaskState().equalsIgnoreCase("todo")) {
                            taskCount++;
                            System.out.println("ID: " + task.getTaskId() + " Nom de la tâche: " + task.getTaskName());
                            System.out.println("Saisissez l'ID de la tâche à effectuer");
                            int taskId = scanner.nextInt();
                            Task taskToDo = DataManager.getTaskById(taskId,this.tasks);
                            if(taskToDo!=null){
                                taskToDo.setTaskState("done");

                            }else {
                                System.out.println("Erreur lors de la récupération de la tâche");
                            }
                        }
                        if (taskCount == 0) {
                            System.out.println("Aucune tâche disponible pour ce membre");
                        }

                    }
                } else {
                    int taskCount = 0;
                    for (Task task : tree.getTasks()) {

                        if (!task.getTaskType().equalsIgnoreCase("basic") && task.getTaskState().equalsIgnoreCase("todo")) {
                            taskCount++;
                            System.out.println("ID: " + task.getTaskId() + " Nom de la tâche: " + task.getTaskName());
                            System.out.println("Saisissez l'ID de la tâche à effectuer");
                            int taskId = scanner.nextInt();
                            Task taskToDo = DataManager.getTaskById(taskId,this.tasks);
                            if(taskToDo!=null){
                                taskToDo.setTaskState("done");

                            }else {
                                System.out.println("Erreur lors de la récupération de la tâche");
                            }
                        }


                    }
                    if (taskCount == 0) {
                        System.out.println("Aucune tâche disponible pour ce membre");
                    }
                }

            } else {
                System.out.println("Aucne tâche ne peut être effectuée pour cette arbre");
            }

        } else {
            System.out.println("Cette arbre n'existe pas");
        }
    }

    public void signalerEtatArbre() {

        System.out.println("Saisissez l'ID de l'arbre :");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consomme la nouvelle ligne après l'entier


        Tree tree = DataManager.getTreeById(id, trees);
        if (tree != null) {
            System.out.println("Saisissez l'état de l'arbre parmi les choix suivants :");
            System.out.println("1. excellent");
            System.out.println("2. bon");
            System.out.println("3. mauvais");
            System.out.println("4. malade");
            System.out.println("5. à retirer");
            System.out.println("6. mort");

            int choix = scanner.nextInt();

            TreeState etat = null;

            switch (choix) {
                case 1:
                    etat = TreeState.EXCELLENT;
                    break;
                case 2:
                    etat = TreeState.BON;
                    break;
                case 3:
                    etat = TreeState.MAUVAIS;
                    break;
                case 4:
                    etat = TreeState.MALADE;
                    break;
                case 5:
                    etat = TreeState.A_REtirer;
                    break;
                case 6:
                    etat = TreeState.MORT;
                    break;
                default:
                    System.out.println("Choix invalide.");
                    return;
            }
            tree.setCondition(etat.getState());

            // Afficher l'état choisi
            System.out.println("L'arbre "+ tree.getType() + " avec l'ID " + tree.getId() + " est maintenat dans l'état suivant : " + tree.getCondition());
        } else {
            System.out.println("Cet arbre n'existe pas");

        }
    }


    private void afficherTachesArbre() {
        System.out.println("Saisissez l'ID de l'arbre");
        int id = scanner.nextInt();

        ArrayList<Tree> treesWithTasks = DataManager.getTreesWithTask(this.tasks, this.trees);

        Tree tree = DataManager.getTreeById(id, trees);

        if (tree != null) {
            ArrayList<Task> treeTasks = tree.getTasks();

            if (treeTasks != null && !treeTasks.isEmpty()) {
                for (Task task : treeTasks) {
                    System.out.println("+ ID de la tâche: " + task.getTaskId());
                    System.out.println("+ Type de la tâche: " + task.getTaskName());
                    System.out.println("+ Date d'attribution de la tâche: " + task.getAttrDate());
                    System.out.println("+ Date de finalisation de la tâche: " + (!task.getEndDate().isEmpty() ? task.getEndDate()  : "Pas encore effectuée"));
                    System.out.println(' ');
                }
            } else {
                System.out.println("Aucune tâche associée à cet arbre.");
            }
        } else {
            System.out.println("Aucun arbre trouvé avec cet ID.");
        }
    }

    private void afficherInformationsArbre() {
        System.out.println("Saisissez l'ID de l'arbre");
        int id = scanner.nextInt();
        Tree t = DataManager.getTreeById(id, trees);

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

    private void afficherTachesFinaliseesEquipe(ArrayList<Team> teams, ArrayList<Task> tasks) {
        System.out.println("Saisissez l'ID de l'équipe ");
        int teamId = scanner.nextInt();
        scanner.nextLine(); 
    
        Team team = DataManager.getTeamById(teamId, teams);
        if (team == null) {
            System.out.println("Aucune équipe trouvée avec cet ID");
            return;
        }
    
        ArrayList<Task> teamTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTreeId() == team.getId()) { 
                teamTasks.add(task);
            }
        }
    
        if (teamTasks.isEmpty()) {
            System.out.println("Aucune tâche assignée à cette équipe.");
            return;
        }
    
        System.out.println("les tâches finalisées pour l'équipe " + team.getTeamName());
        boolean hasCompletedTasks = false;
    
        for (Task task : teamTasks) {
            if ("done".equalsIgnoreCase(task.getTaskState())) {
                hasCompletedTasks = true;
                System.out.println("ID de la tâche : " + task.getTaskId());
                System.out.println("Nom de la tâche : " + task.getTaskName());
                System.out.println("Type de tâche : " + task.getTaskType());
                System.out.println("Description : " + task.getDescription());
                System.out.println("Durée : " + task.getTaskDuration() + " heures");
                System.out.println("Commentaire : " + task.getComment());
            }
        }
    
        if (!hasCompletedTasks) {
            System.out.println("Aucune tâche finalisée pour cette équipe.");
        }
    }
    

    
        private void afficherTachesARealiserEquipe(ArrayList<Task> tasks, ArrayList<Team> teams, int teamId) {
            System.out.println("Voici les tâches à réaliser pour l'équipe avec ID  " + teamId);
            
            // Recherche de l'équipe par ID
            Team team = DataManager.getTeamById(teamId, teams);
            
            if (team == null) {
                System.out.println("L'équipe avec l'ID " + teamId + " n'existe pas");
                return;
            }
        
            // Filtrage des tâches à réaliser (celles dont l'état est 'à réaliser')
            ArrayList<Task> tasksToDo = new ArrayList<>();
            for (Task task : tasks) {
                if ("à réaliser".equalsIgnoreCase(task.getTaskState())) {
                    // Vérifier si la tâche correspond à l'équipe 
                    if (task.getTaskType().equalsIgnoreCase("team") && task.getTreeId() == team.getId()) {
                        tasksToDo.add(task);
                    }
                }
            }
        
            if (tasksToDo.isEmpty()) {
                System.out.println("Aucune tâche à réaliser pour cette équipe");
            } else {
                // Affichage des tâches à réaliser pour l'équipe
                for (Task task : tasksToDo) {
        
                    System.out.println("ID de la tâche est  " + task.getTaskId());
                    System.out.println("Le nom de la tâche est  " + task.getTaskName());
                    System.out.println("Le type de la tâche est " + task.getTaskType());
                    System.out.println("La date d'attribution est  " + task.getAttrDate());
                    System.out.println("La date de fin : " + task.getEndDate());
                    System.out.println("l'etat de la tâche est " + task.getTaskState());
                    System.out.println("La description de la tache  " + task.getDescription());
                    System.out.println("La durée estimée : " + task.getTaskDuration() );
                    System.out.println("voici le Commentaire  " + task.getComment());
                    
                }
            }
        }
        
    }

    private void afficherTachesEquipe() {
    }

    private void addOrganisation() {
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
    
          System.out.println("Saisissez l'ID du membre ");
int id = scanner.nextInt();
scanner.nextLine(); // Consomme la ligne restante après nextInt()

if (DataManager.getMemberById(id, members) != null) {
    System.out.println("Un membre avec cet ID existe déjà");
} else {
    System.out.println("Saisissez le nom du membre  ");
    String name = scanner.nextLine();

    System.out.println("Rôle du membre (employee, volunteer, team-admin, organization-admin, system-admin)  ");
    String role = scanner.nextLine().toLowerCase();

    // Validation des rôles
    if (!role.equals("employee") && !role.equals("volunteer") &&
        !role.equals("team-admin") && !role.equals("organization-admin") &&
        !role.equals("system-admin")) {
        System.out.println("Rôle invalide. Les rôles valides sont : employee, volunteer, team-admin, organization-admin, system-admin.");
        return; // Arrête la méthode si le rôle est invalide
    }

    System.out.println("Saisissez le code postal du membre ");
    String postalCode = scanner.nextLine();

    Member newMember = new Member(id, name, postalCode);

    // Ajout du membre à la liste
    members.add(newMember);
    System.out.println("Membre ajouté avec succès  " + newMember.getName() + " (Rôle : " + role + ")");
}

    
        
    
        private void affichageOrganisations() {

    }

    private void afficherListeOrganisations() {
        System.out.println("Voici la liste des organisations disponibles : ");
        if (organizations.isEmpty()) {
            System.out.println("Aucune organisation disponible");
        } else {
            for (Organization org : organizations) {
                System.out.println(" ID de l'organisation " + org.getId());
                System.out.println(" Le nom de l'organisation est  " + org.getName());
                System.out.println(" Le type : " + org.getType());
                System.out.println(" le contact personnel est " + org.getContactPerson());
                System.out.println(" l'email  " + org.getEmail());
                System.out.println(" Téléphone : " + org.getTelNumber());
                System.out.println(" Adresse est : " + org.getAddress());
                System.out.println("Pays est  : " + org.getCountry());
                System.out.println(" Code Postal : " + org.getPostalCode());
                
            }
        }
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

    private void ajouterNouvelleOrganisation() {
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
                scanner.nextLine(); // Consume newline

                //member.plantTree(0, type, "", height, age, "season", "etat");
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
        int organisationId = -1;
        String organisationName = "";
        while (organisationId == -1) {
            System.out.println("Entrez l'id de l'organisation (obligatoire): ");
            organisationId = scanner.nextInt();
        }

        while (organisationName.isEmpty()){
            System.out.print("Entrez le nom de l'organisation (obligatoire) : ");
            organisationName = scanner.nextLine();
        }
        System.out.print("Entrez l'adresse de l'organisation : ");
        String organisationAddress = scanner.nextLine();
        System.out.print("Entrez le numéro de téléphone : ");
        String orgTelNumber = scanner.nextLine();

        System.out.print("Entrez l'adresse courriel : ");
        String orgMail = scanner.nextLine();

        if (findOrganizationById(organisationId) != null) {
            System.out.println("Une organisation avec cet ID existe déjà. Veuillez en choisir un autre.");
            return;
        }

        if (findOrganization(organisationName) != null) {
            System.out.println("Une organisation avec ce nom existe déjà. Veuillez choisir un autre nom.");
            return;
        }
        Organization neworganisation = new Organization(organisationId, organisationName, organisationAddress, orgTelNumber,orgMail);

        organizations.add(neworganisation);
        System.out.println("organisation ajoutée avec succès : " + neworganisation.getName());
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
