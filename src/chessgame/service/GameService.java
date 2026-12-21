package src.chessgame.service;

import src.chessgame.domain.Cell;
import src.chessgame.domain.Game;
import src.chessgame.domain.Player;

public class GameService {

    public Game initialiizeGame(Player player1, Player player2){
        Game game = new Game(player1, player2);
        return game;
    }

    public void makeMove(Player player, Cell source, Cell destination){
        
    }

    
}
