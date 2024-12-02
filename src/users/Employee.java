package users;

import treeTypes.Task;

import java.util.ArrayList;

public class Employee extends Member{
    private int id;
    private String name;
    private String role;
    private ArrayList<Task> tasks;

    public Employee(int id, String name, String role, ArrayList<Task> tasks) {
        super(id,name,role);

        this.tasks = tasks;
    }