package cs112.ud3.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ResultsController {
    @FXML
    private Button displayDiagnosisButton;
    @FXML
    private Button displayAdviceButton;
    @FXML
    private Button reportResultsButton;
    @FXML
    private Button retryQuizButton;


    //First two buttons behave the same...

    @FXML
    protected void onDiagnosisButtonClicked() {
        System.out.println("Diagnosis button clicked!");
    }

    @FXML
    protected void onAdviceButtonClicked() {
        System.out.println("Advice button clicked!");
    }

    @FXML
    protected void onReportButtonClicked() {
        System.out.println("Report button clicked!");
    }

    @FXML
    protected void onRetryButtonClicked() {
        System.out.println("Retry button clicked!");
    }
}
