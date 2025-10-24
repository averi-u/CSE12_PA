/**
 * citation: https://stackoverflow.com/questions/959731/
 *              how-to-replace-a-set-of-tokens-in-a-java-string
 */

import java.util.Arrays;
import java.util.Random;

public abstract class RPSAbstract implements RPSInterface {
    public static final int SEED = 12;
    Random rand = new Random(SEED);
    String [] possibleMoves; //FIXME1:?more than3
    
    private static final String INVALID_INPUT =
    "That is not a valid move. Please try again.";
    private static final String PLAYER_WIN = "You win.";
    private static final String CPU_WIN = "I win.";
    private static final String TIE = "It's a tie.";
    private static final String CPU_MOVE = "I chose %s. ";
    
    public static final int CPU_WIN_OUTCOME = 2;
    public static final String[] DEFAULT_MOVES = {"scissors", "paper", "rock"};
    public static final int MAX_GAMES = 100;
    public static final int MIN_POSSIBLE_MOVES = 3; 
    public static final int NUM_ROUNDS_TO_DISPLAY = 10;
    public static final int PERCENTAGE_RESIZE = 100;
    public static final String QUIT = "q";
    public static final String THANKS = 
        "Thanks for playing!\nOur most recent games were: ";
    public static final String PROMPT_MOVE = 
        "Let's play! What's your move? (Type the move or q to quit)";
    
    public String genCPUMove() {
        // TODO
        int randNum = rand.nextInt(this.possibleMoves.length);
        return this.possibleMoves[randNum];
    }
    
    public int play(String playerMove, String cpuMove) {
        // TODO
        int pIndex = -1; 
        int cIndex = -1; 
        int loop = 0;

        boolean moveM = false;
        for (String move: this.possibleMoves) {
            if (move.equals(playerMove)) {
                moveM = true;
                pIndex = loop; 
            }
            if (move.equals(cpuMove)) {
                cIndex = loop; 
            }
            loop++;
        }
        if (moveM == false) {
            System.out.println(INVALID_INPUT); 
            return -1;
        }

        System.out.print(String.format(CPU_MOVE, cpuMove)); 
        if ((pIndex == 0 && cIndex == this.possibleMoves.length-1)
                || (pIndex == cIndex+1)) {
            System.out.println(CPU_WIN);        
            return 2;
            
        }
        else if ((cIndex == 0 && pIndex == this.possibleMoves.length-1)
                || (pIndex == cIndex-1)) {
            System.out.println(PLAYER_WIN);
            return 1; 
        }else {
            System.out.println(TIE);
            return 0;
        }
      
    }
}

