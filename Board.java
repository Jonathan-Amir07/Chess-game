package chess.game.model;

import chess.game.view.Tile;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;

public class Board {

    private final Piece[][] pieceGrid = new Piece[8][8];
    private final Tile[][] grid = new Tile[8][8];
    private final Pane root = new Pane();

    private Piece selectedPiece = null;
    private int selectedX = -1;
    private int selectedY = -1;
    private boolean isWhiteTurn = true; 

    public Board() {
        root.setPrefSize(8 * Tile.TILE_SIZE, 8 * Tile.TILE_SIZE);

        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                boolean isLight = (x + y) % 2 == 0;
                Tile tile = new Tile(isLight, x, y);
                
                final int finalX = x;
                final int finalY = y;
                tile.setOnMouseClicked(e -> handleClick(finalX, finalY));

                grid[x][y] = tile;
                root.getChildren().add(tile);
            }
        }
        
        spawnPieces();
    }

    private void spawnPieces() {
        // Place Rooks
        placePiece(new Rook(PieceColor.BLACK, 0, 0), 0, 0);
        placePiece(new Rook(PieceColor.BLACK, 7, 0), 7, 0);
        placePiece(new Rook(PieceColor.WHITE, 0, 7), 0, 7);
        placePiece(new Rook(PieceColor.WHITE, 7, 7), 7, 7);
        
        // Place Knights
        placePiece(new Knight(PieceColor.BLACK, 1, 0), 1, 0);
        placePiece(new Knight(PieceColor.BLACK, 6, 0), 6, 0);
        placePiece(new Knight(PieceColor.WHITE, 1, 7), 1, 7);
        placePiece(new Knight(PieceColor.WHITE, 6, 7), 6, 7);

        // Place Bishops
        placePiece(new Bishop(PieceColor.BLACK, 2, 0), 2, 0);
        placePiece(new Bishop(PieceColor.BLACK, 5, 0), 5, 0);
        placePiece(new Bishop(PieceColor.WHITE, 2, 7), 2, 7);
        placePiece(new Bishop(PieceColor.WHITE, 5, 7), 5, 7);
        
        // Place Queens
        placePiece(new Queen(PieceColor.BLACK, 3, 0), 3, 0);
        placePiece(new Queen(PieceColor.WHITE, 3, 7), 3, 7);

        // Place Kings
        placePiece(new King(PieceColor.BLACK, 4, 0), 4, 0);
        placePiece(new King(PieceColor.WHITE, 4, 7), 4, 7);

        // Place Pawns
        for (int i = 0; i < 8; i++) {
            placePiece(new Pawn(PieceColor.BLACK, i, 1), i, 1);
            placePiece(new Pawn(PieceColor.WHITE, i, 6), i, 6);
        }
    }

    private void placePiece(Piece piece, int x, int y) {
        piece.setX(x);
        piece.setY(y);
        
        pieceGrid[x][y] = piece;
        grid[x][y].setPiece(piece);
    }

    private void handleClick(int x, int y) {
        if (selectedPiece == null) {
            Piece piece = pieceGrid[x][y];
            
            if (piece != null) {
                if (isWhiteTurn && piece.getColor() == PieceColor.BLACK) return;
                if (!isWhiteTurn && piece.getColor() == PieceColor.WHITE) return;
                
                selectPiece(x, y, piece);
            }
        } 
        else {
            Piece target = pieceGrid[x][y];

            // Friendly Fire: Switch selection
            if (target != null && target.getColor() == selectedPiece.getColor()) {
                grid[selectedX][selectedY].toggleHighlight(false);
                selectPiece(x, y, target);
                return;
            }

            if (selectedPiece.isValidMove(x, y, pieceGrid)) {
                movePiece(selectedX, selectedY, x, y);
                
                isWhiteTurn = !isWhiteTurn;
                System.out.println("Turn: " + (isWhiteTurn ? "White" : "Black"));
                
                grid[selectedX][selectedY].toggleHighlight(false);
                selectedPiece = null;
                selectedX = -1;
                selectedY = -1;
            } else {
                grid[selectedX][selectedY].toggleHighlight(false);
                selectedPiece = null;
                selectedX = -1;
                selectedY = -1;
            }
        }
    }

    private void selectPiece(int x, int y, Piece piece) {
        selectedPiece = piece;
        selectedX = x;
        selectedY = y;
        grid[x][y].toggleHighlight(true);
    }

    public void movePiece(int oldX, int oldY, int newX, int newY) {
        Piece piece = pieceGrid[oldX][oldY];

        // 1. Update Data Model
        pieceGrid[oldX][oldY] = null; 
        pieceGrid[newX][newY] = piece; 
        
        // 2. Update Piece Internals
        piece.setX(newX); 
        piece.setY(newY); 
        
        // 3. Update View
        grid[oldX][oldY].setPiece(null);   
        grid[newX][newY].setPiece(piece);  
    }

    public Parent getView() {
        return root;
    }
}