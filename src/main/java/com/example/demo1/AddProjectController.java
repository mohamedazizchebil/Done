package com.example.demo1;

import entities.DBconnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.controlsfx.control.Notifications;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;

public class AddProjectController implements Initializable {
    @FXML
    private TextField ProjectNameField;
    @FXML
    private DatePicker StartDateProject;
    @FXML
    private DatePicker EndDateProject;
    @FXML
    private TextField ProjectOwnerField;
    Connection connect;
    PreparedStatement prepare;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


    }


    @FXML
    void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    public void addProject(javafx.event.ActionEvent event) {
        connect = DBconnection.connectDb();
        String sql = "INSERT INTO project (project_name, start_date, end_date, projectOwner) VALUES (?,?,?,?)";


        try {
            if(ProjectNameField.getText().isEmpty()||StartDateProject.getValue()==null||EndDateProject.getValue()==null||ProjectOwnerField.getText()==null){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();

            }
            else if(StartDateProject.getValue().equals(EndDateProject.getValue())||StartDateProject.getValue().isAfter(EndDateProject.getValue())){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("The start date must be before the end date");
                alert.showAndWait();

            }
            else{
                prepare= connect.prepareStatement(sql);
                prepare.setString(1,ProjectNameField.getText());
                prepare.setString(2,StartDateProject.getValue().toString());
                prepare.setString(3,EndDateProject.getValue().toString());
                prepare.setString(4,ProjectOwnerField.getText());
                prepare.executeUpdate();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Project added successfully!");
                alert.showAndWait();
                Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
                stage.close();


            }





        }catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Failed to add project. Please try again.");
            alert.showAndWait();
        }

    }
    }

