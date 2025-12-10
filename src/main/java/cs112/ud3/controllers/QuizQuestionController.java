package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import cs112.ud3.models.ErrorMessage;
import cs112.ud3.models.QuizSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

public class QuizQuestionController {
    @FXML
    private ImageView errorIcon;

    @FXML
    private Label questionTrackerLabel;
    @FXML
    private Label originAndCodeLabel;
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

    private QuizSession session;

    //Feedback shown after 'Submit' is clicked and button becomes 'OK', otherwise not shown while 'Submit' button is active
    private boolean showingFeedback = false;

    public void setSession(QuizSession session) {
        this.session = session;
        loadQuestion();
    }

    private void loadQuestion() {
        ErrorMessage currentQuestion = session.getCurrentQuestion();

        //Update question count tracker
        questionTrackerLabel.setText("Question " + (session.getCurrentIndex() + 1) + " of " + session.getTotalQuestions());

        originAndCodeLabel.setText(currentQuestion.getOrigin() + " #" + currentQuestion.getCode());
        detailsLabel.setText(currentQuestion.getTitle() + "\n" + currentQuestion.getDetails());
        questionPromptLabel.setText(currentQuestion.getPrompt());

        //Update choices
        String[] choices = currentQuestion.getChoices();
        choiceARadio.setText(choices[0]);
        choiceBRadio.setText(choices[1]);
        choiceCRadio.setText(choices[2]);

        //Reset selection
        choicesToggleGroup.selectToggle(null);
        submitButton.setDisable(true);

        //Re-enable choices for next question
        choiceARadio.setDisable(false);
        choiceBRadio.setDisable(false);
        choiceCRadio.setDisable(false);

        //Reset feedback
        feedbackLabel.setText("");
        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false);

        showingFeedback = false;
        submitButton.setText("Submit");

        //Update icon
        updateIconFor(currentQuestion);
    }

    private void updateIconFor(ErrorMessage currentQuestion) {
        String filename;

        switch (currentQuestion.getOrigin()) {
            case "NetworkError":
                filename = "networkErrorIcon.png";
                break;

            case "UserError":
                filename = "userErrorIcon.png";
                break;

            case "FileError":
                filename = "fileErrorIcon.png";
                break;

            default:
                filename = "introErrorIcon.png";
        }

        String path = "/icons/" + filename;

        System.out.println("Loading icon: " + path); //for debugging

        errorIcon.setImage(new Image(getClass().getResourceAsStream(path)));
    }

    @FXML
    protected void onSubmitButtonClicked(ActionEvent actionEvent) throws IOException {
        if (!showingFeedback) {
            //Submit phase
            RadioButton selectedToggle = (RadioButton) choicesToggleGroup.getSelectedToggle();

            int chosenIndex;

            if (selectedToggle == choiceARadio) {
                chosenIndex = 0;
            } else if (selectedToggle == choiceBRadio) {
                chosenIndex = 1;
            } else {
                chosenIndex = 2;
            }

            //Record answer in the session
            session.recordAnswer(chosenIndex);

            //Get correct choice text
            int correctIndex = session.getCurrentQuestion().getCorrectChoiceIndex();
            RadioButton correctRadio = (correctIndex == 0 ? choiceARadio :
                                        correctIndex == 1 ? choiceBRadio :
                                        choiceCRadio);

            //Feedback label manager
            if(chosenIndex == correctIndex) {
                feedbackLabel.setText("✅ Correct!");
            } else {
                feedbackLabel.setText("❌ Incorrect!\nCorrect answer: " + correctRadio.getText());
            }

            feedbackLabel.setVisible(true);
            feedbackLabel.setManaged(true);

            //Freeze choices during feedback phase
            choiceARadio.setDisable(true);
            choiceBRadio.setDisable(true);
            choiceCRadio.setDisable(true);

            submitButton.setText("OK");
            showingFeedback = true;
            return;
        }

        //OK phase
        boolean moreQuestions = session.advance(); //true = continue

        if (moreQuestions) {
            loadQuestion();
        } else {
            loadResultsScreen(actionEvent);
        }
    }

    protected void loadResultsScreen(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("results-view.fxml"));
        Scene resultsScene = new Scene(loader.load());

        //Pass session to ResultsController
        ResultsController controller = loader.getController();
        controller.setSession(session);
        Stage window = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        window.setScene(resultsScene);
        window.show();
    }

    @FXML
    public void initialize() {
        //Submit disabled until user selects choice/radio button
        submitButton.setDisable(true);

        //User selects a choice, then Submit becomes enabled and clickable
        choicesToggleGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (!showingFeedback) {
                submitButton.setDisable(newVal == null);
            }
        });

        feedbackLabel.setWrapText(true);
    }



}

