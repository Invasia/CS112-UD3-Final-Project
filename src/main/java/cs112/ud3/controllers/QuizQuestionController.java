package cs112.ud3.controllers;

import cs112.ud3.models.ErrorMessage;
import cs112.ud3.models.NetworkError;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;

import java.io.IOException;

public class QuizQuestionController {
    @FXML
    private ImageView errorIcon;

    @FXML
    private Label questionTrackerLabel;
    @FXML
    private Label detailsLabel;
    @FXML
    private Label questionPromptLabel;

    @FXML
    private RadioButton choiceARadio;
    @FXML
    private RadioButton choiceBRadio;
    @FXML
    private RadioButton choiceCRadio;
    @FXML
    private ToggleGroup choicesToggleGroup;

    @FXML
    private Label feedbackLabel;

    @FXML
    private Button submitButton;

    private ErrorMessage sampleQuestion;

    //Feedback shown after 'Submit' is clicked and button becomes 'OK', otherwise not shown while 'Submit' button is active
    private boolean showingFeedback = false;

    @FXML
    public void initialize() {
        //Load one question from model class
        sampleQuestion = new NetworkError(3);

        questionTrackerLabel.setText("Question 1 of 20");
        detailsLabel.setText(sampleQuestion.getTitle() + "\n" + sampleQuestion.getDetails());
        questionPromptLabel.setText(sampleQuestion.getPrompt());

        String[] choices = sampleQuestion.getChoices();
        choiceARadio.setText(choices[0]);
        choiceBRadio.setText(choices[1]);
        choiceCRadio.setText(choices[2]);

        //Feedback hidden initially
        feedbackLabel.setText("");
        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false); //ensures layout won't be changed or reversed to default or whichever


        //Submit disabled until user selects choice/radio button
        submitButton.setText("Submit");
        submitButton.setDisable(true);

        //User selects a choice, then Submit becomes enabled and clickable
        choicesToggleGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (!showingFeedback) {
                submitButton.setDisable(newToggle == null);
            }
        });

        feedbackLabel.setWrapText(true);
    }

    @FXML
    protected void onSubmitButtonClicked(ActionEvent actionEvent) throws IOException {
        if (!showingFeedback) {
            //Submit phase
            RadioButton selectedToggle = (RadioButton) choicesToggleGroup.getSelectedToggle();

            int choiceIndex;

            if (selectedToggle == choiceARadio) {
                choiceIndex = 0;
            } else if (selectedToggle == choiceBRadio) {
                choiceIndex = 1;
            } else {
                choiceIndex = 2;
            }

            int correctIndex = sampleQuestion.getCorrectChoiceIndex();
            RadioButton correctRadio = (correctIndex == 0) ? choiceARadio : (correctIndex == 1) ? choiceBRadio : choiceCRadio;

            if(choiceIndex == correctIndex) {
                feedbackLabel.setText("✅ Correct!");
            } else {
                feedbackLabel.setText("❌ Incorrect!\nCorrect answer: " + correctRadio.getText());
            }

            feedbackLabel.setVisible(true);
            feedbackLabel.setManaged(true);

            submitButton.setText("OK");
            showingFeedback = true;
            return;

        }
        //OK phase
        choicesToggleGroup.selectToggle(null);
        submitButton.setDisable(true);

        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false);
        feedbackLabel.setText("");

        submitButton.setText("Submit");
        showingFeedback = false;
        }

}

