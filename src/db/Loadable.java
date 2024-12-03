package db;

import treeTypes.Task;
import treeTypes.Tree;
import utilisateurs.Member;
import utilisateurs.Team;

import java.util.ArrayList;

public interface Loadable {
    ArrayList<Team> loadTeamsFromCSV(String path);
    ArrayList<Member> loadMembersFromCSV(String path);
    ArrayList<Tree> loadTreesFromCSV(String path);
    ArrayList<Task> loadTasksFromCSV(String path);
    ArrayList<Organisation> loadOrganizationsFromCSV(String path);
    ArrayList<Utilisateur> loadUsersFromCSV(String path);
}
