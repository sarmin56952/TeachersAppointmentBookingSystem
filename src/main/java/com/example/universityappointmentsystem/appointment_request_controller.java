package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;
import java.io.BufferedWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class appointment_request_controller implements Initializable {

    private static final String APPOINTMENTS_FILE = "appointments.txt";


    @FXML
    private StackPane rootPane;

    @FXML
    private ImageView backgroundImageView;


    @FXML
    private TextArea reasonTextArea;
    @FXML
    private Label studentNameLabel;
    @FXML
    private ComboBox<String>studentDepartment;
    @FXML
    private ComboBox<String> departmentComboBox;

    @FXML
    private ComboBox<String> teacherComboBox;

    @FXML
    private ComboBox<String> levelComboBox;

    @FXML
    private ComboBox<String> semesterComboBox;


    private String currentStudentName;


    public void setStudentName(String studentName) {
        this.currentStudentName = studentName;
        if (studentNameLabel != null && studentName != null && !studentName.isBlank()) {
            studentNameLabel.setText(studentName);
        }
    }





    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (backgroundImageView != null && rootPane != null) {
            backgroundImageView.fitWidthProperty().bind(rootPane.widthProperty());
            backgroundImageView.fitHeightProperty().bind(rootPane.heightProperty());
        }

        if(studentDepartment!=null){
            studentDepartment.getItems().addAll("Faculty of Agriculture","Computer Science and Engineering","Electrical and Electronic Engineering","Electronic and Communication Engineering ","DVM","Accounting","CIE");
        }
        if (departmentComboBox != null) {
            departmentComboBox.getItems().addAll("CSE", "EEE", "ECE", "CIE");
        }
        if (levelComboBox != null) {
            levelComboBox.getItems().addAll("Level 1", "Level 2", "Level 3", "Level 4");
        }
        if (semesterComboBox != null) {
            semesterComboBox.getItems().addAll("Semester I", "Semester II");
        }

        if (departmentComboBox != null && teacherComboBox != null) {
            departmentComboBox.setOnAction(event -> {
                String selectedDept = departmentComboBox.getValue();
                teacherComboBox.getItems().clear();
                if ("CSE".equals(selectedDept)) {
                    teacherComboBox.getItems().addAll(
                            "Adiba Mahjabin Nitu",
                            "Dr. Md. Abdulla Al Mamun",
                            "Dr.Md.Delowar Hossain",
                            "Dr.Asish Kumar Mandal",
                            "Dr.Md.Arshad Ali"
                    );
                } else if ("EEE".equals(selectedDept)) {
                    teacherComboBox.getItems().addAll(
                            "Dr.Md Zamil Sultan",
                            "Dr.Md. Faruk Kibria",
                            "Md. Mizanur Rahman",
                            "Md.Safiqul Islam",
                            "Md. Ferdous Wahid"
                    );
                } else if ("ECE".equals(selectedDept)) {
                    teacherComboBox.getItems().addAll(
                            "Dr. Md. Mahabub Hossain",
                            "Md. Mehedi Islam",
                            "Md. Dulal Haque",
                            "Sumonto Sarker",
                            "Dr. Nasrin Sultana"
                    );
                } else if ("CIE".equals(selectedDept)) {
                    teacherComboBox.getItems().addAll(
                            "Md Belal Hossain",
                            "Md. Rokunzzaman",
                            "Md. Ibrahim Mostazid",
                            "Md.Rashedul Haque",
                            "Nirmal Chandra Roy"
                    );
                }
            });
        }
    }



    @FXML
    private void handleBack(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Student_Portal1.fxml"));
            Parent root = fxmlLoader.load();

            Student_Portal_Controller controller = fxmlLoader.getController();
            controller.setStudentData(currentStudentName);

            Scene login = new Scene(root, 1260, 650);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(login);
            window.setTitle("Student Portal");
            window.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void sendRequest(ActionEvent event) {
        String dept = studentDepartment.getValue();


        String selectedTeacher = teacherComboBox.getValue();
        String level = levelComboBox.getValue();
        String semester = semesterComboBox.getValue();
        String reason=(reasonTextArea==null||reasonTextArea.getText()==null)?""
                :reasonTextArea.getText().replaceAll("[\\r\\n]+"," ").replace("|","/").trim();

        if (dept == null || selectedTeacher == null || level == null || semester == null) {
            showAlert(Alert.AlertType.WARNING, "Missing Information",
                    "Please select Department, Teacher, Level, and Semester first.");
            return;
        }

        String student = (currentStudentName == null || currentStudentName.isBlank())
                ? "Student"
                : currentStudentName.trim();

        String record = student + "|" + dept + "|" + selectedTeacher + "|" + level + "|" + semester +"|"+reason+ "|PENDING";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(APPOINTMENTS_FILE, true))) {
            bw.write(record);
            bw.newLine();

            showAlert(Alert.AlertType.INFORMATION, "Request Sent",
                    "Your consultation request to " + selectedTeacher + " has been sent successfully!");

            studentDepartment.setValue(null);
            departmentComboBox.setValue(null);
            teacherComboBox.getItems().clear();
            teacherComboBox.setValue(null);
            levelComboBox.setValue(null);
            semesterComboBox.setValue(null);
            if(reasonTextArea!=null)
            {
                reasonTextArea.clear();
            }
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Save Failed",
                    "Could not save your request. Please try again.");
        }
    }

    public void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        if (alertType == Alert.AlertType.INFORMATION) {
            Circle circle = new Circle(30, Color.web("#28a745"));
            Label checkMark = new Label("✓");
            checkMark.setTextFill(Color.WHITE);
            checkMark.setFont(Font.font("System", FontWeight.BOLD, 24));
            alert.setGraphic(new StackPane(circle, checkMark));
        }
        alert.showAndWait();
    }
}