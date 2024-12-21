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

}
