package chess.game;

import chess.game.model.Board;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Initialize the Board (Model & Controller)
        Board board = new Board();

        // 2. Create the Scene with the Board's view
        Scene scene = new Scene(board.getView());

        // 3. Configure the Stage (Window)
        primaryStage.setTitle("JavaFX Chess Game");
        primaryStage.setScene(scene);
        
        // Optional: Prevent resizing to keep the grid perfect
        primaryStage.setResizable(false);
        
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}