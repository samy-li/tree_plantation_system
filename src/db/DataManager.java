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
    public DataManager(DataSet dataSet, TeamDataManager teamDataManager, TreeDataManager treeDataManager,
                       MemberDataManager memberDataManager,
                       OrganizationDataManager organizationDataManager) {
        this.dataset = dataSet;
        this.teamDataManager = teamDataManager;
        this.treeDataManager = treeDataManager;
        this.memberDataManager = memberDataManager;
        this.organizationDataManager = organizationDataManager;
    }
    public static Member getMemberById(int id, ArrayList<Member> members) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    public static Team getTeamById(int id, ArrayList<Team> teams) {
        for (Team team : teams) {
            if (team.getId() == id) {
                return team;
            }
        }
        return null;
    }


    public static ArrayList<Team> getTeamsWithMembers(ArrayList<Team> teams, ArrayList<Member> members) {
        for (Team team : teams) {
            for (Member member : members) {
                if (member.getId() == team.getId()) {
                    team.addMember(member);
                }
            }
        }
        return teams;
    }


    public ArrayList<Employee> getEmployees(ArrayList<Member> members, ArrayList<Task> tasks) {
        ArrayList<Employee> employees = new ArrayList<>();

        for (Member member : members) {

            ArrayList<Task> taskList = new ArrayList<>();
            if(!member.getRole().equalsIgnoreCase("volunteer")) {
                //System.out.println(member.getRole());

                for (Task task : tasks) {
                    //System.out.println(task.getTreeId());
                    if(task.getPersonId() == member.getId()) {
                        taskList.add(task);

                    }
                }
                employees.add(new Employee(member.getId(),member.getName(), member.getRole(), taskList));
            }
        }
        return employees;
    }

    public static ArrayList<Volunteer> getVolunteers(ArrayList<Member> members, ArrayList<Task> tasks) {
        ArrayList<Volunteer> volunteers = new ArrayList<>();

        for (Member member : members) {

            ArrayList<Task> taskList = new ArrayList<>();
            if(member.getRole().equalsIgnoreCase("volunteer")) {
                //System.out.println(member.getRole());

                for (Task task : tasks) {
                    //System.out.println(task.getTreeId());
                    if(task.getPersonId() == member.getId()) {
                        taskList.add(task);

                    }
                }
                volunteers.add(new Volunteer(member.getId(),member.getName(), member.getRole(), taskList));
            }
        }
        return volunteers;
    }
    public static Task getTaskById(int id, ArrayList<Task> tasks) {
        for (Task task : tasks) {
            if(task.getTaskId() == id) {
                return task;
            }
        }
        return null;
    }

    public static Organization getOrganizationById(int orgId, ArrayList<Organization> organisations) {
        for(Organization org:organisations){
            if(org.getId() == orgId) {
                return org;
            }
        }
        return null;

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
}
