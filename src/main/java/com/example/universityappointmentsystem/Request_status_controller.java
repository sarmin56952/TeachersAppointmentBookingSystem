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
public class Request_status_controller {
    public void handleSignout(ActionEvent event)
    {
        try {
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("teachers_deashboard.fxml"));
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

}