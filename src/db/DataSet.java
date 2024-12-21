package db;

import organization.Organization;
import trees.Task;
import trees.Tree;
import users.Team;
import users.User;

import java.util.ArrayList;

public class DataSet {
    private ArrayList<Task> tasks;
    private ArrayList<Tree> trees;
    private ArrayList<Team> teams;
    private ArrayList<Organization> organizations;
    private ArrayList<User> users;
    public DataSet() {
        tasks = new ArrayList<>();
        trees = new ArrayList<>();
        teams = new ArrayList<>();
        organizations = new ArrayList<>();
        users = new ArrayList<>();
    }


    public ArrayList<Tree> getTrees(){
        return null;
    }

    public ArrayList<Task> getTasks() {
        return null;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public void setTrees(ArrayList<Tree> trees) {
        this.trees = trees;
    }

    public void setTeams(ArrayList<Team> teams) {
        this.teams = teams;
    }

    public void setOrganizations(ArrayList<Organization> organizations) {
        this.organizations = organizations;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }
}
