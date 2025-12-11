package cs112.ud3.controllers;

import cs112.ud3.models.ErrorMessage;
import cs112.ud3.models.QuizSession;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * OverviewController.java - Controller for the quiz overview/report window
 *
 * This controller builds a scrollable list of questions formatted as "cards" (each card containing: the question icon,
 * the error origin and code, question title, details, prompt, user's selected answer, and whether it was correct/incorrect.
 *
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */
public class OverviewController {
    @FXML
    private ScrollPane scrollPane;
    @FXML
    private VBox contentVBox;

    private QuizSession session;

    /**
     * Sets the completed QuizSession and immediately builds the overview cards.
     *
     * @param session the completed quiz session that stores all questions and user progress
     */
    public void setSession(QuizSession session) {
        this.session = session;

        //Build all question cards
        buildOverview();
    }

    /**
     * Builds the full scrollable overview by clearing old content and generating a styled card for each quiz question
     *
     * Algorithm:
     * - CLEARS any existing items in the VBox
     * - Configures layout spacing and ScrollPane width behavior
     * - ITERATES through all questions in the QuizSession
     * - CREATES a card (VBox) for each question using buildCard()
     * - Inserts visual separators between cards
     */
    private void buildOverview() {
        contentVBox.getChildren().clear();
        contentVBox.setSpacing(15);
        scrollPane.setFitToWidth(true);

        for (int i = 0; i < session.getTotalQuestions(); i++) {

            ErrorMessage currentQuestion = session.getQuestions().get(i);

            int chosenIndex = session.getChosenAnswers().get(i);
            boolean correct = session.getCorrectnessHistory().get(i);

            VBox card = buildCard(currentQuestion, i + 1, chosenIndex, correct);

            contentVBox.getChildren().add(card);
            VBox.setVgrow(card, Priority.NEVER);
            contentVBox.getChildren().add(new Separator());
        }
    }

    /**
     * Builds and returns an ImageView containing the appropriate icon for the given question, based on its origin type.
     *
     * @param currentQuestion the question whose origin determines which icon is displayed
     * @return ImageView containing the loaded icon
     */
    private ImageView buildIcon(ErrorMessage currentQuestion) {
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

        Image image = null;
        try (var stream = getClass().getResourceAsStream(path)) {
            if (stream != null) {
                image = new Image(stream);
            } else {
                System.out.println("WARNING: Could not load icon: " + path);
            }
        } catch (Exception e) {
            System.out.println("Error loading icon at: " + path + ": " + e.getMessage());
        }


        ImageView icon = new ImageView(image);
        if (image != null && !image.isError()) {
            icon.setImage(image);
            icon.setFitWidth(40);
            icon.setFitHeight(40);
            icon.setPreserveRatio(true);
        }

        return icon;
    }

    /**
     * Builds a fully-styled question card via VBox
     *
     * @param currentQuestion   the ErrorMessage representing the question content
     * @param number            then question number (1-20)
     * @param chosenIndex       the index of the answer the user originally selected
     * @param isCorrect         whether the user's answer to this question was correct
     * @return VBox representing a styled "overview card"
     */
    private VBox buildCard(ErrorMessage currentQuestion, int number, int chosenIndex, boolean isCorrect) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #D0D0D0; -fx-border-width: 1;");

        //Header with icon and question number
        HBox header = new HBox(10);
        ImageView icon = buildIcon(currentQuestion);
        Label headerLabel = new Label("Question " + number + " of " + session.getTotalQuestions());
        header.getChildren().addAll(icon, headerLabel);

        //Question text information
        Label originAndCode = new Label(currentQuestion.getOrigin() + " #" + currentQuestion.getCode());
        Label title = new Label(currentQuestion.getTitle());
        title.setWrapText(true);
        Label details = new Label(currentQuestion.getDetails());
        details.setWrapText(true);
        Label prompt = new Label(currentQuestion.getPrompt());
        prompt.setWrapText(true);

        //Choices displayed
        RadioButton choiceA = new RadioButton("A) " + currentQuestion.getChoices()[0]);
        RadioButton choiceB = new RadioButton("B) " + currentQuestion.getChoices()[1]);
        RadioButton choiceC = new RadioButton("C) " + currentQuestion.getChoices()[2]);

        choiceA.setDisable(true);
        choiceB.setDisable(true);
        choiceC.setDisable(true);

        //show what the user selected originally
        if (chosenIndex == 0) {
            choiceA.setSelected(true);
        }
        if (chosenIndex == 1) {
            choiceB.setSelected(true);
        }
        if (chosenIndex == 2) {
            choiceC.setSelected(true);
        }

        //feedback
        Label feedback = new Label();
        if (isCorrect) {
            feedback.setText("Correct!");
            feedback.setStyle("-fx-text-fill: green;");
        } else {
            char correctLetter = (char) ('A' + currentQuestion.getCorrectChoiceIndex());
            feedback.setText("Incorrect. Correct answer: " + correctLetter);
            feedback.setStyle("-fx-text-fill: red;");
        }

        card.getChildren().addAll(header, originAndCode, title, details, prompt, choiceA, choiceB, choiceC, feedback);

        card.setFillWidth(true);
        card.setMaxWidth(Double.MAX_VALUE);

        return card;
    }
}