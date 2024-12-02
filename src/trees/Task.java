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

    public void setComment(String comment) {
        this.comment = comment;
    }
}
