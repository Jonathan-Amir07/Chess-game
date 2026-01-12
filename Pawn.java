package chess.game.model;

import javafx.scene.image.Image;
import java.io.InputStream;

public class Pawn extends Piece {

    public Pawn(PieceColor color, int x, int y) {
        super(color, x, y);
        
        String colorStr = (color == PieceColor.WHITE) ? "white" : "black";
        String path = "/assets/pawn_" + colorStr + ".png";
        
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
        // 1. Basic validation
        if (newX == this.x && newY == this.y) return false;

        // 2. Define direction based on color
        // White moves UP (Y decreases), Black moves DOWN (Y increases)
        // Note: In our grid, (0,0) is top-left.
        int direction = (color == PieceColor.WHITE) ? -1 : 1;
        
        // 3. Calculate differences
        int dx = Math.abs(newX - this.x);
        int dy = newY - this.y; // We keep the sign to check direction

        // --- Case A: Move Forward 1 Square ---
        if (dx == 0 && dy == direction) {
            // Pawn can only move forward if the tile is EMPTY
            return grid[newX][newY] == null;
        }
        
        // --- Case B: Move Forward 2 Squares (First Move) ---
        int startRow = (color == PieceColor.WHITE) ? 6 : 1;
        if (dx == 0 && dy == 2 * direction && this.y == startRow) {
            // Check that the target AND the path are empty
            int midY = this.y + direction;
            return grid[newX][newY] == null && grid[newX][midY] == null;
        }
        
        // --- Case C: Capture Diagonal ---
        if (dx == 1 && dy == direction) {
            // Pawn can only move diagonal if it is CAPTURING a piece
            // (Board.java handles Color check, we just check existence)
            return grid[newX][newY] != null;
        }

        return false;
    }
}