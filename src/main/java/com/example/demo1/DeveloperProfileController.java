package com.example.demo1;

import entities.DBconnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class DeveloperProfileController implements Initializable {

    @FXML
    private Button HomeButton;
    @FXML
    private Button EditButton;
    @FXML
    private Button SaveButton;
    @FXML
    private Button TasksButton;
    @FXML
    private Button ProfileButton;
    @FXML
    private TextField NameTextField;
    @FXML
    private TextField EmailTextField;
    @FXML
    private TextField PhoneTextField;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField passwordTextField;
    @FXML
    private Label confirmLabel;
    @FXML
    private Label IdLabel;
    Stage stage;
    private Connection connection;
    private ResultSet resultSet;
    private PreparedStatement prepare;
    private Connection connection1;
    private PreparedStatement prepare1;
    private int id;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        NameTextField.setEditable(false);
        EmailTextField.setEditable(false);
        PhoneTextField.setEditable(false);
        usernameTextField.setEditable(false);
        passwordTextField.setEditable(false);
        ProfileButton.setDisable(true);
        IdLabel.setVisible(false);
        SaveButton.setDisable(true);


    }
    public void ReturnHomeButtonOnAction(javafx.event.ActionEvent actionEvent) throws IOException {
        if(actionEvent.getSource() == HomeButton){
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("Employee.fxml"));


            Parent root = Loader.load();
            DeveloperController developerController = Loader.getController();
            developerController.setEmployeeId(Integer.parseInt(IdLabel.getText()));
            developerController.getEmployee(Integer.parseInt(IdLabel.getText()));
            HomeButton.getScene().getWindow().hide();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();




        }
    }
    public void EditButtonOnAction(javafx.event.ActionEvent actionEvent) {
        if(actionEvent.getSource() == EditButton){
            SaveButton.setDisable(false);
            NameTextField.setEditable(true);
            EmailTextField.setEditable(true);
            PhoneTextField.setEditable(true);
            usernameTextField.setEditable(true);
            passwordTextField.setEditable(true);

        }

    }
    public void SaveButtonOnAction(javafx.event.ActionEvent actionEvent) {
        if(actionEvent.getSource() == SaveButton){
            HomeButton.setDisable(true);
            EditButton.setDisable(true);
            TasksButton.setDisable(true);
            String name = NameTextField.getText();
            String email = EmailTextField.getText();
            String phone = PhoneTextField.getText();
            String username = usernameTextField.getText();
            String password = passwordTextField.getText();

            if(name.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty() || username.trim().isEmpty() || password.trim().isEmpty()){
                confirmLabel.setText("All fields are required. Please fill them out.");
                return;


            }

            connection1 = DBconnection.connectDb();
            String sql1 = "UPDATE employee set firstName=?, username=?, email=? ,phoneNum=?, password=? WHERE employee_id = ?";
            try{
                prepare1=connection1.prepareStatement(sql1);
                prepare1.setString(1, name);
                prepare1.setString(2, username);
                prepare1.setString(3, email);
                prepare1.setString(4, phone);
                prepare1.setString(5, password);
                prepare1.setInt(6, id);
                prepare1.executeUpdate();
                SaveButton.setDisable(true);
                NameTextField.setEditable(false);
                EmailTextField.setEditable(false);
                PhoneTextField.setEditable(false);
                usernameTextField.setEditable(false);
                passwordTextField.setEditable(false);
                HomeButton.setVisible(true);
                confirmLabel.setText("Successfully Saved.");
                EditButton.setDisable(false);
                HomeButton.setDisable(false);
                TasksButton.setDisable(false);




            }
            catch (SQLException e) {
                throw new RuntimeException(e);
            }


        }
    }
    public void SetDeveloperProfile(int id){
        try{
            String sql = "SELECT * FROM employee WHERE employee_id = ? " ;
            Connection connection = DBconnection.connectDb();
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();
            while(resultSet.next()){
                IdLabel.setText(String.valueOf(id));
                NameTextField.setText(resultSet.getString("firstName"));
                EmailTextField.setText(resultSet.getString("email"));
                PhoneTextField.setText(String.valueOf(resultSet.getInt("phoneNum")));
                usernameTextField.setText(resultSet.getString("username"));
                passwordTextField.setText(resultSet.getString("password"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }


    public void Tasks(javafx.event.ActionEvent actionEvent) throws IOException {
        if (actionEvent.getSource() == TasksButton) {
            FXMLLoader Loader = new FXMLLoader();
            int id = Integer.parseInt(IdLabel.getText());
            Loader.setLocation(getClass().getResource("EmployeeTasks.fxml"));
            Parent root = Loader.load();
            DeveloperTasksController taskController = Loader.getController();
            taskController.setTask(id);
            TasksButton.getScene().getWindow().hide();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }
}
