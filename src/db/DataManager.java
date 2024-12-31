package db;

import organization.Organization;
import tasks.Task;
import trees.Tree;
import users.Employee;
import users.Member;
import users.Team;
import users.Volunteer;

import java.util.ArrayList;

public class DataManager {
    private TreeDataManager treeDataManager;
    private DataSet dataset;
    private TeamDataManager teamDataManager;
    private MemberDataManager memberDataManager;
    private OrganizationDataManager organizationDataManager;
    private TaskDataManager taskDataManager;
    public DataManager(DataSet dataSet, TeamDataManager teamDataManager, TreeDataManager treeDataManager,
                       MemberDataManager memberDataManager,
                       OrganizationDataManager organizationDataManager,
                       TaskDataManager taskDataManager) {
        this.dataset = dataSet;
        this.teamDataManager = teamDataManager;
        this.treeDataManager = treeDataManager;
        this.memberDataManager = memberDataManager;
        this.organizationDataManager = organizationDataManager;
        this.taskDataManager = taskDataManager;
    }



    public static ArrayList<Tree> getTreesWithTask(ArrayList<Task> tasks, ArrayList<Tree> trees) {
        ArrayList<Tree> treesWithTasks = new ArrayList<>();

        for (Tree tree : trees) {
            for (Task task : tasks) {
                if (task.getTreeId() == tree.getId() && !tree.getTasks().contains(task)) {
                    tree.addTask(task);
                }
            }
            treesWithTasks.add(tree);
        }

        return treesWithTasks;
    }
    public static ArrayList<Organization> getOrganizationsWithTeams(ArrayList<Team> teams, ArrayList<Organization> organizations) {
        ArrayList<Organization> organizationsWithTeams = new ArrayList<>();
        for(Organization org : organizations) {
        for(Team team:teams){
            if(team.getOrganizationId() == org.getId() && !org.getTeams().contains(team)) {
                org.getTeams().add(team);
            }
        }
        organizationsWithTeams.add(org);
        }
        return organizationsWithTeams;
    }

    public static ArrayList<Team> getTeamsWithOrganizations(ArrayList<Team> teams, ArrayList<Organization> organizations) {
        ArrayList<Team> teamsWithOrganizations = new ArrayList<>();
        for(Team team : teams) {
            for(Organization org:organizations){
                if(org.getId() == team.getId()) {
                    team.setOrganization(org);
                    break;
                }
                teamsWithOrganizations.add(team);
            }
        }
        return teamsWithOrganizations;
    }

    public static ArrayList<Member> getMembersWithTasks(ArrayList<Task> tasks, ArrayList<Member> members) {
        ArrayList<Member> membersWithTasks = new ArrayList<>();
        for (Member member : members) {
            for (Task task : tasks) {
                if (task.getPersonId() == member.getId()) {
                    member.addTask(task);
                }
            }
            membersWithTasks.add(member);
        }
        return membersWithTasks;
    }

public TreeDataManager getTreeDataManager() {
        return treeDataManager;
}

    public MemberDataManager getMemberDataManager() {
        return memberDataManager;
    }

    public OrganizationDataManager getOrganizationDataManager() {
        return organizationDataManager;
    }

    public TeamDataManager getTeamDataManager() {

        return teamDataManager;
    }

    public TaskDataManager getTaskDataManager() {
        return taskDataManager;

    }
}
