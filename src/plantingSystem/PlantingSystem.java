package plantingSystem;

import db.*;
import organization.Organization;
import tasks.UserInputManager;
import tasks.UserTaskManager;
import trees.Tree;
import tasks.Task;
import users.Member;
import users.Team;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

import users.User;

public class PlantingSystem {
    private ArrayList<Organization> organizations;
    private Scanner scanner;
    private UserTaskManager userTaskManager;
    ArrayList<Member> members;
    ArrayList<Task> tasks;
    ArrayList<Tree> trees;
    ArrayList<Team> teams;
    VolunteerPlantingSystem volunteerPlantingSystem;
    SystemAdminPlantingSystem systemAdminPlantingSystem;
    DataSet dataset;
    private boolean exit;
    private OrganizationAdminPlantingSystem organizationAdminPlantingSystem;
    private TeamAdminPlantingSystem teamAdminPlantingSystem;


    public PlantingSystem(DataSet dataset) {
        this.organizations = dataset.getOrganizations();
        this.scanner = new Scanner(System.in);
        this.members = dataset.getMembers();
        this.tasks = dataset.getTasks();
        this.trees = dataset.getTrees();
        this.teams = dataset.getTeams();
        User currentUser;
        DataManager dataManager = new DataManager(dataset,
                new TeamDataManager(dataset.getTeams()),
                new TreeDataManager(dataset.getTrees()),
                new MemberDataManager(dataset.getMembers()),
                new OrganizationDataManager(dataset.getOrganizations()),
                new TaskDataManager(dataset.getTasks()));
        this.volunteerPlantingSystem = new VolunteerPlantingSystem(new UserTaskManager(
                new UserInputManager(this.scanner),
                dataset, dataManager),
                currentUser);

    }
    public void startSystem(User currentUser) {
        exit = false;
        int option = -1;
        while (!exit) {
            if (Objects.equals(currentUser.getRole(), "system-admin")) {
                   this.systemAdminPlantingSystem.startSystem();
                }
            else if(Objects.equals(currentUser.getRole(), "organisation-admin")) {
            this.organizationAdminPlantingSystem.startSystem();
        }else if (Objects.equals(currentUser.getRole(), "team-admin")) {
            this.teamAdminPlantingSystem.startSystem();

            } else if (Objects.equals(currentUser.getRole(), "employee") || Objects.equals(currentUser.getRole(), "volunteer")) {
              this.volunteerPlantingSystem.startSystem();

            }


        }
    }

    public void stopSystem(){
        this.exit = true;
    }



}