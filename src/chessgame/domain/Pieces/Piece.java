package src.chessgame.domain.Pieces;

import src.chessgame.domain.enums.Color;

public abstract class Piece {
    private final Color color;

    public Piece(Color color){
        this.color=color;
    }

    public Color getColor(){
        return color;
    }
}