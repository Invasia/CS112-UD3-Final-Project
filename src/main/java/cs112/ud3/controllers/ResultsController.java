package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import cs112.ud3.models.ErrorMessage;
import cs112.ud3.models.QuizSession;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;


/**
 * ResultsController.java - Controller for the results view of the Error Message Quiz
 *
 * This controller manages the final results screen shown after the user completes all quiz questions.
 * It displays the user's score, can reveal humorous diagnosis and advice messages,
 * allows the user to generate a full quiz overview report, and provide an option to retry the quiz.
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */
public class ResultsController {
    @FXML
    private Label quizCompleteBannerLabel;
    @FXML
    private ImageView leftCelebrationGif;
    @FXML
    private ImageView rightCelebrationGif;
    @FXML
    private Label yourScoreLabel;
    @FXML
    private Label scoreLabel;
    @FXML
    private Label diagnosisLabel;
    @FXML
    private Label adviceLabel;
    @FXML
    private Button displayDiagnosisButton;
    @FXML
    private Button displayAdviceButton;
    @FXML
    private Button reportResultsButton;
    @FXML
    private Button retryQuizButton;
    private QuizSession session;


    /**
     * Sets the completed QuizSession for this controller and initializes results view.
     *
     * @param session the completed quiz session that stores all questions and user progress
     */
    public void setSession(QuizSession session) {
        this.session = session;

        Image leftGif = new Image(MainApplication.class.getResource("/icons/maracaDog.gif").toExternalForm());
        leftCelebrationGif.setImage(leftGif);

        Image rightGif = new Image(MainApplication.class.getResource("/icons/maracaDogFlipped.gif").toExternalForm());
        rightCelebrationGif.setImage(rightGif);

        //Score is filled in immediately
        scoreLabel.setText(session.getScore() + "/" + session.getTotalQuestions());

        //Diagnosis/Advice is hidden until buttons are clicked
        diagnosisLabel.setWrapText(true);


        adviceLabel.setWrapText(true);

    }




    /**
     * Helper methods that reveals either diagnosis or advice message.
     * Label becomes visible after button is clicked and hidden.
     *
     * @param label     the label that will display the message text
     * @param button    the button that should be hidden after the message appears
     * @param text      the message content to display
     */
    //Notice two buttons behave the same...
    private void revealMessage(Label label, Button button, String text) {
        label.setText(text);

        label.setVisible(true);
        label.setManaged(true);

        button.setVisible(false);
        button.setManaged(false);
    }

    /**
     * Handles the respective Display button besides Diagnosis label by retrieving the appropriate message
     * based on user's score and displaying it in results screen.
     */
    @FXML
    protected void onDiagnosisButtonClicked() {
        ErrorMessage sample = session.getQuestions().get(0);
        String diagnosisText = sample.diagnose(session.getScore());
        revealMessage(diagnosisLabel, displayDiagnosisButton, diagnosisText);
    }

    /**
     * Handles the respective Display button besides Advice label by retrieving the appropriate message
     * based on user's score and displaying it in results screen.
     */
    @FXML
    protected void onAdviceButtonClicked() {
        ErrorMessage sample = session.getQuestions().get(0);
        String adviceText = sample.advice(session.getScore());
        revealMessage(adviceLabel, displayAdviceButton, adviceText);
    }

    /**
     * Handles the Report button by allowing user to open the quiz overview window as a popup.
     * The overview window shows all questions, the user's chosen answers, and whether each answer was correct.
     *
     * @throws IOException if FXML file cannot be loaded
     */
    @FXML
    protected void onReportButtonClicked() throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("overview-view.fxml"));

        Scene scene = new Scene(loader.load());

        //pass session to OverviewController scene
        OverviewController controller = loader.getController();
        controller.setSession(session);

        Stage popup = new Stage();
        popup.setTitle("Quiz Overview");
        popup.setResizable(true);
        popup.setScene(scene);
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.showAndWait();
    }

    /**
     * Handles the Retry button by creating a new QuizSession and loading the first question view.
     * Current window is replaced with new quiz scene.
     *
     * @throws IOException if FXML file cannot be loaded
     */
    @FXML
    protected void onRetryButtonClicked() throws IOException {
        QuizSession newSession = new QuizSession();

        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("quiz-question-view.fxml"));

        Scene scene = new Scene(loader.load());

        QuizQuestionController controller = loader.getController();
        controller.setSession(newSession);

        Stage window = (Stage) retryQuizButton.getScene().getWindow();
        window.setScene(scene);
        window.show();
    }
}
