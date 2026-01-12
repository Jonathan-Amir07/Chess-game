package chess.game.view;

import chess.game.model.Piece;
import chess.game.model.PieceColor;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class Tile extends StackPane {
    
    public static final int TILE_SIZE = 100; // 100x100 pixels

    public Tile(boolean isLight, int x, int y) {
        Rectangle border = new Rectangle(TILE_SIZE, TILE_SIZE);
        
        if (isLight) {
            border.setFill(Color.BEIGE);
        } else {
            border.setFill(Color.BROWN);
        }

        getChildren().add(border);
        
        setTranslateX(x * TILE_SIZE);
        setTranslateY(y * TILE_SIZE);
    }
    
    // Updates the visual to show a piece
    public void setPiece(Piece piece) {
        // Remove old piece image/text if it exists
        getChildren().removeIf(node -> node instanceof ImageView || node instanceof Text);

        if (piece != null) {
            // FIX: Handle case where image failed to load (avoid NullPointerException)
            if (piece.getImage() != null) {
                ImageView img = new ImageView(piece.getImage());
                img.setFitWidth(TILE_SIZE * 0.8);
                img.setFitHeight(TILE_SIZE * 0.8);
                getChildren().add(img);
            } else {
                // Fallback: Display text if image is missing
                String symbol = piece.getClass().getSimpleName().substring(0, 1);
                Text text = new Text(symbol);
                text.setFont(Font.font("Verdana", 40));
                text.setFill(piece.getColor() == PieceColor.WHITE ? Color.WHITE : Color.BLACK);
                text.setStroke(piece.getColor() == PieceColor.WHITE ? Color.BLACK : Color.WHITE);
                getChildren().add(text);
            }
        }
    }

    // Handles visual highlighting (Green border)
    public void toggleHighlight(boolean isSelected) {
        if (isSelected) {
            setStyle("-fx-border-color: lightgreen; -fx-border-width: 3;");
        } else {
            setStyle("-fx-border-color: transparent;");
        }
    }
}