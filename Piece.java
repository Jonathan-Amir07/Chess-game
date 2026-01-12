package chess.game.model;

import javafx.scene.image.Image;

public abstract class Piece {
    protected int x;
    protected int y;
    protected PieceColor color;
    protected Image image;

    public Piece(PieceColor color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public PieceColor getColor() {
        return color;
    }
    
    public Image getImage() {
        return image;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    
    // Setters used by the Board when moving pieces
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    // Abstract method: Every specific piece must define its own rules
    // We pass the grid so the piece can check for collisions
    public abstract boolean isValidMove(int newX, int newY, Piece[][] grid);
}