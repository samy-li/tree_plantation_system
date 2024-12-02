package trees;


public class Task {
    private int taskId;
    private int treeId;
    private int personId;
    private String taskType;
    private String taskName;
    private String attrDate;
    private String endDate;
    private String taskState;
    private String description;
    private double taskDuration;
    private String comment;

    public Task(int taskId, int treeId, int personId, String taskType, String taskName,
                String attrDate, String endDate,String taskState, String description,
                double taskDuration, String comment){
        this.taskId = taskId;
        this.treeId = treeId;
        this.personId = personId;
        this.taskType = taskType;
        this.taskName = taskName;
        this.attrDate = attrDate;
        this.endDate = endDate;
        this.taskState = taskState;
        this.description = description;
        this.taskDuration = taskDuration;
        this.comment = comment;

    }