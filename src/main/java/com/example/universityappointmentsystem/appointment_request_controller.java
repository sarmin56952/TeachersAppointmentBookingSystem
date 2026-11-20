package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

public class appointment_request_controller implements Initializable {
    private String getCurrentStudentName;
    @FXML
    private ComboBox<String>departmentComboBox;

    @FXML
    private ComboBox<String>teacherComboBox;
    @FXML
    private ComboBox<String>levelComboBox;
    @FXML
    private ComboBox<String> semesterComboBox;
private String teacher;

private String currentStudentName;
public void setStudentName(String studentName)

{
    this.currentStudentName=studentName;
}
    public void teacherSetData(String teacherName)

    {
        this.teacher=teacherName;
    }
@Override
public void initialize(URL url,ResourceBundle resourceBundle)
{

    departmentComboBox.getItems().addAll("CSE","EEE","ECE","CIE");
    levelComboBox.getItems().addAll("Level 1","Level 2","Level 3","Level 4");
    semesterComboBox.getItems().addAll("Semester I","Semester II");
    departmentComboBox.setOnAction(event->{
        String selectedDept=departmentComboBox.getValue();
        teacherComboBox.getItems().clear();
        if("CSE".equals(selectedDept))
        {
            teacherComboBox.getItems().addAll("Adiba Mahjabin Nitu","Dr. Md. Abdulla Al Mamun","Dr.Md.Delowar Hossain","Dr.Asish Kumar Mandal","Dr.Md.Arshad Ali");
        }
        else if("EEE".equals(selectedDept)){
            teacherComboBox.getItems().addAll("Dr.Md Zamil Sultan","Dr.Md. Faruk Kibria","Md. Mizanur Rahman","Md.Safiqul Islam","Md. Ferdous Wahid");

        }
        else if("ECE".equals(selectedDept)){
            teacherComboBox.getItems().addAll("Dr. Md. Mahabub Hossain","Md. Mehedi Islam","Md. Dulal Haque","Sumonto Sarker","Dr. Nasrin Sultana");
        }
        else if("CIE".equals(selectedDept))
        {
            teacherComboBox.getItems().addAll("Md Belal Hossain","Md. Rokunzzaman","Md. Ibrahim Mostazid","Md.Rashedul Haque","Nirmal Chandra Roy");
        }
    });
}
@FXML
    private void handleBack(ActionEvent event)
    {

        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Student_Portal1.fxml"));
            Parent root = fxmlLoader.load();


            Student_Portal_Controller controller = fxmlLoader.getController();
            controller.setStudentData(currentStudentName);




            Scene login = new Scene(root, 800, 600);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(login);
            window.setTitle("Student Portal");
            window.show();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
    public void sendRequest(ActionEvent event)
    {
        showAlert(Alert.AlertType.INFORMATION, "Request Sent",
                "Your consultation request has been sent successfully!");
    }
    public void  showAlert(Alert.AlertType alertType,String title,String massege)
    {
        Alert alert=new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(massege);
        if(alertType==Alert.AlertType.INFORMATION){
            javafx.scene.shape.Circle circle=new javafx.scene.shape.Circle(30,javafx.scene.paint.Color.web("#28a745"));

            javafx.scene.control.Label checkMark=new javafx.scene.control.Label("✓");
            checkMark.setTextFill(javafx.scene.paint.Color.WHITE);
            checkMark.setFont(javafx.scene.text.Font.font("System",javafx.scene.text.FontWeight.BOLD,24));
            alert.setGraphic(new javafx.scene.layout.StackPane(circle,checkMark));
        }
        alert.showAndWait();

    }


}

