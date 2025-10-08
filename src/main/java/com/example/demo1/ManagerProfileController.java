package com.example.demo1;

import entities.DBconnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class ManagerProfileController implements Initializable {
    @FXML
    private Button HomeButton;
    @FXML
    private Button EditButton;
    @FXML
    private Button SaveButton;
    @FXML
    private Button ProfilBtn;
    @FXML
    private Button ProjectBtn;
    @FXML
    private Button EmployeeBtn;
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
    private javafx.scene.control.Label confirm;

    Stage stage;
    private Connection connection;
    private ResultSet resultSet;
    private PreparedStatement prepare;
    private Connection connection1;
    private PreparedStatement prepare1;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        NameTextField.setEditable(false);
        EmailTextField.setEditable(false);
        PhoneTextField.setEditable(false);
        usernameTextField.setEditable(false);
        passwordTextField.setEditable(false);
        SaveButton.setDisable(true);
        ProfilBtn.setDisable(true);



    }
    public void ReturnHomeButtonOnAction(javafx.event.ActionEvent actionEvent) {
        if(actionEvent.getSource() == HomeButton){
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("test.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            stage = (Stage) HomeButton.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();
        }
    }
    public void Projects(javafx.event.ActionEvent actionEvent) {
        if(actionEvent.getSource() == ProjectBtn){
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("projects.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            stage = (Stage) HomeButton.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();
        }
    }
    public void employees(javafx.event.ActionEvent actionEvent) {
        if(actionEvent.getSource() == EmployeeBtn){
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("employees.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            stage = (Stage) HomeButton.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();
        }
    }
    public void EditButtonOnAction(javafx.event.ActionEvent actionEvent) {
        if(actionEvent.getSource() == EditButton){
            HomeButton.setVisible(false);
            EditButton.setDisable(true);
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
            String name = NameTextField.getText();
            String email = EmailTextField.getText();
            String phone = PhoneTextField.getText();
            String username = usernameTextField.getText();
            String password = passwordTextField.getText();

            if(name.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty() || username.trim().isEmpty() || password.trim().isEmpty()){
                confirm.setText("All fields are required. Please fill them out.");
                return;


            }

            connection1 = DBconnection.connectDb();
            String sql1 = "UPDATE manager set name=?, username=?, email=? ,phone=?, password=?";
            try{
                prepare1=connection1.prepareStatement(sql1);
                prepare1.setString(1, name);
                prepare1.setString(2, username);
                prepare1.setString(3, email);
                prepare1.setString(4, phone);
                prepare1.setString(5, password);
                prepare1.executeUpdate();
                SaveButton.setDisable(true);
                NameTextField.setEditable(false);
                EmailTextField.setEditable(false);
                PhoneTextField.setEditable(false);
                usernameTextField.setEditable(false);
                passwordTextField.setEditable(false);
                HomeButton.setVisible(true);
                confirm.setText("Successfully Saved.");
                EditButton.setDisable(false);




            }
            catch (SQLException e) {
                throw new RuntimeException(e);
            }


        }
    }
    public void SetAdminProfile() throws  SQLException {
        String sql="SELECT * FROM manager";
        connection = DBconnection.connectDb();
        prepare = connection.prepareStatement(sql);
        resultSet = prepare.executeQuery();
        if(resultSet.next()){
            NameTextField.setText(resultSet.getString("name"));
            EmailTextField.setText(resultSet.getString("email"));
            PhoneTextField.setText(resultSet.getString("phone"));
            usernameTextField.setText(resultSet.getString("username"));
            passwordTextField.setText(resultSet.getString("password"));
        }



    }


}
