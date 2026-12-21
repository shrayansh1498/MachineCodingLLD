package src.chessgame.domain;


public class Board{
    private final Cell[][] board;

    public Board(){
        board = new Cell[8][8];
        for(int row=0;row<8;row++){
            for(int col=0;col<8;col++){
                board[i][j] = new Cell(row, col);
            }
        }
    }
}