package com.example.demo1;
import entities.Employee;
import entities.DBconnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import javafx.scene.image.Image;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.function.Predicate;

public class EmployeeController implements Initializable {


    @FXML
    private Button home_btn;

    @FXML
    private Button profil_btn;

    @FXML
    private Button project_btn;


    @FXML
    private Button Employee_btn;


    @FXML
    private AnchorPane main_form;

    @FXML
    private AnchorPane addEmployee_form;

    @FXML
    private TextField employee_search;

    @FXML
    public TableView<Employee> EmployeeTable;

    @FXML
    private TableColumn<Employee,Integer> employeeColId;

    @FXML
    private TableColumn<Employee, String> employeeColFirstName;

    @FXML
    private TableColumn<Employee, String> employeeColLastName;

    @FXML
    private TableColumn<Employee, String> employeeColPhoneNum;

    @FXML
    private TableColumn<Employee, String> employeeColPosition;

    @FXML
    private TableColumn<Employee, String> employeeColEmail;

    @FXML
    private TableColumn<Employee, String> employee_col_action;

    @FXML
    private Label employee_email;

    @FXML
    private Label employee_firstName;

    @FXML
    private Label employee_id;

    @FXML
    private Label employee_lastName;

    @FXML
    private Label employee_phoneNum;

    @FXML
    private Label employee_position;

    @FXML
    private Label employee_gender;

    @FXML
    private Label employee_salary;

    @FXML
    private Label employee_username;

    @FXML
    private Label employee_password;

    @FXML
    private Button AddBtn;
    @FXML
    private Button UpdateBtn;
    @FXML
    private Button DeleteBtn;

    @FXML
    private Circle employee_imageView;

    @FXML
    private Button PrintBtn;
    @FXML
    private Button RefreshBtn;

    @FXML
    private TableColumn<Employee, ImageView> employee_col_image;


    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;
    private Image image;
    Employee selectedEmployee;




    public List<Employee> getEmployeeList() {
        ObservableList<Employee> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM employee";
        connect = DBconnection.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                Employee employee = new Employee(
                        result.getInt("employee_id"),
                        result.getString("firstName"),
                        result.getString("lastName"),
                        result.getString("position"),
                        result.getString("phoneNum"),
                        result.getString("email"),
                        result.getString("image"));

                list.add(employee);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addEmployee(javafx.event.ActionEvent actionEvent) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("addEmployee.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Add Employee");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showEmployeeList() {
        ObservableList<Employee> list = FXCollections.observableArrayList(getEmployeeList());
        employeeColId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        employeeColFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        employeeColLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        employeeColPosition.setCellValueFactory(new PropertyValueFactory<>("position"));
        employeeColPhoneNum.setCellValueFactory(new PropertyValueFactory<>("phoneNum"));
        employeeColEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        EmployeeTable.setItems(list);
    }

    public void selectEmployee() {
        selectedEmployee = EmployeeTable.getSelectionModel().getSelectedItem();

        // Requête SQL pour récupérer les détails de l'employé
        String query = "SELECT * FROM employee WHERE employee_id = ?";
        try {
             Connection conn = DBconnection.connectDb();
             PreparedStatement preparedStatement = conn.prepareStatement(query);
            preparedStatement.setInt(1, selectedEmployee.getEmployeeId());
            // Exécuter la requête
            ResultSet resultSet = preparedStatement.executeQuery();

            // Si un employé est trouvé, remplir les champs
            if (resultSet.next()) {
                employee_id.setText(String.valueOf(resultSet.getInt("employee_id")));
                employee_firstName.setText(resultSet.getString("firstName"));
                employee_lastName.setText(resultSet.getString("lastName"));
                employee_position.setText(resultSet.getString("position"));
                employee_phoneNum.setText(resultSet.getString("phoneNum"));
                employee_email.setText(resultSet.getString("email"));
                employee_gender.setText(resultSet.getString("gender") != null ? resultSet.getString("gender") : "N/A");
                employee_salary.setText(String.valueOf(resultSet.getDouble("salary")));
                employee_username.setText(resultSet.getString("username") != null ? resultSet.getString("username") : "N/A");
                employee_password.setText(resultSet.getString("password") != null ? resultSet.getString("password") : "N/A");

                // Gestion de l'image
                String imagePath = resultSet.getString("image");
                if (imagePath == null || imagePath.isEmpty()) {
                    Image image = new Image("file:C:\\Users\\21693\\Downloads\\avatar3.png", 101, 127, false, true);
                } else {
                    image = new Image("file:" + imagePath, 101, 127, false, true);
                }
                employee_imageView.setFill(new ImagePattern(image));
            } else {
                System.out.println("No employee found with the given ID.");
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving employee data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void deleteEmployee() {
        try{
        connect = DBconnection.connectDb();
        int employeeId = EmployeeTable.getSelectionModel().getSelectedItem().getEmployeeId();
        if (hasAssignedTasks(employeeId)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Cannot delete employee; tasks are still assigned.");
            alert.showAndWait();
        }
        else {
            String sql = "DELETE FROM employee WHERE employee_id = ?";

            PreparedStatement stmt = connect.prepareStatement(sql);
            stmt.setInt(1, employeeId);

            Alert alert;
            alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Cofirmation Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to DELETE Employee ID: " + employeeId + "?");
            Optional<ButtonType> option = alert.showAndWait();

            if (option.get().equals(ButtonType.OK)) {
                stmt.executeUpdate();
                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Successfully Deleted!");
                alert.showAndWait();

                showEmployeeList();
            }

        }

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

    private List<Employee> filter(Predicate<Employee> p) {
        List<Employee> employees =  getEmployeeList();
        List<Employee> l = new ArrayList<>();
        for (Employee e : employees) {
            if (p.test(e)) {
                l.add(e);
            }
        }
        return l;
    }

    public void searchEmployee() {
        String searchKey = employee_search.getText().toLowerCase();
        List<Employee> filteredList = filter(x ->
                x.getFirstName().toLowerCase().contains(searchKey) ||
                        x.getLastName().toLowerCase().contains(searchKey) ||
                        x.getEmail().toLowerCase().contains(searchKey)||
                        x.getPosition().toLowerCase().contains(searchKey)
        );

        ObservableList<Employee> observableFilteredList = FXCollections.observableArrayList(filteredList);


        EmployeeTable.setItems(observableFilteredList);
    }

    public void updateEmployee(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("updateEmployee.fxml"));
            Parent root = loader.load();
            // Obtenir le contrôleur de la nouvelle interface
            UpdateEmployeeController updateController = loader.getController();
            // Passer les données à la nouvelle interface
            updateController.setEmployeeData(selectedEmployee);
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Update Employee");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void gotoHome() {

        try {
            home_btn.getScene().getWindow().hide();
            Parent root = FXMLLoader.load(getClass().getResource("test.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Project Management system");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void projects(javafx.event.ActionEvent actionEvent) throws SQLException {
        if (actionEvent.getSource() == project_btn) {
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("projects.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            Stage stage = (Stage) project_btn.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();




        }


    }

    public void Profile(javafx.event.ActionEvent actionEvent) throws SQLException {
        if (actionEvent.getSource() == profil_btn) {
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
            Stage stage = (Stage) profil_btn.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();




        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        showEmployeeList();
        Employee_btn.setDisable(true);
    }
    public static <Employee> void exportTableViewToCSV(TableView<Employee> tableView, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Écrire les noms des colonnes
            for (TableColumn<Employee, ?> column : tableView.getColumns()) {
                writer.write(column.getText() + ",");
            }
            writer.newLine();

            // Écrire les données des lignes
            ObservableList<Employee> rows = tableView.getItems();
            for (Employee row : rows) {
                for (TableColumn<Employee, ?> column : tableView.getColumns()) {
                    // Récupérer la valeur de chaque cellule
                    String cellValue = column.getCellObservableValue(row).getValue().toString();
                    writer.write(cellValue + ",");
                }
                writer.newLine();
            }

            System.out.println("Exportation réussie vers " + filePath);
        } catch ( IOException e) {
            System.err.println("Erreur lors de l'exportation : " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void print(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exporter au format CSV");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers CSV", "*.csv"));

        Stage stage = (Stage) PrintBtn.getScene().getWindow();
        var file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            EmployeeController.exportTableViewToCSV(EmployeeTable, file.getAbsolutePath());
        }
    }
    public void refresh(){
        showEmployeeList();
    }
    public boolean hasAssignedTasks(int employeeId) {
        Connection connection = DBconnection.connectDb();
        String query = "SELECT COUNT(*) FROM tasks WHERE assignee = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }




}

