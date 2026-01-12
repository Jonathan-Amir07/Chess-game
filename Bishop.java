package chess.game.model;

import javafx.scene.image.Image;
import java.io.InputStream;

public class Bishop extends Piece {

    public Bishop(PieceColor color, int x, int y) {
        super(color, x, y);
        
        String colorStr = (color == PieceColor.WHITE) ? "white" : "black";
        String path = "/assets/bishop_" + colorStr + ".png";

        // FIX: Safer Image Loading
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream == null) {
            System.err.println("WARNING: Could not find image at " + path);
            System.err.println("Ensure 'assets' folder is in 'src/main/resources' (Maven) or 'src' (Ant).");
        } else {
            this.image = new Image(stream);
        }
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] grid) {
        int dx = Math.abs(newX - this.x);
        int dy = Math.abs(newY - this.y);

        if (dx != dy) return false; 
        
        int xDir = Integer.compare(newX, this.x);
        int yDir = Integer.compare(newY, this.y);
        
        int currX = this.x + xDir;
        int currY = this.y + yDir;
        
        while (currX != newX && currY != newY) {
            if (grid[currX][currY] != null) {
                return false; // Path blocked
            }
            currX += xDir;
            currY += yDir;
        }

        return true;
    }
}