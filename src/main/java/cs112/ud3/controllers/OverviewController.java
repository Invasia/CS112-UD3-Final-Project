package cs112.ud3.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class OverviewController {
    @FXML
    private VBox vBox;

    @FXML
    private BorderPane borderPane;

    @FXML
    private ImageView errorIcon1;

    @FXML
    private Label questionTrackerLabel1;

    @FXML
    private Label detailsLabel1;
    @FXML
    private Label questionPromptLabel1;

    @FXML
    private RadioButton choiceARadio1;
    @FXML
    private RadioButton choiceBRadio1;
    @FXML
    private RadioButton choiceCRadio1;
    @FXML
    private ToggleGroup choicesToggleGroup1;

    @FXML
    private Label feedbackLabel1;



    /*@FXML
    public void initialize() { //I think I made this method optional, it was just to hardcode TEMPORARY messages
        //Testing content, might refactor, change or delete later
        questionTrackerLabel1.setText("Question 1 of 20");
        detailsLabel1.setText("NetworkError #400\nRequest Timeout: The Wi-Fi went to make a sandwich."); //TODO: aghhhhhh not showing entirely
        questionPromptLabel1.setText("What's the best advice here?");

        choiceARadio1.setText("Try again later");
        choiceBRadio1.setText("Throw your router out the window");
        choiceCRadio1.setText("Wait for the sandwich to finish");

        feedbackLabel1.setText("✅ Correct!");

        //Feedback hidden initially, I think we might not need these in Overview
        feedbackLabel.setText("");
        feedbackLabel.setVisible(true);
        feedbackLabel.setManaged(false); //ensures layout won't be changed or reversed to default or whichever

        feedbackLabel.setWrapText(true);
    }*/

    public void getNextQuestion(VBox vBox, BorderPane borderPane) throws IOException {
        for(int i = 0; i < 5; i++ ) {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("overview-view.fxml"));
            Parent root = fxmlLoader.load();
        }
    }

}
