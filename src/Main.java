import authentification.Authentication;
import db.DataBase;
import treeTypes.Task;
import treeTypes.Tree;
import users.Employee;
import users.Member;
import users.Team;
import users.Volunteer;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Database db = new Database();
        System.out.println("Chargement des membres...");
        ArrayList<Member> members = db.loadMembersFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/person.csv");
        System.out.println("Chargement des tâches...");
        ArrayList<Task> tasks = db.loadTasksFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/tache.csv");
        System.out.println("Chargement des arbres...");
        ArrayList<Tree> trees = db.loadTreesFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/tree.csv");
        System.out.println("Chargement des équipes...");
        ArrayList<Team> teams = db.loadTeamsFromCSV("D:/MGL7010/test projet2/mgl-7010-projet-2/src/team.csv");


        Authentication auth = new Authentication();
        auth.login();


    }
}