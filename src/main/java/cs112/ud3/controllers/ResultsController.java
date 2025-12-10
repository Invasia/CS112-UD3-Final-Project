package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import cs112.ud3.models.ErrorMessage;
import cs112.ud3.models.QuizSession;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class ResultsController {
    @FXML
    private Label quizCompleteBannerLabel;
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


    public void setSession(QuizSession session) {
        this.session = session;

        //Score is filled in immediately
        scoreLabel.setText(session.getScore() + "/" + session.getTotalQuestions());

        //Diagnosis/Advice is hidden until buttons are clicked
        diagnosisLabel.setWrapText(true);
        diagnosisLabel.setVisible(false);
        diagnosisLabel.setManaged(false);

        adviceLabel.setWrapText(true);
        adviceLabel.setVisible(false);
        adviceLabel.setManaged(false);
    }

    //Notice two buttons behave the same...
    private void revealMessage(Label label, Button button, String text) {
        label.setText(text);

        label.setVisible(true);
        label.setManaged(true);

        button.setVisible(false);
        button.setManaged(false);
    }

    @FXML
    protected void onDiagnosisButtonClicked() {
        ErrorMessage sample = session.getQuestions().get(0);
        String diagnosisText = sample.diagnose(session.getScore());
        revealMessage(diagnosisLabel, displayDiagnosisButton, diagnosisText);
    }

    @FXML
    protected void onAdviceButtonClicked() {
        ErrorMessage sample = session.getQuestions().get(0);
        String adviceText = sample.advice(session.getScore());
        revealMessage(adviceLabel, displayAdviceButton, adviceText);
    }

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
