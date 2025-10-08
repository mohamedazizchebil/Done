package com.example.demo1;

import entities.DBconnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class UpdateTaskController implements Initializable {

    @FXML
    private TextField TaskName;
    @FXML
    private ComboBox<String> Priority;
    @FXML
    private ComboBox<String> Status;
    @FXML
    private ComboBox<Integer> Assignee;
    @FXML
    private TextField Estimation;
    @FXML
    private Label id;
    @FXML
    private Label IdLabel;
    Connection connect;
    PreparedStatement prepare;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addtaskPriority();
        addtaskStatus();
        addTaskAssignee();

    }
    public void setidLabel(int id){
        IdLabel.setText(String.valueOf(id));
    }
    @FXML
    void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    public void addtaskPriority() {
        Priority.getItems().addAll("High", "Medium", "Low", "Critical");
    }

    public void addtaskStatus() {
        Status.getItems().addAll("To do", "In progress", "Done");
    }


    public ObservableList<Integer> getEmployeeid() {
        ObservableList<Integer> employeeid = FXCollections.observableArrayList();
        String sql = "SELECT employee_id FROM employee";

        connect = DBconnection.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            ResultSet result = prepare.executeQuery();
            while (result.next()) {
                employeeid.add(result.getInt("employee_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return employeeid;
    }
    public void addTaskAssignee() {
        ObservableList<Integer> employeeid = getEmployeeid();
        Assignee.setItems(employeeid);
    }

    public void setTask(String taskname ,String taskstatus,String taskpriority,int assignee,int estimation,int idtask) {
        TaskName.setText(taskname);
        Status.setValue(taskstatus);
        Priority.setValue(taskpriority);
        Assignee.setValue(assignee);
        Estimation.setText(String.valueOf(estimation));
        id.setText(String.valueOf(idtask));


    }
    @FXML
    void updateTask(ActionEvent event) {
        String sql = "UPDATE tasks SET TaskName = ?, status = ?, priority = ?, assignee = ?, estimation = ? WHERE id = ?";
        connect = DBconnection.connectDb();

        try {
            if (TaskName.getText().isEmpty()
                    || Status.getSelectionModel().isEmpty()
                    || Priority.getSelectionModel().isEmpty()
                    || Assignee.getSelectionModel().isEmpty()
                    || Estimation.getText().isEmpty() ) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields.");
                alert.showAndWait();
                return;
            }

            prepare = connect.prepareStatement(sql);
            prepare.setString(1, TaskName.getText());
            prepare.setString(2, Status.getSelectionModel().getSelectedItem());
            prepare.setString(3, Priority.getSelectionModel().getSelectedItem());
            prepare.setInt(4, Assignee.getSelectionModel().getSelectedItem());
            prepare.setInt(5, Integer.parseInt(Estimation.getText()));
            prepare.setInt(6, Integer.parseInt(id.getText()));
            prepare.executeUpdate();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information Message");
            alert.setHeaderText(null);
            alert.setContentText("Successfully Updated!");
            alert.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
