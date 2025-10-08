package com.example.demo1;

import entities.DBconnection;
import entities.Employee;
import entities.Project;
import entities.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.Optional;
import java.util.ResourceBundle;

public class DeveloperTasksController implements Initializable {

    @FXML
    private Button homeBtn;
    @FXML
    private Button tasksBtn;
    @FXML
    private Button ProfileBtn;
    @FXML
    private Label projectName;
    @FXML
    private Button EditBtn;
    @FXML
    private Button SaveBtn;
    @FXML
    private TextArea TaskName;
    @FXML
    private TextField TaskEstimation;
    @FXML
    private TextField TaskPriority;
    @FXML
    private ComboBox<String> TaskStatus;

    @FXML
    private Label TaskId;
    @FXML
    private Label IdEmployee;
    @FXML
    private TableView<Task> TasksTable;
    @FXML
    private TableColumn<Task, String> TaskNameColumn;
    @FXML
    private TableColumn<Task, Integer> TaskEstimationColumn;
    @FXML
    private TableColumn<Task, String> TaskPriorityColumn;
    @FXML
    private TableColumn<Task, String> TaskStatusColumn;

    @FXML
    private TableColumn<Task,Integer> TaskIdColumn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        showTaskList();
        addtaskStatus();
        TaskName.setEditable(false);
        TaskEstimation.setEditable(false);
        TaskPriority.setEditable(false);
        TaskStatus.setDisable(true);
        SaveBtn.setDisable(true);
        TaskId.setVisible(false);
        tasksBtn.setDisable(true);
        IdEmployee.setVisible(false);

    }





        // Database Connection
        private Connection connect;
        private PreparedStatement prepare;
        private Statement statement;
        private ResultSet result;
        private int id;
        private ObservableList<Task> list = FXCollections.observableArrayList();
        private String taskname;
        private String taskstatus;
        private String taskpriority;
        private int taskestimation;
        private int taskassignee;
        private int idtask;




        @FXML
        void selectTask(MouseEvent event) {
        Task selectedTask = TasksTable.getSelectionModel().getSelectedItem();
        TaskName.setText(selectedTask.getName());
        TaskStatus.setValue(selectedTask.getStatus());
        TaskPriority.setText(selectedTask.getPriority());
        TaskEstimation.setText(selectedTask.getEstimation().toString());
        TaskId.setText(String.valueOf(selectedTask.getId_task()));
    }
    public void setEmployeeId(int idemployee){
       id=idemployee;
    }






    public void update(javafx.event.ActionEvent actionEvent) {
        try {
            if(actionEvent.getSource()==EditBtn){
                TaskStatus.setDisable(false);
                SaveBtn.setDisable(false);


            }
        } catch (Exception e) {
            e.printStackTrace();
        }}
    public void Save(javafx.event.ActionEvent actionEvent){

            if(actionEvent.getSource()==SaveBtn){
                try{
                    String sql ="UPDATE tasks SET status=? WHERE id=?";
                    PreparedStatement preparedStatement = connect.prepareStatement(sql);
                    preparedStatement.setString(1,TaskStatus.getValue());
                    preparedStatement.setInt(2, Integer.parseInt(TaskId.getText()));

                    Alert alert;
                    alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Cofirmation Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Are sure to update this task?");

                    Optional<ButtonType> option = alert.showAndWait();
                    if (option.get().equals(ButtonType.OK)) {
                        preparedStatement.executeUpdate();
                        alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Information Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Successfully Updated!");
                        alert.showAndWait();

                    }

                }catch (SQLException e) {
                    e.printStackTrace();


                }

            }

    }


    public void addtaskStatus() {
        TaskStatus.getItems().addAll("To do", "In progress", "Done");
    }








        public ObservableList<Task> setTask(int id) {
        try {
            IdEmployee.setText(String.valueOf(id));
            String sql = "SELECT * FROM tasks where assignee=?";
            connect = DBconnection.connectDb();
            PreparedStatement preparedStatement = connect.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet result = preparedStatement.executeQuery();
            while (result.next()) {
                Task task = new Task(
                        result.getInt("id"),
                        result.getString("TaskName"),
                        result.getString("status"),
                        result.getString("priority"),
                        result.getInt("estimation"),
                        result.getInt("assignee"),
                        result.getInt("id_project")
                );
                list.add(task);
                IdEmployee.setText(String.valueOf(id));


            }



        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


        public void showTaskList() {
        TaskIdColumn.setCellValueFactory(new PropertyValueFactory<>("id_task"));
        TaskNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        TaskStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        TaskPriorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));
        TaskEstimationColumn.setCellValueFactory(new PropertyValueFactory<>("estimation"));

        TaskNameColumn.setCellFactory(column -> new TableCell<Task, String>() {
            private final Text text = new Text();
            {
                text.wrappingWidthProperty().bind(column.widthProperty());
                setGraphic(text);
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    text.setText(null);
                } else {
                    text.setText(item);
                }
            }
        });

        TasksTable.setItems(list);
    }

    public void ReturnHome(javafx.event.ActionEvent actionEvent) throws IOException {
        if(actionEvent.getSource() == homeBtn){
            FXMLLoader Loader = new FXMLLoader();

            Loader.setLocation(getClass().getResource("Employee.fxml"));


            Parent root = Loader.load();
            DeveloperController developerController = Loader.getController();
            developerController.setEmployeeId(Integer.parseInt(IdEmployee.getText()));
            developerController.getEmployee(Integer.parseInt(IdEmployee.getText()));
            homeBtn.getScene().getWindow().hide();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();




        }
    }
    public void editProfile(javafx.event.ActionEvent actionEvent) throws IOException {
        if (actionEvent.getSource() == ProfileBtn) {
            FXMLLoader Loader = new FXMLLoader();
            int id = Integer.parseInt(IdEmployee.getText());
            Loader.setLocation(getClass().getResource("editProfileDeveloper.fxml"));
            Parent root = Loader.load();
            DeveloperProfileController developer = Loader.getController();
            developer.SetDeveloperProfile(id);
            ProfileBtn.getScene().getWindow().hide();
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        }
    }



    }