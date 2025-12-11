package cs112.ud3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;

public class  MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("startup-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 450, 165); //450-165 for startup, 630-360 for results, 525-440 for overview maybe
        scene.setFill(Color.WHITE);
        stage.setTitle("Error Message Quiz");
        stage.setResizable(false); //false for ALL other Controllers except Overview
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}