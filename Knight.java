package chess.game.model;

import javafx.scene.image.Image;
import java.io.InputStream;

public class Knight extends Piece {

    public Knight(PieceColor color, int x, int y) {
        super(color, x, y);
        
        String colorStr = (color == PieceColor.WHITE) ? "white" : "black";
        String path = "/assets/knight_" + colorStr + ".png";
        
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

        // 3. Knight Movement Logic (The "L" Shape)
        // A Knight moves 2 squares in one direction and 1 in the other.
        // This means the product of dx and dy must always be 2 (1*2 or 2*1).
        return dx * dy == 2;
        
        // Note: We do NOT check for path collisions (grid loop) because 
        // Knights can jump over other pieces.
    }
}