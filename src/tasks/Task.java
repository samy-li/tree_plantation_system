package tasks;


import java.time.LocalDate;

public class Task {
    private int taskId;
    private int treeId;
    private int personId;
    private String taskType;
    private String taskName;
    private String attrDate;
    private String endDate;
    private String taskState;
    private String priority;
    private String description;
    private double taskDuration;
    private String comment;
    private LocalDate dueDate;
    private int frequencyInDays;
    private double estimatedDuration;

    public Task(int taskId, int treeId, int personId, String taskType, String taskName,
                String attrDate, String endDate,String taskState, String priority, String description,
                double taskDuration, String comment){
        this.taskId = taskId;
        this.treeId = treeId;
        this.personId = personId;
        this.taskType = taskType;
        this.taskName = taskName;
        this.attrDate = attrDate;
        this.endDate = endDate;
        this.taskState = taskState;
        this.priority = priority;
        this.description = description;
        this.taskDuration = taskDuration;
        this.comment = comment;
        this.dueDate = LocalDate.now();

    }

    public int getTaskId() {
        return this.taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public int getTreeId() {
        return this.treeId;
    }

    public void setTreeId(int treeId) {
        this.treeId = treeId;
    }

    public int getPersonId() {
        return this.personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public String getTaskType() {
        return this.taskType;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getAttrDate() {
        return attrDate;
    }

    public void setAttrDate(String attrDate) {
        this.attrDate = attrDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getTaskState() {
        return taskState;
    }

    public void setTaskState(String taskState) {
        this.taskState = taskState;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getTaskDuration() {
        return taskDuration;
    }

    public void setTaskDuration(double taskDuration) {
        this.taskDuration = taskDuration;
    }

    public String getComment() {
        return comment;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
    public void afficherDetailsTask() {
        System.out.println("ID de la tâche  est  " + this.getTaskId());
        System.out.println("Nom de la tâche est  " + this.getTaskName());
        System.out.println("le Type de la tache est " + this.getTaskType());
        System.out.println("La date d'attributution de la tache est  " + this.getAttrDate());
        System.out.println("Date de fin est  " + this.getEndDate());
        System.out.println("État est  " + this.getTaskState());
        System.out.println("Description   " + this.getDescription());
        System.out.println("Durée estimée est  " + this.getTaskDuration() + " heures");
        System.out.println("Commentaire  " + this.getComment());
    }

    // le choix de mettre la méthode ici est justifié par le principe Information Expert
    // la classe Task contient toutes les informations nécessaires pour créer la nouvelle tâche
    public Task generateNextTask() {
        LocalDate newDueDate = this.dueDate.plusDays(this.frequencyInDays);
        return new Task(this.taskId, this.treeId, this.personId, this.taskType, this.taskName,
                this.attrDate, this.endDate,this.taskState, "medium", this.description,
        this.taskDuration, this.comment);
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void markAsOutdated() {
        this.taskState = "Outdated";
    }
}
