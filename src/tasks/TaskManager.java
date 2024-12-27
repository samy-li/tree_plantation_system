package tasks;

import users.Member;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;
    private List<Member> members;
    private List<Task> toTreat;

    public TaskManager() {
        tasks = new ArrayList<>();
        members = new ArrayList<>();
        toTreat = new ArrayList<>();
    }


}
