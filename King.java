package chess.game.model;

import javafx.scene.image.Image;
import java.io.InputStream;

public class King extends Piece {

    public King(PieceColor color, int x, int y) {
        super(color, x, y);
        
        String colorStr = (color == PieceColor.WHITE) ? "white" : "black";
        String path = "/assets/king_" + colorStr + ".png";
        
        // Safer Image Loading
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream == null) {
            System.err.println("WARNING: Could not find image at " + path);
        } else {
            this.image = new Image(stream);
        }
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] grid) {
        // 1. Basic validation: Cannot stay in same spot
        if (newX == this.x && newY == this.y) return false;

        // 2. Calculate differences
        int dx = Math.abs(newX - this.x);
        int dy = Math.abs(newY - this.y);

        // 3. King Movement Logic
        // The King can move exactly 1 square in any direction (horizontal, vertical, or diagonal).
        // This means both dx and dy must be <= 1.
        if (dx > 1 || dy > 1) {
            return false;
        }

        // Note: We don't need to check for path collisions (blocking pieces) 
        // because the King moves directly to the adjacent square.
        // The Board class handles preventing friendly fire (landing on own piece).
        
        return true;
    }
}