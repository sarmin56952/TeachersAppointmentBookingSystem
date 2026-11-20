package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.prefs.Preferences;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
public class teachers_deashboard_controller {

@FXML
private ImageView profileimageview;
@FXML
private Label welcomeLabel;
private  String currentTeacherName;
    private Preferences prefs;

    public void teacherSetData(String teachername)
    {
        this.currentTeacherName = teachername;
        welcomeLabel.setText("Welcome   " + teachername + " ");
        loadSavedProfileImage();
    }
    private  void loadSavedProfileImage()
    {
        prefs=Preferences.userNodeForPackage(teachers_deashboard_controller.class);
        String imagePath=prefs.get(currentTeacherName+"_profile_pic",null);
        if(imagePath!=null)
        {
            File file=new File(imagePath);
            if(file.exists())
            {
                Image image=new Image(file.toURI().toString());
                profileimageview.setImage(image);
            }

        }
    }

    @FXML
    private void handleProfileImageUpload()
    {
        FileChooser fileChooser=new FileChooser();
        fileChooser.setTitle("Select profile picture ");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        Stage stage =(Stage) profileimageview.getScene().getWindow();
        File selectFile=fileChooser.showOpenDialog(stage);

        if(selectFile!=null)
        {
            try{
                File dir=new File("profile_images");
                if(!dir.exists()){
                    dir.mkdir();
                }
                File destFile= new File(dir,currentTeacherName+"-profile.jpg");
                Files.copy(selectFile.toPath(),destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                Image image=new Image(destFile.toURI().toString());
                profileimageview.setImage(image);
                prefs = Preferences.userNodeForPackage(Student_Portal_Controller.class);
                prefs.put(currentTeacherName + "_profile_pic", destFile.getAbsolutePath());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void handleSignout(ActionEvent event)
    {
        try {
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("practice_login1.fxml"));
            Scene loginscene=new Scene(fxmlLoader.load(),800,600);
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


}
