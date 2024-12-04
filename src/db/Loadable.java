package db;

import trees.Task;
import trees.Tree;
import users.Member;
import users.Team;
import java.util.ArrayList;

public interface Loadable {
    ArrayList<Team> loadTeamsFromCSV(String path);
    ArrayList<Member> loadMembersFromCSV(String path);
    ArrayList<Tree> loadTreesFromCSV(String path);
    ArrayList<Task> loadTasksFromCSV(String path);
    ArrayList<Organisation> loadOrganizationsFromCSV(String path);
    ArrayList<Utilisateur> loadUsersFromCSV(String path);
}
