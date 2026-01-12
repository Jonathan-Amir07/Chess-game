package chess.game.model;

import javafx.scene.image.Image;
import java.io.InputStream;

public class Queen extends Piece {

    public Queen(PieceColor color, int x, int y) {
        super(color, x, y);
        
        String colorStr = (color == PieceColor.WHITE) ? "white" : "black";
        String path = "/assets/queen_" + colorStr + ".png";
        
        // Safer Image Loading (consistent with other pieces)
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

        // 3. Check Movement Rules
        // The Queen combines Rook (Straight) and Bishop (Diagonal) logic
        boolean isStraight = (dx == 0 || dy == 0);
        boolean isDiagonal = (dx == dy);

        // If it's neither straight nor diagonal, it's an invalid move
        if (!isStraight && !isDiagonal) {
            return false;
        }

        // 4. Collision Detection
        // Since we know the move is a valid line, we can use a generic loop 
        // to check the path for obstacles.
        int xDir = Integer.compare(newX, this.x);
        int yDir = Integer.compare(newY, this.y);

        int currX = this.x + xDir;
        int currY = this.y + yDir;

        // Loop until we reach the target square (exclusive of target)
        while (currX != newX || currY != newY) {
            if (grid[currX][currY] != null) {
                return false; // Path blocked
            }
            currX += xDir;
            currY += yDir;
        }

        return true;
    }
}