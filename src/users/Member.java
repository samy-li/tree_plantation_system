package users;


import tasks.Task;
import trees.Tree;
import java.util.ArrayList;

public class Member {
    private int id;
    private String name;
    private String role;
    private String postalCode;
    private Team team;
    private ArrayList<Tree> plantedTrees;
    private ArrayList<Task> tasks;

    public Member(int id, String name, String role, String postalCode) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.postalCode = postalCode;
        this.team = null;
        this.plantedTrees = new ArrayList<>();
        this.tasks = new ArrayList<>();
    }

    public Member(int id,String name, String role){
        this.id = id;
        this.name = name;
        this.role = role;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getPostalCode(){
        return this.postalCode;
    }

    public ArrayList<Tree> getPlantedTrees() {
        return this.plantedTrees;
    }

    public void addTreeToPlantedTrees(Tree tree) {
        this.plantedTrees.add(tree);
    }

    public Team getTeam() {
        return team;
    }
    public void setTeam(Team team) {
        this.team = team;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void addTask(Task task) {
        this.tasks.add(task);
    }



}

