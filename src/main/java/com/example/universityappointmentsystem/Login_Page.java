package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

public class Login_Page {
    @FXML
    private TextField emailField;
    @FXML
  private   PasswordField passwordField;
    @FXML
    private ToggleButton studentToggle;
    @FXML
    private ToggleButton teacherToggle;
    @FXML
    public void togglebtn(ActionEvent event)
    {
        ToggleButton selectedRole=(ToggleButton) event.getSource();
        if (selectedRole == studentToggle && studentToggle.isSelected()) {

            studentToggle.setStyle("-fx-background-color: #e01ccf; -fx-text-fill: white;");
            teacherToggle.setStyle("-fx-background-color:  #34495e; -fx-text-fill: white;");
            teacherToggle.setSelected(false);
        }
        else if (selectedRole == teacherToggle && teacherToggle.isSelected()) {

            teacherToggle.setStyle("-fx-background-color: #e01ccf; -fx-text-fill: white;");
            studentToggle.setStyle("-fx-background-color:  #34495e; -fx-text-fill: white;");
            studentToggle.setSelected(false);
        }
    }
    public void loginhandle(ActionEvent event)
    {
        String email=emailField.getText().trim();
        String password=passwordField.getText();
        String role=null;
        if(studentToggle.isSelected())
        {
            role="Student";
        }
        else if(teacherToggle.isSelected())
        {
            role="Teacher";
        }
        else{
            showAlert(Alert.AlertType.ERROR,"ERROR","please selected rule");
        }

        if(email.isEmpty()||password.isEmpty())
        {

            showAlert(Alert.AlertType.ERROR,"Error","Please fill up your input filed");
        }
        else if(!email.contains("@gmail.com")){
            showAlert(Alert.AlertType.ERROR,"Error","Please provide a correct email");
        }
        else  if(role!=null){
            boolean isValid = UserManager.validateLogin(role, email,password);
            if(isValid&&role.equals("Student"))
            {
                showAlert(Alert.AlertType.INFORMATION,"Success","login Successfull as a "+role);
                try{
                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Student_Portal1.fxml"));
                    Parent root = fxmlLoader.load();


                    Student_Portal_Controller controller = fxmlLoader.getController();


                    String studentName = UserManager.getUserName(email);
                    if (studentName == null || studentName.isEmpty()) {
                        studentName = "Student";
                    }
                    controller.setStudentData(studentName);


                    Scene login = new Scene(root, 1260, 650);
                    Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    window.setScene(login);
                    window.setTitle("Student Portal");
                    window.show();
                } catch (Exception e) {
                    e.printStackTrace();

                }
            }
            else if(isValid&&role.equals("Teacher")){

                showAlert(Alert.AlertType.INFORMATION,"Success","login Successfull as a "+role);
                try{
                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("teachers_deashboard.fxml"));
                    Parent root = fxmlLoader.load();
                    teachers_deashboard_controller controller = fxmlLoader.getController();
                    String teacherName = UserManager.getUserName(email);
                    if (teacherName == null || teacherName.isEmpty()) {
                        teacherName = "Teacher";
                    }
                    controller.teacherSetData(teacherName);
                    Scene login = new Scene(root, 1260, 650);
                    Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    window.setScene(login);
                    window.setTitle("Teacher Dashboard");
                    window.show();
                } catch (Exception e) {
                    e.printStackTrace();

                }
            }
            else{
                showAlert(Alert.AlertType.ERROR, "Error", "Invalid email, password, or role mismatch!");
            }

        }

    }
    public void signuphandle(ActionEvent event)
    {

        try {
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("practice_sign_up1.fxml"));
            Scene signup=new Scene(fxmlLoader.load(),1260,650);

            Stage window=(Stage)((Node) event.getSource()).getScene().getWindow();
            window.setScene(signup);
            window.setTitle("Sign up page");
            window.show();




        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void  showAlert(Alert.AlertType alertType,String title,String massege)
    {
        Alert alert=new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(massege);
        if(alertType==Alert.AlertType.INFORMATION){
            javafx.scene.shape.Circle circle=new javafx.scene.shape.Circle(22,javafx.scene.paint.Color.web("#28a745"));

            javafx.scene.control.Label checkMark=new javafx.scene.control.Label("✓");
            checkMark.setTextFill(javafx.scene.paint.Color.WHITE);
            checkMark.setFont(javafx.scene.text.Font.font("System",javafx.scene.text.FontWeight.BOLD,35));
            alert.setGraphic(new javafx.scene.layout.StackPane(circle,checkMark));
        }
        alert.showAndWait();

    }

}
