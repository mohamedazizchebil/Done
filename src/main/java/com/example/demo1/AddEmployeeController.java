package com.example.demo1;
import entities.DBconnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.controlsfx.control.Notifications;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Optional;
import java.util.ResourceBundle;

public class AddEmployeeController implements Initializable {

    @FXML
    private TextField add_employee_email;

    @FXML
    private TextField add_employee_firstName;

    @FXML
    private ComboBox<String> add_employee_gender;

    @FXML
    private TextField add_employee_id;

    @FXML
    private ImageView add_employee_imageView;

    @FXML
    private TextField add_employee_lastName;

    @FXML
    private TextField add_employee_password;

    @FXML
    private TextField add_employee_phoneNum;

    @FXML
    private ComboBox<String> add_employee_position;

    @FXML
    private TextField add_employee_salary;

    @FXML
    private TextField add_employee_username;

    @FXML
    private Button employee_deleteBtn;

    @FXML
    private Button employee_importBtn;

    @FXML
    private Button employee_updateBtn;

    @FXML
    private AnchorPane main_form;
    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;
    private Image image;
    private String selectedImagePath;




    public void addEmployeePositionList() {
        add_employee_position.getItems().addAll("Developer", "Designer", "Software Tester", "Software Architect", "Database Administrator (DBA)", "IT Consultant");
    }

    public void addEmployeeGenderList() {
        add_employee_gender.getItems().addAll("Male", "Female");
    }

    public void addEmployee(ActionEvent event) {
        String sql = "INSERT INTO employee (firstName, lastName, position, phoneNum, email, image,gender,salary,username,password) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        connect = DBconnection.connectDb();
        try {
            Alert alert;

            // Vérification des champs vides
            if (add_employee_firstName.getText().isEmpty() ||
                    add_employee_lastName.getText().isEmpty() ||
                    add_employee_phoneNum.getText().isEmpty() ||
                    add_employee_email.getText().isEmpty() ||
                    add_employee_position.getSelectionModel().getSelectedItem() == null ||
                    add_employee_gender.getSelectionModel().getSelectedItem()==null)
            {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all the fields");
                alert.showAndWait();
                return;
            }

            // Préparation de la requête
            prepare = connect.prepareStatement(sql);
            prepare.setString(1, add_employee_firstName.getText());
            prepare.setString(2, add_employee_lastName.getText());
            prepare.setString(3, add_employee_position.getSelectionModel().getSelectedItem());
            prepare.setString(4, add_employee_phoneNum.getText());
            prepare.setString(5, add_employee_email.getText());
            prepare.setString(7, add_employee_gender.getSelectionModel().getSelectedItem());
            prepare.setString(8,  add_employee_salary.getText());
            prepare.setString(9, add_employee_username.getText());
            prepare.setString(10, add_employee_password.getText());

            // Gestion de l'image


            String imagePath = (selectedImagePath != null && !selectedImagePath.isEmpty())
                    ? selectedImagePath // Utiliser le chemin de l'image choisie
                    : "C:\\Users\\21693\\Downloads\\avatar2.png"; // Image par défaut
            prepare.setString(6, imagePath);


            // Exécution de la requête
            prepare.executeUpdate();

            // Message de succès
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information Message");
            alert.setHeaderText(null);
            alert.setContentText("Employee added successfully!");
            alert.showAndWait();
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.close();



        } catch (Exception e) {
            e.printStackTrace();
            // Message d'erreur si une exception se produit
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Failed to add employee. Please try again.");
            alert.showAndWait();
        }
    }

    public void employeeInsertImage() {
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
                selectedImagePath=file.getAbsolutePath();

                add_employee_imageView.setImage(image);

            } catch (Exception e) {
                // Gérer les exceptions au cas où le fichier n'est pas une image valide
                System.out.println("Erreur lors de l'ouverture de l'image: " + e.getMessage());
            }
        }
    }

    @FXML
    void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addEmployeePositionList();
        addEmployeeGenderList();
    }
}



