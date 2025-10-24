import java.util.Scanner;

public class RPSModified extends RPSAbstract {

    int numPlayerWins;
    int numCPUWins;
    int numRounds;
    int[] numOfTurns;
    String[] winners;

    private static final String OVERALL_STATS_MODIFIED = 
        "Our overall stats are:\nI won: %.2f%%\nYou won: %.2f%%\n";
    private static final String PROMPT_NEXT_MOVE = 
        "Let's continue! What's your next move? (Type the move or q to quit)";
    private static final String CPU_PLAYER_ROUNDS = 
        "Number of turns: %d, Winner: %s\n";
    private static final String CPU_WON_ROUND = "I won this round!";
    private static final String PLAYER_WON_ROUND = "You won this round!";
    private static final String PLAYER_TXT = "Player";
    private static final String CPU_TXT = "CPU";
    

    public RPSModified(String[] possibleMoves){
        // TODO
        this.possibleMoves = possibleMoves;
        this.numOfTurns = new int[MAX_GAMES];
        this.winners = new String[MAX_GAMES];
        this.numPlayerWins = 0; 
        this.numCPUWins = 0;
        this.numRounds = 0;
    }

    public void end() {
        float cpuWinPercent = (float)numCPUWins/
            (float)numRounds * PERCENTAGE_RESIZE;
        float playerWinPercent = (float)numPlayerWins/
            (float)numRounds * PERCENTAGE_RESIZE;
        
        
        System.out.println(THANKS);

        // Get which index to print to
        int printTo = (numRounds < NUM_ROUNDS_TO_DISPLAY) 
        ? 0 : numRounds - NUM_ROUNDS_TO_DISPLAY;

        for (int i = numRounds - 1; i>= printTo; i--) {
            System.out.printf(CPU_PLAYER_ROUNDS, 
                this.numOfTurns[i], this.winners[i]);
        }

        System.out.printf(OVERALL_STATS_MODIFIED, cpuWinPercent, 
            playerWinPercent);
    }

    public static void main(String[] args) {
        String[] moves = new String[args.length];
        if (args.length >= MIN_POSSIBLE_MOVES) {
            for (int i = 0; i < args.length; i++) {
                moves[i] = args[i];
            }
        } else {
            moves = DEFAULT_MOVES;
        }

        RPSModified game = new RPSModified(moves);
        Scanner in = new Scanner(System.in);


        // If player is still playing game or not
        boolean playing = true;

        // TODO: implement game playing loop for modified RPS
        // Refer back to RPS.java if you are stuck

        int t = 0; 
        //int validt = 0;
        int tNumPlayerWins = 0;
        int tNumCPUWins = 0;
        boolean firstR = true;
        while (playing) { //each turn 

            if (firstR) System.out.println(PROMPT_MOVE);
            else System.out.println(PROMPT_NEXT_MOVE);
            
            String playerMove = in.nextLine();
            String cpuMove = game.genCPUMove();

            if(playerMove.equals(QUIT)) {
                game.end();
                playing = false;
                break;
            }

            int r = game.play(playerMove, cpuMove);
            if (r != -1) {
                firstR = false; //inital invalid move can't start a new round.
                t++;
            }

            String winner = ""; String ann = "";
            if (r == 1) {
                if ((tNumPlayerWins >= 1) || (tNumCPUWins >= 1)) {
                    tNumPlayerWins = 0;
                    tNumCPUWins = 0;
                }
                tNumPlayerWins++;
            }
            if (r == 2) {
                if ((tNumPlayerWins >= 1) || (tNumCPUWins >= 1)) {
                    tNumPlayerWins = 0;
                    tNumCPUWins = 0;
                }
                tNumCPUWins++;
            }

            if (r == 0) {
                if (tNumPlayerWins > tNumCPUWins) {
                    winner = PLAYER_TXT;
                    ann = PLAYER_WON_ROUND;
                    game.numPlayerWins++;
                } else if (tNumPlayerWins < tNumCPUWins) {
                    winner = CPU_TXT;
                    ann = CPU_WON_ROUND;
                    game.numCPUWins++;
                }
                else if ((tNumPlayerWins == 0 && tNumCPUWins == 0)) { //FIXME1:?
                    continue;
                }
                game.winners[game.numRounds] = winner;
                game.numOfTurns[game.numRounds] = t;
                System.out.println(ann);

                game.numRounds++;
                //validt = 0;
                t=0;
                tNumCPUWins = 0;
                tNumPlayerWins = 0;
                firstR = true;
            }
            

        }
        
        
        in.close();
    }
}

