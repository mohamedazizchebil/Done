package com.example.demo1;
import entities.DBconnection;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.util.Optional;
import java.util.ResourceBundle;

public class TaskController implements Initializable {

    // FXML Fields
    @FXML private AnchorPane addEmployee_form;

    @FXML private AnchorPane main_form;

    @FXML private Label projectName;

    @FXML private Button AddBtn;
    @FXML private Button UpdateBtn;
    @FXML private Button DeleteBtn;
    @FXML private Label username;
    @FXML private TableView<Task> TaskTable;
    @FXML private TableColumn<Task, Integer> TaskIdCol;
    @FXML private TableColumn<Task, String> TaskNameCol;
    @FXML private TableColumn<Task, String> TaskStatusCol;
    @FXML private TableColumn<Task, String> TaskPriorityCol;
    @FXML private TableColumn<Task, Integer> TaskAssigneeCol;
    @FXML private TableColumn<Task, Integer> TaskEstimationCol;
    @FXML private TextArea TaskName;
    @FXML private TextField TaskPriority;
    @FXML private TextField TaskStatus;
    @FXML private TextField TaskEstimation;
    @FXML private TextField TaskAssignee;
    @FXML private Label idLabel;
    @FXML private Label taskid;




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
        Task selectedTask = TaskTable.getSelectionModel().getSelectedItem();
        TaskName.setText(selectedTask.getName());
        TaskStatus.setText(selectedTask.getStatus());
        TaskPriority.setText(selectedTask.getPriority());
        TaskEstimation.setText(String.valueOf(selectedTask.getEstimation()));
        TaskAssignee.setText(String.valueOf(selectedTask.getAssignee()));
        taskid.setText(String.valueOf(selectedTask.getId_task()));
    }

    @FXML
    void deleteTask(ActionEvent event) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        connect = DBconnection.connectDb();

        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to DELETE this task?");
            Optional<ButtonType> option = alert.showAndWait();

            if (option.isPresent() && option.get().equals(ButtonType.OK)) {
                prepare = connect.prepareStatement(sql);
                prepare.setInt(1, TaskTable.getSelectionModel().getSelectedItem().getId_task());
                prepare.executeUpdate();

                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Successfully Deleted!");
                alert.showAndWait();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Initialization
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        showTaskList();
        TaskName.setEditable(false);
        TaskEstimation.setEditable(false);
        TaskStatus.setEditable(false);
        TaskAssignee.setEditable(false);
        TaskPriority.setEditable(false);
        idLabel.setVisible(false);
        taskid.setVisible(false);




    }




    public void add(javafx.event.ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addTask.fxml"));
            Parent root = loader.load();
            AddTaskController addTaskController = loader.getController();
            addTaskController.setidLabel(Integer.parseInt(idLabel.getText()));
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("Add Task");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(javafx.event.ActionEvent actionEvent) {
        try {
            taskname = TaskName.getText();
            taskstatus = TaskStatus.getText();
            taskpriority = TaskPriority.getText();
            taskestimation = Integer.parseInt(TaskEstimation.getText());
            taskassignee = Integer.parseInt(TaskAssignee.getText());
            idtask = Integer.parseInt(taskid.getText());
            FXMLLoader loader = new FXMLLoader(getClass().getResource("updateTask.fxml"));
            Parent root = loader.load();
            UpdateTaskController updatetaskcontroller = loader.getController();
            updatetaskcontroller.setTask(taskname,taskstatus,taskpriority,taskestimation,taskassignee,idtask);
            updatetaskcontroller.setidLabel(Integer.parseInt(idLabel.getText()));
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.setTitle("update Task");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }








    public  ObservableList<Task> setProject(Project selectedProject) {
        projectName.setText(selectedProject.getName());
        id=selectedProject.getId();
        try {
            String sql = "SELECT * FROM tasks where id_project=?";
            connect = DBconnection.connectDb();
            PreparedStatement preparedStatement = connect.prepareStatement(sql);
            preparedStatement.setInt(1, selectedProject.getId());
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

            }
            idLabel.setText(String.valueOf(id));


        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void showTaskList() {

        TaskIdCol.setCellValueFactory(new PropertyValueFactory<>("id_task"));
        TaskNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        TaskStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        TaskPriorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        TaskEstimationCol.setCellValueFactory(new PropertyValueFactory<>("estimation"));
        TaskAssigneeCol.setCellValueFactory(new PropertyValueFactory<>("assignee"));

        TaskNameCol.setCellFactory(column -> new TableCell<Task, String>() {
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

        TaskTable.setItems(list);
    }
}
