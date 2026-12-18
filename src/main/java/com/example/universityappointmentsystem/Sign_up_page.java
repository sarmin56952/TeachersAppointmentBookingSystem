package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import  javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ToggleButton;
import  javafx.scene.control.Alert;
import java.io.IOException;

public class Sign_up_page {

    @FXML
    private TextField nameField;
    @FXML
    private  TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
     private PasswordField confirmpasswordField;

    @FXML
    private ToggleButton teachertoggleButton;
    @FXML
    private ToggleButton studentToggleButton;
    @FXML
    private ToggleGroup toggleButton;


    @FXML
    public void togglebutton(ActionEvent event) {

        ToggleButton selectedRole=(ToggleButton) event.getSource();
        if (selectedRole == studentToggleButton && studentToggleButton.isSelected()) {

            studentToggleButton.setStyle("-fx-background-color: #e01ccf; -fx-text-fill: white;");
            teachertoggleButton.setStyle("-fx-background-color:  #34495e; -fx-text-fill: white;");
            teachertoggleButton.setSelected(false);
        }
        else if (selectedRole == teachertoggleButton && teachertoggleButton.isSelected()) {

            teachertoggleButton.setStyle("-fx-background-color: #e01ccf; -fx-text-fill: white;");
            studentToggleButton.setStyle("-fx-background-color:  #34495e; -fx-text-fill: white;");
            studentToggleButton.setSelected(false);
        }

    }
    @FXML
    public  void handleSignup(ActionEvent event)
    {

        String name=nameField.getText().trim();
        String email=emailField.getText().trim();
        String password=passwordField.getText();
        String confirm=confirmpasswordField.getText();
       String role=" ";
       if(studentToggleButton.isSelected()){
           role="Student";
       }
       else if(teachertoggleButton.isSelected()){
           role="Teacher";
       }
       else {
           showAlert(Alert.AlertType.ERROR,"ERROR","please select rule");
           return;
       }
        if(name.isEmpty()||email.isEmpty()||password.isEmpty()||confirm.isEmpty())
        {
            showAlert(Alert.AlertType.ERROR,"Error","Please fill up your input filed");
        }
        else if (name.trim().isEmpty() || !name.matches("[a-zA-Z][a-zA-Z.\\s'-]*")) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please provide a correct name");
        }
        else if(!email.contains("@gmail.com")){
            showAlert(Alert.AlertType.ERROR,"Error","Please provide a correct email");
        }

        else if(!password.equals(confirm)){
            showAlert(Alert.AlertType.ERROR,"Error"," password does not match!");
        }

       else  if(password.length()<5)
        {
            showAlert(Alert.AlertType.WARNING,"Warning","Please provide at least 5 length password");
        }
        else{
            boolean isSaved=UserManager.saveUser(role,name,email,password);
            if(isSaved)
            {
                showAlert(Alert.AlertType.INFORMATION,"Registration Succesfull!","Account created Successfully as "+role+" for "+name);

            }else{
                showAlert(Alert.AlertType.ERROR,"Registration Failed!","This email is already registered. Please log in or Use another email.");

            }
        }

    }
    public void handleLogin(ActionEvent event)
    {

        try {
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("practice_login1.fxml"));
            Scene loginscene=new Scene(fxmlLoader.load(),1260,650);
            Stage window=(Stage)((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginscene);
            window.setTitle("log in page");
            window.centerOnScreen();
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("error occurs");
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
