package com.example.demo1;

import entities.DBconnection;
import entities.Employee;
import entities.Project;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Predicate;

import javafx.scene.text.Text;

public class ProjectController implements Initializable {
    @FXML
    private Label projectNameField;
    @FXML
    private Label projectStartDateField;
    @FXML
    private Label projectEndDateField;
    @FXML
    private Label projectOwnerField;
    @FXML
    private Label projectIdField;
    @FXML
    private TextField ProjectSearchField;
    @FXML
    private TableColumn<Project, Integer> projectId;
    @FXML
    private TableColumn<Project, String> projectName;
    @FXML
    private TableColumn<Project, LocalDate> projectStartDate;
    @FXML
    private TableColumn<Project, LocalDate> projectEndDate;
    @FXML
    private TableColumn<Project, String> projectOwner;
    @FXML
    public TableView<Project> projectTable;
    @FXML
    private Button addBtn;
    @FXML
    private Button deleteBtn;
    @FXML
    private Button updateBtn;
    @FXML
    private Button HomeBtn;
    @FXML
    private Button ProfileBtn;
    @FXML
    private Button EmployeesBtn;
    @FXML
    private Button projectsBtn;
    @FXML
    private Button TasksBtn;



    private Connection connection;
    private PreparedStatement prepare;
    private ResultSet resultSet;

    Stage stage;
    Project selectedproject;




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<Project> list = (ObservableList<Project>) getAllProjects();
        projectId.setCellValueFactory(new PropertyValueFactory<>("id"));
        projectName.setCellValueFactory(new PropertyValueFactory<>("name"));
        projectStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        projectEndDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        projectOwner.setCellValueFactory(new PropertyValueFactory<>("projectOwner"));
        projectsBtn.setDisable(true);

        projectTable.setItems(list);




    }





    public void selectedProject() {
        selectedproject = projectTable.getSelectionModel().getSelectedItem();
        String query = "SELECT * FROM project WHERE id = ?";
        try {
            connection = DBconnection.connectDb();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, selectedproject.getId());
            ResultSet resultSet = preparedStatement.executeQuery();


            if (resultSet.next()) {
                projectIdField.setText(String.valueOf(resultSet.getInt("id")));
                projectNameField.setText(resultSet.getString("project_name"));
                projectStartDateField.setText(resultSet.getString("start_date"));
                projectEndDateField.setText(resultSet.getString("end_date"));
                projectOwnerField.setText(resultSet.getString("projectOwner"));

            } else {
                System.out.println("No project found with the given ID.");
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving employee data: " + e.getMessage());
            e.printStackTrace();
        }
    }







    public void ReturnHome(javafx.event.ActionEvent actionEvent) {
        if (actionEvent.getSource() == HomeBtn) {
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("test.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            stage = (Stage) HomeBtn.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();




        }

    }
    public void Profile(javafx.event.ActionEvent actionEvent) throws SQLException {
        if (actionEvent.getSource() == ProfileBtn) {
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
            stage = (Stage) ProfileBtn.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();




        }

    }
    public void Employees(javafx.event.ActionEvent actionEvent) {
        if (actionEvent.getSource() == EmployeesBtn) {
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("employees.fxml"));

            try {
                Loader.load();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Parent p = Loader.getRoot();
            stage = (Stage) EmployeesBtn.getScene().getWindow();
            Scene scene = new Scene(p);
            stage.setScene(scene);
            stage.show();




        }

    }






    public void updateproject(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("updateProject.fxml"));
            Parent root = loader.load();
            // Obtenir le contrôleur de la nouvelle interface
            UpdateProjectController updateController = loader.getController();
            // Passer les données à la nouvelle interface
            updateController.setProject(selectedproject);
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Update Employee");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }








    public List<Project>getAllProjects(){
        ObservableList<Project> list = FXCollections.observableArrayList();
        connection = DBconnection.connectDb();
        String sql = "select * from project";
        try{
            prepare = connection.prepareStatement(sql);
            resultSet = prepare.executeQuery();
            while(resultSet.next()){
                Project project= new Project(
                        resultSet.getInt("id"),
                        resultSet.getString("project_name"),
                        resultSet.getDate("start_date").toLocalDate(),
                        resultSet.getDate("end_date").toLocalDate(),
                        resultSet.getString("ProjectOwner"));

                list.add(project);
            }


        }catch (SQLException e){
            e.printStackTrace();
        }

        return list;




    }

   public void deleteProject() {

       connection = DBconnection.connectDb();
       String sql = "DELETE FROM project WHERE id = ?";

       try {
           int projectid = projectTable.getSelectionModel().selectedItemProperty().get().getId();

           Alert alert;

           alert = new Alert(Alert.AlertType.CONFIRMATION);
           alert.setTitle("Cofirmation Message");
           alert.setHeaderText(null);
           alert.setContentText("Are you sure you want to delete Project with ID: " + projectid + "?");
           Optional<ButtonType> option = alert.showAndWait();

           if (option.get().equals(ButtonType.OK)) {
               prepare = connection.prepareStatement(sql);
               prepare.setInt(1, projectid);
               prepare.executeUpdate();
               alert = new Alert(Alert.AlertType.INFORMATION);
               alert.setTitle("Information Message");
               alert.setHeaderText(null);
               alert.setContentText("Successfully Deleted!");
               alert.showAndWait();

               getAllProjects();
           }
       } catch (Exception e) {
           e.getMessage();
       }

   }
    private List<Project> filter(Predicate<Project> p) {
        List<Project> projects =  getAllProjects();
        List<Project> list = new ArrayList<>();
        for (Project pr : projects) {
            if (p.test(pr)) {
                list.add(pr);
            }
        }
        return list;
    }

    public void searchProject() {
        String searchKey = ProjectSearchField.getText().toLowerCase();
        List<Project> filteredList = filter(x ->
                x.getName().toLowerCase().contains(searchKey) ||
                        x.getProjectOwner().toLowerCase().contains(searchKey) ||
                        x.getStartDate().toString().contains(searchKey)||
                        x.getEndDate().toString().toLowerCase().contains(searchKey)
        );

        ObservableList<Project> observableFilteredList = FXCollections.observableArrayList(filteredList);


        projectTable.setItems(observableFilteredList);
    }

    public void add(javafx.event.ActionEvent actionEvent){
       try{
            Parent root = FXMLLoader.load(getClass().getResource("addProject.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Add Project");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(javafx.event.ActionEvent actionEvent){
        try{
            Parent root = FXMLLoader.load(getClass().getResource("updateProject.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Update Project");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    void Tasks() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Tasks.fxml"));
            Parent root = loader.load();
            System.out.println(selectedproject);
            TaskController taskController = loader.getController();
            taskController.setProject(selectedproject);
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Tasks");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }



    }

}
