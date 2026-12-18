package com.example.universityappointmentsystem;
import javafx.scene.Parent;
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
import java.util.Locale;
import java.util.prefs.Preferences;

import javafx.scene.image.Image;

public class teachers_deashboard_controller {

@FXML
private ImageView profileimageview;
@FXML
private Label welcomeLabel;
@FXML
private  Label pendingCountLabel;
private  String currentTeacherName;
    private Preferences prefs;

    public void teacherSetData(String teachername)
    {
        this.currentTeacherName = teachername;
        welcomeLabel.setText("Welcome   " + teachername + " ");
        loadSavedProfileImage();
        updatePendingCount();
    }
    private void updatePendingCount()
    {
        if(pendingCountLabel==null){
            return;
        }
        if(currentTeacherName==null||currentTeacherName.isBlank()){
            pendingCountLabel.setText("0");
            return;
        }
        pending_request_controller controller=new pending_request_controller();
        controller.setTeacherName(currentTeacherName.trim());
        int count=controller.loadPendingRequests().size();
        pendingCountLabel.setText(String.valueOf(count));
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
                prefs = Preferences.userNodeForPackage(teachers_deashboard_controller.class);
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
    public void ViewRequestController(ActionEvent event)
    {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("pending_request.fxml"));
            Parent root = fxmlLoader.load();

            pending_request_controller controller = fxmlLoader.getController();
            if (controller != null && currentTeacherName != null && !currentTeacherName.isBlank()) {
                controller.setTeacherName(currentTeacherName.trim());
            }

            Scene loginscene = new Scene(root, 1260, 650);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginscene);
            window.setTitle("Pending Requests");
            window.centerOnScreen();
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("error occurs");
        }

    }


}
