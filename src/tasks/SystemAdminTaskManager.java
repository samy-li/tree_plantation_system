package tasks;

import db.DataManager;
import db.DataSet;
import organization.Organization;
import trees.Tree;
import users.Member;
import users.Team;

import java.util.ArrayList;
import java.util.Scanner;

public class SystemAdminTaskManager implements AdminRole, SystemAdminRole {
    private UserInputManager userInputManager;
    private DataManager dataManager;
    private DataSet dataSet;
    public SystemAdminTaskManager(UserInputManager userInputManager, DataSet dataSet, DataManager dataManager) {
        this.userInputManager = userInputManager;
        this.dataSet = dataSet;
        this.dataManager = dataManager;

    }
    @Override
    public void afficherInformationsMembre() {
        System.out.println("Saisissez l'ID du membre");
        int id = userInputManager.readMemberInput();
        Member member = dataManager.getMemberDataManager().getMemberById(id);
        if(member != null) {
            System.out.println("ID du membre: " + member.getId());
            System.out.println("Nom du membre: " + member.getName());
            System.out.println("Code postal: " + member.getPostalCode());
        }else {
            System.out.println("Ce membre n'existe pas.");
        }
    }

    @Override
    public void obtenirTachesMembre() {

        int memberId = userInputManager.readMemberInput();
        Member member = dataManager.getMemberDataManager().getMemberById(memberId);
        if (member == null) {
            System.out.println("L'ID fourni ne correspond à aucun membre.");
            return;
        }
        ArrayList<Task> memberTasks = member.getTasks();

        if (memberTasks.isEmpty()) {

            System.out.println("Ce membre n'a aucune tâche.");
            return;
        }
        System.out.println("Les tâches qui sont assignées au membre " + member.getName());


        for (Task task : memberTasks) {
            task.afficherDetailsTask();
        }
    }

    @Override
    public void obtenirTachesARealiserMembre() {

        int id = userInputManager.readMemberInput();

        Member member = dataManager.getMemberDataManager().getMemberById(id);

        if (member == null) {
            System.out.println("Aucun membre trouvé avec l'ID saisi");
            return;
        }

        System.out.println("Tâches à réaliser pour le membre " + member.getName());
        boolean hasPendingTasks = false;
        for (Task task : member.getTasks()) {
            if (task.getTaskState().equalsIgnoreCase("todo")) {
               task.afficherDetailsTask();
                hasPendingTasks = true;
            }
        }

        if (!hasPendingTasks) {
            System.out.println("Aucune tâche à réaliser assignée à ce membre");
        }
    }

    @Override
    public void obtenirTachesFinaliseesMembre() {
        int memberId = userInputManager.readMemberInput();

        Member member = dataManager.getMemberDataManager().getMemberById(memberId);

        if (member == null) {
            System.out.println("Aucun membre trouvé avec cet ID");
            return;
        }

        System.out.println("Tâches finalisées pour le membre : " + member.getName());

        for (Task task : member.getTasks()) {
            if (task.getTaskState().equalsIgnoreCase("done")) {
                task.afficherDetailsTask();
            }
        }
    }

    @Override
    public void afficherTachesParZone() {
        System.out.println("Saisissez le code postal");
        String postalCode = this.userInputManager.readPostalCodeInput();
        int taskCount = 0;
        for(Tree tree:dataSet.getTrees()) {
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

    @Override
    public void afficherListeArbresSurveillesParOrganisation() {
        int id = this.userInputManager.readOrganizationInput();
        Organization organisation = dataManager.getOrganizationDataManager().getOrganizationById(id);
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


    @Override
    public void afficherListeArbresSurveillesParEquipe()
    {
        int id = userInputManager.readTeamInput();
        Team team = dataManager.getTeamDataManager().getTeamById(id);
        if(team != null){
            if(team.getPlantedTrees().isEmpty()){
                System.out.println("Aucun arbre surveillé par cet équipe");

            }else {
                for(Tree tree:team.getPlantedTrees()){
                    System.out.println(tree.afficherDetails());
                }
            }}else {
            System.out.println("Cette équipe n'existe pas");
        }
    }

    @Override
    public void afficherListeArbresSurveillesParMembre()
    {
        int id = userInputManager.readMemberInput();
        Member member = dataManager.getMemberDataManager().getMemberById(id);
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

    @Override
    public void ajouterMembreAEquipe() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Saisissez l'ID de l'équipe");
        int id = userInputManager.readTeamInput();
        Team team = dataManager.getTeamDataManager().getTeamById(id);
        if(team == null){
            System.out.println("Cette équipe n'existe pas.");
        }else {
            System.out.println("Saisissez l'ID du membre");
            int memberId = userInputManager.readMemberInput();
            System.out.println("Saisissez le nom du membre");
            String name = scanner.nextLine();
            System.out.println("Saisissez le rôle du membre");
            String role = scanner.nextLine();
            team.addMember(new Member(memberId, name, role));
        }
    }

    @Override
    public void  ajouterNouvelleOrganisation() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Saisissez l'ID de l'organisation à ajouter");
        int id = userInputManager.readOrganizationInput();
        if(dataManager.getOrganizationDataManager().getOrganizationById(id) != null) {
            System.out.println("Saisissez le nom de l'organisation");
            String name = scanner.nextLine();
            System.out.println("Saisissez l'adresse de l'organisation");
            String address = scanner.nextLine();
            System.out.println( "Saisissez le numéro de téléphone de l'organisation");
            String telNumber = scanner.nextLine();
            System.out.println( "Saisissez l'adresse courriel de l'organisation");
            String email = scanner.nextLine();
            this.dataSet.getOrganizations().add(new Organization(id, name, address, telNumber, email));
        }else{
            System.out.println("Erreur :  une organisation avec le même ID existe déjà dans le système");
        }
    }

    @Override
    public void rechercherOrganisationParID() {
        int id = userInputManager.readOrganizationInput();
        Organization org = dataManager.getOrganizationDataManager().getOrganizationById(id);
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

    @Override
    public void afficherEquipesOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = userInputManager.readOrganizationInput();
        Organization org = dataManager.getOrganizationDataManager().getOrganizationById(id);
        if (org != null) {
            for(Team team : org.getTeams()) {

                System.out.println("+ ID de la team: " + team.getId());
                System.out.println("+ Nom : " + team.getTeamName());
                System.out.println("");
            }
        }

    }

    @Override
    public void ajouterEquipeAOrganisation() {
        System.out.println("Saisissez l'ID de l'organisation");
        int id = userInputManager.readOrganizationInput();
        Organization org = dataManager.getOrganizationDataManager().getOrganizationById(id);
        if (org != null) {
            int teamId = userInputManager.readTeamInput();
            Team team = dataManager.getTeamDataManager().getTeamById(teamId);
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

    @Override
    public void affichageOrganisations() {
        System.out.println("Voici la liste des Organisations");

        if (dataSet.getOrganizations().isEmpty()) {
            System.out.println("Aucune organisation dans le système");
            return;
        }
        for (Organization org : dataSet.getOrganizations()) {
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
}
