package plantingSystem;

import db.*;
import organization.Organization;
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
    ArrayList<Member> members;
    ArrayList<Task> tasks;
    ArrayList<Tree> trees;
    ArrayList<Team> teams;
    UserPlantingSystem userPlantingSystem;
    SystemAdminPlantingSystem systemAdminPlantingSystem;
    private boolean exit;
    private OrganizationAdminPlantingSystem organizationAdminPlantingSystem;
    private TeamAdminPlantingSystem teamAdminPlantingSystem;


    public PlantingSystem(DataSet dataset) {
        this.members = dataset.getMembers();
        this.tasks = dataset.getTasks();
        this.trees = dataset.getTrees();
        this.teams = dataset.getTeams();

    }
    public void startSystem(User currentUser) {
        exit = false;
        while (!exit) {
            if (Objects.equals(currentUser.getRole(), "system-admin")) {
                   this.systemAdminPlantingSystem.startSystem();
                }
            else if(Objects.equals(currentUser.getRole(), "organisation-admin")) {
            this.organizationAdminPlantingSystem.startSystem();
        }else if (Objects.equals(currentUser.getRole(), "team-admin")) {
            this.teamAdminPlantingSystem.startSystem();

            } else if (Objects.equals(currentUser.getRole(), "employee") || Objects.equals(currentUser.getRole(), "volunteer")) {
              this.userPlantingSystem.startSystem();

            }


        }
    }

    public void stopSystem(){
        this.exit = true;
    }


    public void setUserPlantingSystem(UserPlantingSystem userPlantingSystem) {
        this.userPlantingSystem = userPlantingSystem;
    }

    public void setSystemAdminPlantingSystem(SystemAdminPlantingSystem systemAdminPlantingSystem) {
        this.systemAdminPlantingSystem = systemAdminPlantingSystem;
    }

    public void setOrganizationAdminPlantingSystem(OrganizationAdminPlantingSystem organizationAdminPlantingSystem) {
        this.organizationAdminPlantingSystem = organizationAdminPlantingSystem;
    }

    public void setTeamAdminPlantingSystem(TeamAdminPlantingSystem teamAdminPlantingSystem) {
        this.teamAdminPlantingSystem = teamAdminPlantingSystem;
    }
}