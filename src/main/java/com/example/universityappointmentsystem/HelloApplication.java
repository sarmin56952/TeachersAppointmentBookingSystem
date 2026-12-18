package com.example.universityappointmentsystem;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Landing_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1260, 650);

        stage.setTitle("Teachers appointment booking system");
        stage.setScene(scene);
        stage.show();
    }
    public void sign_up_handle(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("practice_sign_up1.fxml"));
            Scene loginscene = new Scene(fxmlLoader.load(), 1260, 650);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginscene);
            window.setTitle("log in page");
            window.centerOnScreen();
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("error occurs");
        }
    }
    public void login_handle(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("practice_login1.fxml"));
            Scene loginscene = new Scene(fxmlLoader.load(), 1260, 650);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginscene);
            window.setTitle("log in page");
            window.centerOnScreen();
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("error occurs");
        }
    }
    public static void main(String[] args) {
        launch();
    }
}