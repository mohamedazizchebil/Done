package entities;
public class Task {

    private Integer id_task;
    private String name;
    private String status;
    private String priority;
    private int estimation;
    private int assignee;
    private Integer id_project;

    public Task(Integer id, String name, String status, String priority, Integer estimation,int assignee,Integer id_project) {
        this.id_task = id;
        this.name = name;
        this.status = status;
        this.priority = priority;
        this.estimation = estimation;
        this.assignee = assignee;
        this.id_project = id_project;
    }
    public Task( String name, String status, String priority, Integer estimation,int assignee,Integer id_project) {
        this.name = name;
        this.status = status;
        this.priority = priority;
        this.estimation = estimation;
        this.assignee = assignee;
        this.id_project = id_project;
    }

    public Integer getId_project() {
        return id_project;
    }

    public Integer getId_task() {
        return id_task;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public Integer getEstimation() {
        return estimation;
    }

    public int getAssignee() {
        return assignee;
    }
}
