package com.example.universityappointmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class pending_request_controller {

    private static final String APPOINTMENTS_FILE = "appointments.txt";

    @FXML
    private StackPane rootPane;

    @FXML
    private ImageView bgImageView;


    @FXML
    private VBox pendingRequestsContainer;

    private String currentTeacherName;

    public static class AppointmentRequest {
        String studentName;
        String department;
        String teacherName;
        String level;
        String semester;
        String reason;
        String status;

        public AppointmentRequest(String studentName, String department, String teacherName,
                                  String level, String semester, String reason, String status) {
            this.studentName = studentName;
            this.department = department;
            this.teacherName = teacherName;
            this.level = level;
            this.semester = semester;
            this.reason = reason;
            this.status = status;
        }

        public String toFileLine() {
            return studentName + "|" + department + "|" + teacherName + "|" + level + "|" + semester + "|" + reason + "|" + status;
        }
    }

    @FXML
    public void initialize() {
        if (bgImageView != null && rootPane != null) {
            bgImageView.fitWidthProperty().bind(rootPane.widthProperty());
            bgImageView.fitHeightProperty().bind(rootPane.heightProperty());
        }

        refreshView();
    }


    public void setTeacherName(String teacherName) {
        this.currentTeacherName = teacherName;
        refreshView();
    }

    private void refreshView() {

        renderRequestCards(loadPendingRequests());
    }


    public List<AppointmentRequest> loadPendingRequests() {
        List<AppointmentRequest> pendingList = new ArrayList<>();

        if (currentTeacherName == null || currentTeacherName.isBlank()) {
            return pendingList;
        }

        File file = new File(APPOINTMENTS_FILE);
        if (!file.exists()) {
            return pendingList;
        }

        String loggedInTeacher = currentTeacherName.trim();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    String student = parts[0].trim();
                    String dept = parts[1].trim();
                    String teacher = parts[2].trim();
                    String level = parts[3].trim();
                    String semester = parts[4].trim();
                    String reason;
                    String status;

                    if (parts.length >= 7) {
                        reason = parts[5].trim();
                        status = parts[6].trim();
                    } else {
                        reason = "Not provided";
                        status = parts[5].trim();
                    }

                    boolean isPending = "PENDING".equalsIgnoreCase(status);
                    boolean matchesTeacher = teacher.equalsIgnoreCase(loggedInTeacher);

                    if (isPending && matchesTeacher) {
                        pendingList.add(new AppointmentRequest(student, dept, teacher, level, semester, reason, status));
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return pendingList;
    }

    private void updateRequestStatusInFile(AppointmentRequest target, String newStatus) {
        File file = new File(APPOINTMENTS_FILE);
        if (!file.exists()) return;

        List<String> updatedLines = new ArrayList<>();
        boolean updatedOnce = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) continue;

                String[] parts = trimmed.split("\\|");
                if (!updatedOnce && parts.length >= 6) {
                    String student = parts[0].trim();
                    String dept = parts[1].trim();
                    String teacher = parts[2].trim();
                    String level = parts[3].trim();
                    String semester = parts[4].trim();
                    String reason;
                    String status;

                    if (parts.length >= 7) {
                        reason = parts[5].trim();
                        status = parts[6].trim();
                    } else {
                        reason = target.reason != null ? target.reason : "Not provided";
                        status = parts[5].trim();
                    }

                    if ("PENDING".equalsIgnoreCase(status)
                            && student.equalsIgnoreCase(target.studentName)
                            && dept.equalsIgnoreCase(target.department)
                            && teacher.equalsIgnoreCase(target.teacherName)
                            && level.equalsIgnoreCase(target.level)
                            && semester.equalsIgnoreCase(target.semester)
                            && reason.equals(target.reason)) {

                        target.reason = reason;
                        target.status = newStatus;
                        updatedLines.add(target.toFileLine());
                        updatedOnce = true;
                        continue;
                    }
                }
                updatedLines.add(trimmed);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void renderRequestCards(List<AppointmentRequest> requests) {
        if (pendingRequestsContainer == null) return;

        pendingRequestsContainer.getChildren().clear();

        if (requests.isEmpty()) {
            Label emptyLabel = new Label("No pending requests right now.");
            emptyLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #333333; -fx-padding: 20;");
            pendingRequestsContainer.getChildren().add(emptyLabel);
            return;
        }

        for (AppointmentRequest req : requests) {
            HBox card = createSingleCard(req, requests);
            pendingRequestsContainer.getChildren().add(card);
        }
    }

    private HBox createSingleCard(AppointmentRequest req, List<AppointmentRequest> allRequests) {
        HBox card = new HBox(15);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(14, 18, 14, 18));
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #d0c4f7;" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1.5;"
        );

        VBox infoBox = new VBox(4);
        Label nameLabel = new Label("Student: " + req.studentName);
        nameLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #1e1b4b;");

        Label deptLevelLabel = new Label("Dept: " + req.department + "  |  " + req.level + " (" + req.semester + ")");
        deptLevelLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #4b5563;");

        Label teacherLabel = new Label("Requested To: " + req.teacherName + "  |  Status: " + req.status);
        teacherLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #374151;");

        String displayReason = (req.reason == null || req.reason.isBlank()) ? "Not provided" : req.reason;
        Label reasonLabel = new Label("Reason: " + displayReason);
        reasonLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #1f2937;");
        reasonLabel.setWrapText(true);

        infoBox.getChildren().addAll(nameLabel, deptLevelLabel, teacherLabel, reasonLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button acceptBtn = new Button("Accept");
        acceptBtn.setStyle(
                "-fx-background-color: #16a34a;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );
        acceptBtn.setPadding(new Insets(7, 14, 7, 14));

        Button rejectBtn = new Button("Reject");
        rejectBtn.setStyle(
                "-fx-background-color: #dc2626;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );
        rejectBtn.setPadding(new Insets(7, 14, 7, 14));

        acceptBtn.setOnAction(e -> {
            acceptBtn.setDisable(true);
            rejectBtn.setDisable(true);
            updateRequestStatusInFile(req, "ACCEPTED");
            allRequests.remove(req);
            renderRequestCards(allRequests);
        });

        rejectBtn.setOnAction(e -> {
            acceptBtn.setDisable(true);
            rejectBtn.setDisable(true);
            updateRequestStatusInFile(req, "REJECTED");
            allRequests.remove(req);
            renderRequestCards(allRequests);
        });

        HBox actionBox = new HBox(10, acceptBtn, rejectBtn);
        actionBox.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(infoBox, spacer, actionBox);
        return card;
    }



    @FXML
    public void backbuttonhandle(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("teachers_deashboard.fxml"));
            Parent root = fxmlLoader.load();

            teachers_deashboard_controller dashboardController = fxmlLoader.getController();
            if (dashboardController != null && currentTeacherName != null && !currentTeacherName.isBlank()) {
                dashboardController.teacherSetData(currentTeacherName.trim());
            }

            Scene loginscene = new Scene(root, 1260, 650);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(loginscene);
            window.setTitle("teachers dashboard");
            window.centerOnScreen();
            window.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("error occurs");
        }
    }
}