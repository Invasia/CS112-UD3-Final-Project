package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class StartupController {



    @FXML
    protected void onOKButtonClicked(ActionEvent actionEvent) throws IOException {
        System.out.println("OK button clicked!");
        //get quiz questions as new scene
        Parent quizQuestionView = FXMLLoader.load(MainApplication.class.getResource("quiz-question-view.fxml"));
        Scene quizQuestionViewScene = new Scene(quizQuestionView);

        //get stage
        Stage window = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();

        //set the scene
        window.setScene(quizQuestionViewScene);

        //show the stage
        window.show();
    }
}
