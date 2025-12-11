package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import cs112.ud3.models.QuizSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * StartupController.java - Controller for the quiz introduction/start up screen
 *
 * This controller manages the first view of the user sees when launching the Error Message Quiz program.
 * It displays an introductory icon and witty false error message, and waits for the user to click OK.
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */
public class StartupController {

    @FXML
    ImageView introErrorIcon;
    @FXML
    Label introErrorMessageLabel;
    @FXML
    Button okButton;

    /**
     * Handles the OK button in the startup screen by loading quiz question screen.
     *
     * @param actionEvent the event triggered when the user clicks the OK button
     * @throws IOException if FXML file cannot be loaded
     */
    @FXML
    protected void onOKButtonClicked(ActionEvent actionEvent) throws IOException {
        //get quiz questions as new scene via FXMLLoader (not static .load() method)
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("quiz-question-view.fxml"));
        Parent root = loader.load();

        //create new QuizSession
        QuizSession session = new QuizSession();

        //pass session to QuizQuestionController scene
        QuizQuestionController controller = loader.getController();
        controller.setSession(session);

        //switch scene
        Stage window = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(new Scene(root));
        window.show();
    }
}
