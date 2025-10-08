package com.example.demo1;

import entities.DBconnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class AddTaskController implements Initializable{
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
        private Label IdLabel;
        Connection connect;
        PreparedStatement prepare;



        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {
            addtaskPriority();
            addtaskStatus();
            addTaskAssignee();
            IdLabel.setVisible(false);


        }


        @FXML
        void cancel(ActionEvent event) {
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.close();
        }
        public void setidLabel(int id){
            IdLabel.setText(String.valueOf(id));
        }


    public void addTask(ActionEvent event) {
        String sql = "INSERT INTO tasks (TaskName, status, priority, assignee, estimation,id_project) VALUES (?, ?, ?, ?, ?,?)";

        connect = DBconnection.connectDb();
        try {
            Alert alert;
            if (TaskName.getText().isEmpty()
                    || Status.getSelectionModel().isEmpty()
                    || Priority.getSelectionModel().isEmpty()
                    || Estimation.getText().isEmpty()) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();
            } else {
                prepare = connect.prepareStatement(sql);
                prepare.setString(1, TaskName.getText());
                prepare.setString(2, Status.getSelectionModel().getSelectedItem());
                prepare.setString(3, Priority.getSelectionModel().getSelectedItem());
                prepare.setInt(4, Assignee.getSelectionModel().getSelectedItem());
                prepare.setInt(5, Integer.parseInt(Estimation.getText()));
                prepare.setInt(6, Integer.parseInt(IdLabel.getText()));
                prepare.executeUpdate();

                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Successfully Added!");
                alert.showAndWait();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
}




