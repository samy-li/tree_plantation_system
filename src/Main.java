import authentication.Authentication;
import db.DataManager;
import db.Database;
import organization.Organization;
import trees.Task;
import trees.Tree;
import users.Employee;
import users.Member;
import users.Team;
import users.Volunteer;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Database db = new Database();
        System.out.println("Chargement des organisations...");
        ArrayList<Organization> organizations = db.loadOrganizationsFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/organization.csv");
        System.out.println("Chargement des membres...");
        ArrayList<Member> members = db.loadMembersFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/person.csv");
        System.out.println("Chargement des tâches...");
        ArrayList<Task> tasks = db.loadTasksFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/tache.csv");
        System.out.println("Chargement des arbres...");
        ArrayList<Tree> trees = db.loadTreesFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/tree.csv");
        System.out.println("Chargement des équipes...");
        ArrayList<Team> teams = db.loadTeamsFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/team.csv");


        DataManager dataManager = new DataManager();

        // Récupérer les employés avec les tâches assignées
        ArrayList<Employee> employees = dataManager.getEmployees(members,tasks);


        // Récupérer les équipes avec leur organisation assignée
        ArrayList<Team> teamsWithOrgs = DataManager.getTeamsWithOrganizations(teams,organizations);

        // Récupérer les organisations avec les équipes assignées
        ArrayList<Organization> organizationsWithTeams = DataManager.getOrganizationsWithTeams(teamsWithOrgs, organizations);


        ArrayList<Volunteer> volunteers = DataManager.getVolunteers(members,tasks);
        ArrayList<Tree> treesByTask = DataManager.getTreesWithTask(tasks, trees);


        Authentication auth = new Authentication();
        auth.login();

        PlantingSystem system = new PlantingSystem(members,tasks, trees, teams, organizationsWithTeams);
        if(auth.isUserAuthenticated())
            system.startSystem(auth.getCurrentUser());




    }
}