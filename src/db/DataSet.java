package db;

import organization.Organization;
import tasks.PlantingService;
import tasks.Task;
import trees.Tree;
import users.Member;
import users.Team;
import users.User;

import java.util.ArrayList;

public class DataSet {
    private ArrayList<Task> tasks;
    private ArrayList<Tree> trees;
    private ArrayList<Team> teams;
    private ArrayList<Organization> organizations;
    private ArrayList<User> users;
    private ArrayList<Member> members;
    private ArrayList<Tree> plantedTrees;
    private ArrayList<Task> toTreat;

    public DataSet() {
        tasks = new ArrayList<>();
        trees = new ArrayList<>();
        teams = new ArrayList<>();
        organizations = new ArrayList<>();
        users = new ArrayList<>();
        members = new ArrayList<>();
        plantedTrees = new ArrayList<>();
        toTreat = new ArrayList<>();
    }


    public ArrayList<Tree> getTrees(){
        return this.trees;
    }

    public ArrayList<Task> getTasks() {
        return this.tasks;
    }

    public ArrayList<Organization> getOrganizations() {
        return this.organizations;
    }

    public ArrayList<Team> getTeams() {
        return this.teams;
    }

    public ArrayList<User> getUsers() {
        return this.users;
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

    public ArrayList<Member> getMembers() {
        return this.members;
    }

    public void setMembers(ArrayList<Member> members) {
        this.members = members;
    }
    public ArrayList<Tree> getPlantedTrees() {
        return this.plantedTrees;
    }
    public void addAPlantedTree(Tree tree) {
        plantedTrees.add(tree);
    }
    public ArrayList<Task> getToTreat() {
        return this.toTreat;
    }
    public void setToTreat(ArrayList<Task> toTreat) {
        this.toTreat = toTreat;
    }
}
