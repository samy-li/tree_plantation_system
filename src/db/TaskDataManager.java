package db;

import tasks.Task;

import java.util.ArrayList;

public class TaskDataManager {
    private ArrayList<Task> tasks;
    public TaskDataManager(ArrayList<Task> tasks) {
        this.tasks  = tasks;
    }
    public ArrayList<Task> getTasks() {
        return tasks;
    }
    public Task getTaskById(int id) {
        for (Task task : tasks) {
            if (task.getTaskId() == id) {
            return task;}
        }
        return null;
    }
}
