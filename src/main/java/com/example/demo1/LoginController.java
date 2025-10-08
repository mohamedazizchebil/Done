package com.example.demo1;
import entities.DBconnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.*;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class  LoginController implements Initializable {
    public RadioButton EmployeeToggle;
    public Button loginButton;
    Stage stage;
    Parent root;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private RadioButton adminToggle;
    @FXML
    private Label isConnected;

    private String userRole;
    private int employeeId;
    private String employeeUserName;

    //database Tools
    private Connection connect ;
    private PreparedStatement prepare ;
    private ResultSet result;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public int getEmployeeId(){
        return employeeId;
    }
    public String getEmployeeName(){
        return employeeUserName;
    }



    public void adminToggleOnAction(javafx.event.ActionEvent actionEvent) {
        if(adminToggle.isSelected()){
            EmployeeToggle.setSelected(false);
            userRole = "ADMIN_AUTH";
        }
    }

    public void employeeToggleOnAction(javafx.event.ActionEvent actionEvent) {
        if(EmployeeToggle.isSelected()){
            adminToggle.setSelected(false);
            userRole = "DEVELOPER_AUTH";
        }

    }

    @FXML
    public void Login(javafx.event.ActionEvent actionEvent) throws IOException {

        if (!EmployeeToggle.isSelected() && !adminToggle.isSelected()) {
            isConnected.setText("Are you Project Manager or Developer ?");
            return;
        }

        if(userRole.equals("ADMIN_AUTH")) {
            String sql = "SELECT * FROM manager WHERE username = ? and password = ?";

            connect = DBconnection.connectDb();

            try {
                prepare = connect.prepareStatement(sql);
                prepare.setString(1, username.getText());
                prepare.setString(2, password.getText());
                result = prepare.executeQuery();
                if (username.getText().isEmpty() || password.getText().isEmpty()) {

                    isConnected.setText("Please enter your username and password");
                } else {
                    if (result.next()) {

                        isConnected.setText("Successfully logged in");

                        loginButton.getScene().getWindow().hide();
                        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("test.fxml")));
                        Stage stage = new Stage();
                        Scene scene = new Scene(root);
                        stage.setScene(scene);
                        stage.show();


                    } else {
                        isConnected.setText("Wrong username or password");

                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
            else{
                String sql = "SELECT * FROM employee WHERE username = ? and password = ?";

                connect = DBconnection.connectDb();
                FXMLLoader Loader = new FXMLLoader();

                try{
                    prepare= connect.prepareStatement(sql);
                    prepare.setString(1,username.getText());
                    prepare.setString(2,password.getText());
                    result = prepare.executeQuery();
                    if(username.getText().isEmpty() || password.getText().isEmpty()){

                        isConnected.setText("Please enter your username and password");
                    }else {
                        if(result.next()){

                            isConnected.setText("Successfully logged in");
                            employeeId = result.getInt("employee_id");
                            employeeUserName=result.getString("username");
                            Loader.setLocation(getClass().getResource("Employee.fxml"));
                            Parent root = Loader.load();
                            DeveloperController developerController = Loader.getController();
                            developerController.setEmployeeId(employeeId);
                            developerController.getEmployee(employeeId);
                            loginButton.getScene().getWindow().hide();
                            Stage stage = new Stage();
                            Scene scene = new Scene(root);
                            stage.setScene(scene);
                            stage.show();


                        }else{
                            isConnected.setText("Wrong username or password");

                        }
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }

        }








    }

