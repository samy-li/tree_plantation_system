import authentication.Authentication;
import db.*;
import organization.Organization;
import plantingSystem.*;
import tasks.*;
import trees.Tree;
import users.Member;
import users.Team;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Database db = new Database();
        System.out.println("Chargement des organisations...");
        ArrayList<Organization> organizations = db.loadOrganizationsFromCSV("D:\\MGL7010\\projet 3\\mgl7010-projet3\\src\\db\\organization.csv");
        System.out.println("Chargement des membres...");
        ArrayList<Member> members = db.loadMembersFromCSV("D:\\MGL7010\\projet 3\\mgl7010-projet3\\src\\db\\person.csv");
        System.out.println("Chargement des tâches...");
        ArrayList<Task> tasks = db.loadTasksFromCSV("D:\\MGL7010\\projet 3\\mgl7010-projet3\\src\\db\\tache.csv");
        System.out.println("Chargement des arbres...");
        ArrayList<Tree> trees = db.loadTreesFromCSV("D:\\MGL7010\\projet 3\\mgl7010-projet3\\src\\db\\tree.csv");
        System.out.println("Chargement des équipes...");
        ArrayList<Team> teams = db.loadTeamsFromCSV("D:\\MGL7010\\projet 3\\mgl7010-projet3\\src\\db\\team.csv");



        // Récupérer les équipes avec leur organisation assignée
        ArrayList<Team> teamsWithOrgs = DataManager.getTeamsWithOrganizations(teams,organizations);

        // Récupérer les organisations avec les équipes assignées
        ArrayList<Organization> organizationsWithTeams = DataManager.getOrganizationsWithTeams(teamsWithOrgs, organizations);



        ArrayList<Tree> treesByTask = DataManager.getTreesWithTask(tasks, trees);

        ArrayList<Member> membersWithTasks = DataManager.getMembersWithTasks(tasks, members);
        DataSet dataSet = new DataSet();
        dataSet.setOrganizations(organizationsWithTeams);
        dataSet.setTasks(tasks);
        dataSet.setTrees(treesByTask);
        dataSet.setMembers(membersWithTasks);


        Authentication auth = new Authentication();
        auth.login();
        if(auth.getCurrentUser() != null) {

            PlantingSystem system = new PlantingSystem(dataSet);
            UserInputManager userInputManager = new UserInputManager(new Scanner(System.in));
            DataManager dataManager = new DataManager(dataSet,
                    new TeamDataManager(dataSet.getTeams()),
                    new TreeDataManager(dataSet),
                    new MemberDataManager(dataSet.getMembers()),
                    new OrganizationDataManager(dataSet.getOrganizations()),
                    new TaskDataManager(dataSet.getTasks()));

            system.setOrganizationAdminPlantingSystem(new OrganizationAdminPlantingSystem(system,
                    new OrganizationAdminTaskManager(dataManager, userInputManager, dataSet)));
            system.setUserPlantingSystem(new UserPlantingSystem(new UserTaskManager(userInputManager, dataSet, dataManager), auth.getCurrentUser()));
            system.setTeamAdminPlantingSystem(new TeamAdminPlantingSystem(system, new TeamAdminTaskManager(dataManager, userInputManager, dataSet)));
            system.setSystemAdminPlantingSystem(new SystemAdminPlantingSystem(system, new SystemAdminTaskManager(userInputManager, dataSet, dataManager,
                    new TaskManager(dataSet))));

            system.startSystem(auth.getCurrentUser());


        }

    }
}