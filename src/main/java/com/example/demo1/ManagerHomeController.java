package com.example.demo1;
import entities.DBconnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ManagerHomeController implements Initializable {

    @FXML
    private Button client_btn;

    @FXML
    private Button employee_btn;

    @FXML
    private Button projects;

    @FXML
    private Button homeBtn;

    @FXML
    private AnchorPane home_form;

    @FXML
    private Label home_totalEmployees;

    @FXML
    private Label home_totalInactiveEm;

    @FXML
    private Label home_totalProjects;

    @FXML
    private Button logout;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Button Profile;

    @FXML
    private Label username;

     @Override
     public void initialize(URL url, ResourceBundle resourceBundle) {
            homeBtn.setDisable(true);
            String count = setProjectNumbers();
            home_totalProjects.setText(count);
            String countEmployee = setEmployeesNumber();
            home_totalEmployees.setText(countEmployee);
        }


        public String setProjectNumbers() {
            try {
                String sql = "Select count(*) from project";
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
    public String setEmployeesNumber() {
        try {
            String sql = "Select count(*) from employee";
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






    public void Employees(javafx.event.ActionEvent actionEvent) {

            if (actionEvent.getSource() == employee_btn) {
                FXMLLoader Loader = new FXMLLoader();

                Loader.setLocation(getClass().getResource("employees.fxml"));

                try {
                    Loader.load();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                Parent p = Loader.getRoot();
                Stage stage = (Stage) employee_btn.getScene().getWindow();
                Scene scene = new Scene(p);
                stage.setScene(scene);
                stage.show();


            }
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
            Stage stage = (Stage) logout.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();


        }


    }
    public void editProfile(javafx.event.ActionEvent actionEvent) throws IOException, SQLException {
        if (actionEvent.getSource() == Profile) {
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("editProfile.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            ManagerProfileController manager = Loader.getController();
            manager.SetAdminProfile();

            Parent p = Loader.getRoot();
            Stage stage = (Stage) Profile.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();

        }
    }

    public void projects(javafx.event.ActionEvent actionEvent) {
        if (actionEvent.getSource() == projects) {
            FXMLLoader Loader = new FXMLLoader();
            Loader.setLocation(getClass().getResource("projects.fxml"));
            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }
            Parent p = Loader.getRoot();
            Stage stage = (Stage) projects.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();
        }

    }

}

