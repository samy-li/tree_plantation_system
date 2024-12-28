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
    public void ajouterNouvelleOrganisation() {

    }

    @Override
    public void rechercherOrganisationParID() {

    }

    @Override
    public void afficherEquipesOrganisation() {

    }

    @Override
    public void ajouterEquipeAOrganisation() {

    }

    @Override
    public void affichageOrganisations() {

    }
}
