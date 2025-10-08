package com.example.demo1;

import entities.DBconnection;
import entities.Employee;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.sql.*;
import java.util.Optional;
import java.util.ResourceBundle;

public class UpdateEmployeeController implements Initializable {

    @FXML
    private Button employee_cancelBtn;

    @FXML
    private Button employee_importBtn;

    @FXML
    private Button employee_save_update_Btn;

    @FXML
    private AnchorPane main_form;

    @FXML
    private TextField update_employee_email;

    @FXML
    private TextField update_employee_firstName;

    @FXML
    private ComboBox<String> update_employee_gender;

    @FXML
    private TextField update_employee_id;

    @FXML
    private ImageView update_employee_imageView;

    @FXML
    private TextField update_employee_lastName;

    @FXML
    private TextField update_employee_password;

    @FXML
    private TextField update_employee_phoneNum;

    @FXML
    private ComboBox<String> update_employee_position;

    @FXML
    private TextField update_employee_salary;

    @FXML
    private TextField update_employee_username;

    private Connection connect;
    private PreparedStatement prepare;
    private Image image;
    private String selectedImagePath;



    @FXML
    void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    void employeeInsertImage(ActionEvent event) {
        // Créer un FileChooser pour ouvrir un fichier
        FileChooser open = new FileChooser();

        // Définir des extensions possibles pour le fichier (par exemple, images)
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif");
        open.getExtensionFilters().add(extFilter);

        // Ouvrir la boîte de dialogue pour sélectionner un fichier
        File file = open.showOpenDialog(main_form.getScene().getWindow());

        if (file != null) {
            try {
                // Charger l'image sélectionnée et redimensionner selon les dimensions spécifiées
                Image image = new Image(file.toURI().toString(), 101, 127, true, true);
                selectedImagePath = file.getAbsolutePath();

                update_employee_imageView.setImage(image);

            } catch (Exception e) {
                // Gérer les exceptions au cas où le fichier n'est pas une image valide
                System.out.println("Erreur lors de l'ouverture de l'image: " + e.getMessage());
            }
        }

    }
    public void setEmployeeData(Employee employee) {
        String query = "SELECT * FROM employee WHERE employee_id = ?";

        try (Connection conn = DBconnection.connectDb();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setInt(1, employee.getEmployeeId());

            // Exécuter la requête
            ResultSet resultSet = preparedStatement.executeQuery();

            // Si un employé est trouvé, remplir les champs
            if (resultSet.next()) {
                update_employee_id.setText(String.valueOf(resultSet.getInt("employee_id")));
                update_employee_firstName.setText(resultSet.getString("firstName"));
                update_employee_lastName.setText(resultSet.getString("lastName"));
                update_employee_position.getSelectionModel().select(employee.getPosition());
                update_employee_phoneNum.setText(resultSet.getString("phoneNum"));
                update_employee_email.setText(resultSet.getString("email"));
                update_employee_gender.getSelectionModel().select(employee.getPosition()!= null ? resultSet.getString("gender") : "N/A");
                update_employee_salary.setText(String.valueOf(resultSet.getDouble("salary")));
                update_employee_username.setText(resultSet.getString("username") != null ? resultSet.getString("username") : "N/A");
                update_employee_password.setText(resultSet.getString("password") != null ? resultSet.getString("password") : "N/A");

                // Gestion de l'image
                String imagePath = resultSet.getString("image");
                if (imagePath == null || imagePath.isEmpty()) {
                    image = new Image("file:C:\\Users\\21693\\Downloads\\avatar3.png", 101, 127, false, true);
                } else {
                    image = new Image("file:" + imagePath, 101, 127, false, true);
                }
                update_employee_imageView.setImage(image);
            } else {
                System.out.println("No employee found with the given ID.");
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving employee data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    @FXML
    void saveUpdate(ActionEvent event) {
        String sql = "UPDATE employee SET firstName = ?, lastName = ?, position = ?, phoneNum = ?, email = ?, gender = ?,salary = ?,username = ?,password= ?,image = ? WHERE employee_id = ?";


        connect = DBconnection.connectDb();


        try {
            // Validation des champs
            if (
                    update_employee_firstName.getText().isEmpty() ||
                    update_employee_lastName.getText().isEmpty() ||
                    update_employee_username.getText().isEmpty() ||
                    update_employee_password.getText().isEmpty() ||
                    update_employee_salary.getText().isEmpty() ||
                    update_employee_position.getSelectionModel().getSelectedItem() == null ||
                    update_employee_gender.getSelectionModel().getSelectedItem() == null ||
                    update_employee_phoneNum.getText().isEmpty() ||
                    update_employee_email.getText().isEmpty()) {


                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields.");
                alert.showAndWait();
                return;
            }


            // Préparation de la requête SQL
            prepare = connect.prepareStatement(sql);
            prepare.setString(1, update_employee_firstName.getText());
            prepare.setString(2, update_employee_lastName.getText());
            prepare.setString(3, update_employee_position.getSelectionModel().getSelectedItem());
            prepare.setString(4, update_employee_phoneNum.getText());
            prepare.setString(5, update_employee_email.getText());
            prepare.setString(6, update_employee_gender.getSelectionModel().getSelectedItem());
            prepare.setString(7, update_employee_salary.getText());
            prepare.setString(8, update_employee_username.getText());
            prepare.setString(9, update_employee_password.getText());
            String imagePath = (selectedImagePath != null && !selectedImagePath.isEmpty())
                    ? selectedImagePath // Utiliser le chemin de l'image choisie
                    : "C:\\Users\\21693\\Downloads\\avatar3.png"; // Image par défaut
            prepare.setString(10, imagePath);
            prepare.setInt(11, Integer.parseInt(update_employee_id.getText())); // Utilisation de l'objet récupéré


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
                errorAlert.setContentText("Failed to update employee.");
                errorAlert.showAndWait();
            }



        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void addEmployeePositionList() {
        update_employee_position.getItems().addAll("Developer", "Designer", "Software Tester", "Software Architect", "Database Administrator (DBA)", "IT Consultant");
    }

    public void addEmployeeGenderList() {
        update_employee_gender.getItems().addAll("Male", "Female");
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addEmployeePositionList();
        addEmployeeGenderList();

    }
}

