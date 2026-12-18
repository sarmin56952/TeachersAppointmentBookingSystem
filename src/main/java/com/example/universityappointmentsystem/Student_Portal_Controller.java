package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;
import java.io.IOException;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.prefs.Preferences;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class Student_Portal_Controller {
    @FXML
    private ImageView profileImageView;

    @FXML
    private Label welcomelabel;
    private String currentStudentName;
    private Preferences prefs;

    public void setStudentData(String studentName)
    {
        this.currentStudentName = studentName;
        welcomelabel.setText("Welcome," + studentName + " ");
        loadSavedProfileImage();
    }

    private void loadSavedProfileImage()
    {
        prefs = Preferences.userNodeForPackage(Student_Portal_Controller.class);


        String imagePath = prefs.get(currentStudentName + "_profile_pic", null);

        if(imagePath != null)
        {
            File file = new File(imagePath);
            if(file.exists()){
                Image image = new Image(file.toURI().toString());
                profileImageView.setImage(image);
            }
        }
    }

    @FXML
    private void handleProfileImageUpload() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Profile Picture");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        Stage stage = (Stage) profileImageView.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            try {
                File dir = new File("profile_images");
                if(!dir.exists())
                {
                    dir.mkdir();
                }

                File destFile = new File(dir, currentStudentName + "_profile.jpg");
                Files.copy(selectedFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

                Image image = new Image(destFile.toURI().toString());
                profileImageView.setImage(image);

                prefs = Preferences.userNodeForPackage(Student_Portal_Controller.class);
                prefs.put(currentStudentName + "_profile_pic", destFile.getAbsolutePath());

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void handleLogout(ActionEvent event)
    {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("practice_login1.fxml"));
            Scene loginscene = new Scene(fxmlLoader.load(), 1260, 650);
            Stage window = (Stage)((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginscene);
            window.setTitle("log in page");
            window.centerOnScreen();
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("error occurs");
        }
    }
    @FXML
    private void handleBookAppointment(MouseEvent event) {
        try {

            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("appointment_request.fxml"));
         Parent root=fxmlLoader.load();

           appointment_request_controller controller=fxmlLoader.getController();
           controller.setStudentName(currentStudentName);
            Node sourceNode = (Node) event.getSource();
            Stage stage = (Stage) sourceNode.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void handleRequeststatus(MouseEvent event)
    {
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("RequestStatus.fxml"));
            Parent root=fxmlLoader.load();
            appointment_request_controller controller=fxmlLoader.getController();
            Node sourceNode=(Node) event.getSource();

            Stage stage=(Stage) sourceNode.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}