package src.chessgame.domain;

import src.chessgame.domain.enums.Color;
import src.chessgame.domain.pieces.Piece;
import src.chessgame.domain.pieces.Bishop;
import src.chessgame.domain.pieces.King;
import src.chessgame.domain.pieces.Knight;
import src.chessgame.domain.pieces.Pawn;
import src.chessgame.domain.pieces.Queen;
import src.chessgame.domain.pieces.Rook;


public class Board{
    private final Cell[][] board;

    public Board(){
        board = new Cell[8][8];
        for(int row=0;row<8;row++){
            for(int col=0;col<8;col++){
                board[row][col] = new Cell(row, col);
            }
        }

        setPieces();
    }

    private void setPieces(){

        for(int col=0;col<8;col++){
            board[1][col].setPiece(new Pawn(Color.WHITE));
            board[6][col].setPiece(new Pawn(Color.BLACK));
        }

        board[0][0].setPiece(new Rook(Color.WHITE));
        board[0][7].setPiece(new Rook(Color.WHITE));
        board[7][0].setPiece(new Rook(Color.BLACK));
        board[7][7].setPiece(new Rook(Color.BLACK));

        board[0][1].setPiece(new Knight(Color.WHITE));
        board[0][6].setPiece(new Knight(Color.WHITE));
        board[7][1].setPiece(new Knight(Color.BLACK));
        board[7][6].setPiece(new Knight(Color.BLACK));

        board[0][2].setPiece(new Bishop(Color.WHITE));
        board[0][5].setPiece(new Bishop(Color.WHITE));
        board[7][2].setPiece(new Bishop(Color.BLACK));
        board[7][5].setPiece(new Bishop(Color.BLACK));

        board[0][3].setPiece(new Queen(Color.WHITE));
        board[0][4].setPiece(new King(Color.WHITE));

        board[7][3].setPiece(new Queen(Color.BLACK));
        board[7][4].setPiece(new King(Color.BLACK));
    }

    public Piece getPiece(int row, int col){
        return board[row][col].getPiece();
    }


}