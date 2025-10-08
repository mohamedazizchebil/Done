package entities;

import java.time.LocalDate;
import java.util.Date;

public class Project {
    private int id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private String projectOwner;
    public Project(int id, String name, LocalDate startDate, LocalDate endDate, String projectOwner) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.projectOwner = projectOwner;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public String getProjectOwner() {
        return projectOwner;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public void setProjectOwner(String projectOwner) {
        this.projectOwner = projectOwner;
    }

}
