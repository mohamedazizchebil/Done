package com.example.demo1;

import entities.DBconnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class DeveloperController implements Initializable {

    @FXML
    private Button TasksBtn;
    @FXML
    private Button ProfileButton;
    @FXML
    private Button logout;
    @FXML
    private Button homeBtn;
    @FXML
    private Label EmployeeName;
    @FXML
    private Label IdLabel;
    @FXML
    private Label TasksNumber;

    Stage stage;
    private int employeeId;
    private String employeeUserName;
    private String lastName;
    private String email;
    private String password;
    private int phone;





    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        homeBtn.setDisable(true);
        IdLabel.setVisible(false);
        String count = settasksNumber();           // Now call settasksNumber
        TasksNumber.setText(count);




    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;

    }
    public int getEmployeeId() {
        return employeeId;
    }


    public void getEmployee(int id) {
        try{
            Connection connection = DBconnection.connectDb();
            String sql = "SELECT * FROM employee WHERE employee_id = ? ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                employeeUserName = resultSet.getString("username");
                lastName = resultSet.getString("lastName");
                password = resultSet.getString("password");
                email = resultSet.getString("email");
                phone = resultSet.getInt("phoneNum");

            }
            EmployeeName.setText(employeeUserName);
            IdLabel.setText(String.valueOf(employeeId));


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String settasksNumber() {
        try {
            String sql =  "SELECT count(*) FROM tasks ";
            Connection connection = DBconnection.connectDb();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                String count = resultSet.getString(1);
                return count;

            }







        } catch (SQLException e) {
            e.printStackTrace();
        }


        return null;
    }



    public void logoutBtnAction(javafx.event.ActionEvent actionEvent) throws IOException {
        if (actionEvent.getSource() == logout) {
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("login.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            stage = (Stage) logout.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();


        }


    }
    public void editProfile(javafx.event.ActionEvent actionEvent) throws IOException {
        if (actionEvent.getSource() == ProfileButton) {
            FXMLLoader Loader = new FXMLLoader();
            int id = Integer.parseInt(IdLabel.getText());
            Loader.setLocation(getClass().getResource("editProfileDeveloper.fxml"));
            Parent root = Loader.load();
            DeveloperProfileController developer = Loader.getController();
            developer.SetDeveloperProfile(id);
            ProfileButton.getScene().getWindow().hide();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        }
    }
    public void tasks(javafx.event.ActionEvent actionEvent) throws SQLException, IOException {
        if (actionEvent.getSource() == TasksBtn) {
            FXMLLoader Loader = new FXMLLoader();
            int id = Integer.parseInt(IdLabel.getText());
            Loader.setLocation(getClass().getResource("EmployeeTasks.fxml"));
            Parent root = Loader.load();
            DeveloperTasksController taskController = Loader.getController();
            taskController.setTask(id);
            TasksBtn.getScene().getWindow().hide();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }


}


