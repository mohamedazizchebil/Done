package com.example.demo1;

import entities.DBconnection;
import entities.Employee;
import entities.Project;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class UpdateProjectController implements Initializable {

    @FXML
    private TextField projectName;
    @FXML
    private TextField projectId;
    @FXML
    private DatePicker projectStartDate;
    @FXML
    private DatePicker projectEndDate;
    @FXML
    private TextField projectOwner;

    Connection connect;
    PreparedStatement prepare;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        projectId.setVisible(false);


    }

    @FXML
    void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    public void setProject(Project project) {
        try {


            String sql = "SELECT * FROM project WHERE id = ?";

                     connect = DBconnection.connectDb();
                     PreparedStatement preparedStatement = connect.prepareStatement(sql);
                     preparedStatement.setInt(1, project.getId());
                     ResultSet resultSet = preparedStatement.executeQuery();

                    // Si un employé est trouvé, remplir les champs
                    if (resultSet.next()) {
                        projectId.setText(String.valueOf(resultSet.getInt("id")));
                        projectName.setText(resultSet.getString("project_name"));
                        projectStartDate.setValue(LocalDate.parse(resultSet.getString("start_date")));
                        projectEndDate.setValue(LocalDate.parse(resultSet.getString("end_date")));
                        projectOwner.setText(resultSet.getString("projectOwner"));



                }

            } catch (SQLException e) {
            throw new RuntimeException(e);
        }}


        @FXML
    void saveUpdate(ActionEvent event) {
        String sql = "UPDATE project SET project_name = ?, start_date = ?, end_date = ?, projectOwner = ? WHERE id = ?";


        connect = DBconnection.connectDb();


        try {
            // Validation des champs
            if (projectName.getText().isEmpty() || projectStartDate.getValue()==null ||projectEndDate.getValue()==null|| projectOwner.getText().isEmpty()) {


                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields.");
                alert.showAndWait();
                return;
            }


            // Préparation de la requête SQL
            prepare = connect.prepareStatement(sql);
            prepare.setString(1, projectName.getText());
            prepare.setDate(2, Date.valueOf(projectStartDate.getValue()));
            prepare.setDate(3, Date.valueOf(projectStartDate.getValue()));
            prepare.setString(4, projectOwner.getText());
            prepare.setInt(5, Integer.parseInt(projectId.getText())); // Utilisation de l'objet récupéré


            // Exécution de la mise à jour
            int rowsUpdated = prepare.executeUpdate();
            if (rowsUpdated > 0) {
                Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
                infoAlert.setTitle("Information Message");
                infoAlert.setHeaderText(null);
                infoAlert.setContentText("Successfully Updated!");
                infoAlert.showAndWait();
                Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
                stage.close();




            } else {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Error Message");
                errorAlert.setHeaderText(null);
                errorAlert.setContentText("Failed to update project.");
                errorAlert.showAndWait();
            }



        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
