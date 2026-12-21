package src.chessgame.domain;

import src.chessgame.domain.enums.GameStatus;

public class Game {

    private final Board board;
    private GameStatus gameStatus;
    private final Player player1;
    private final Player player2;

    public Game(Player player1, Player player2){
        this.player1=player1;
        this.player2=player2;
        this.board=new Board();
        this.gameStatus=GameStatus.IN_PROGRESS;
    }

    public GameStatus getGameStatus(){
        return gameStatus;
    }
    
}
