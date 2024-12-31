import authentication.Authentication;
import db.DataManager;
import db.DataSet;
import db.Database;
import organization.Organization;
import plantingSystem.PlantingSystem;
import tasks.Task;
import trees.Tree;
import users.Member;
import users.Team;

import java.util.ArrayList;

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

        PlantingSystem system = new PlantingSystem(dataSet);
        if(auth.isUserAuthenticated())
            system.startSystem(auth.getCurrentUser());




    }
}