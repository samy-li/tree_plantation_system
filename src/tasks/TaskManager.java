package tasks;

import db.DataSet;
import users.Member;

import java.time.Instant;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.*;

public class TaskManager {
    private DataSet dataSet;
    private List<Task> tasks;
    private List<Member> members;
    private List<Task> toTreat;

    public TaskManager(DataSet dataSet) {
        this.dataSet = dataSet;
        tasks = dataSet.getTasks() ;
        members = dataSet.getMembers() ;
        toTreat = dataSet.getToTreat() ;
    }
    public void addMember(Member member) {
        members.add(member);
    }

    public void addTask(Task task) {
        tasks.add(task);
    }


    public void updatingTasks() {
        updateOutdatedTasks();
        generateNewTasks();
        cleanRepetitiveTasks();
    }


    public void updateOutdatedTasks() {
        for (Task task : tasks) {
            if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now())) {
                task.markAsOutdated();
                toTreat.add(task);
                System.out.println("Tâche périmée ajoutée : " + task);
            } else if (task.getDueDate() == null) {
                System.out.println("La tâche " + task.getTaskName() + " avec l'ID: " + task.getTaskId() +" n'a pas de date d'échéance définie.");
            }
        }
    }

    // Générer de nouvelles tâches à partir de la liste toTreat
    public void generateNewTasks() {
        for (Task outdatedTask : dataSet.getToTreat()) {
            Task newTask = outdatedTask.generateNextTask();
            tasks.add(newTask);
            System.out.println("Nouvelle tâche générée : " + newTask);
        }
        toTreat.clear();
    }

    // Nettoyer les tâches redondantes
    public void cleanRepetitiveTasks() {
        Set<String> seenTasks = new HashSet<>();
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            String taskKey = task.getTreeId() + "-" + task.getTaskName();
            if (seenTasks.contains(taskKey)) {
                iterator.remove();
                System.out.println("Tâche redondante supprimée : " + task.getTaskName());
            } else {
                seenTasks.add(taskKey);
            }
        }
    }

    // Assigner une tâche à un membre
    public void assignTaskToMember(int taskId, int memberId) {
        Task task = tasks.stream().filter(t -> t.getTreeId() == taskId).findFirst().orElse(null);
        Member member = members.stream().filter(m -> m.getId() == memberId).findFirst().orElse(null);

        if (task != null && member != null) {

            if (task.getTaskType().equalsIgnoreCase("Professional") && !member.getRole().equalsIgnoreCase("volunteer") ||
                    task.getTaskType().equals("Volontaire") && member.getRole().equals("Volontaire")) {
                System.out.println("Tâche " + task.getTaskName() + " assignée à " + member.getName());
                task.setTaskState("done");
            } else {
                System.out.println("Erreur : Rôle incompatible avec le type de tâche");
            }
        } else {
            System.out.println("Erreur : Tâche ou membre non trouvé");
        }
    }

    public void displayTasks() {
        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}


