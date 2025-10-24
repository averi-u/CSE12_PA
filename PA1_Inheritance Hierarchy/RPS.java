import java.util.Scanner;

public class RPS extends RPSAbstract {

    int numPlayerWins;
    int numCPUWins;
    int numTies;
    int numGames;
    String[] playerMoves;
    String[] cpuMoves;

    private static final String OVERALL_STATS =
        "Our overall stats are:\n" + 
        "I won: %.2f%%\nYou won: %.2f%%\nWe tied: %.2f%%\n";
    private static final String CPU_PLAYER_MOVES = "Me: %s, You: %s\n";

    public RPS(String[] possibleMoves) {
        // TODO
        this.possibleMoves = possibleMoves;
        this.playerMoves = new String[MAX_GAMES];
        this.cpuMoves = new String[MAX_GAMES];
        this.numPlayerWins = 0;
        this.numCPUWins = 0;
        this.numTies = 0;
        this.numGames = 0;
    }

    public void end() {
        float cpuWinPercent = (float)numCPUWins/
            (float)numGames * PERCENTAGE_RESIZE;
        float playerWinPercent = (float)numPlayerWins/
            (float)numGames * PERCENTAGE_RESIZE;
        float tiedPercent = (float)numTies/
            (float)numGames * PERCENTAGE_RESIZE;

        System.out.println(THANKS);

        // Get which index to print to
        int printTo = (numGames < NUM_ROUNDS_TO_DISPLAY) 
        ? 0 : numGames - NUM_ROUNDS_TO_DISPLAY;
            
        // Print cpu and player moves
        for (int i = numGames - 1 ; i >= printTo; i--) {
            System.out.printf(CPU_PLAYER_MOVES, this.cpuMoves[i],
                this.playerMoves[i]);   
        }

        System.out.printf(OVERALL_STATS, cpuWinPercent, playerWinPercent,
            tiedPercent);
    }

    /**
     * Main method that reads user input, generates cpu move, and plays game
     * 
     * @param args - arguments passed in from command line in String form
     */
    public static void main(String[] args) {
        // If command line args are provided use those as the possible moves
        String[] moves = new String[args.length];
        if (args.length >= MIN_POSSIBLE_MOVES) {
            for (int i = 0; i < args.length; i++) {
                moves[i] = args[i];
            }
        } else {
            moves = DEFAULT_MOVES;
        }

        // Create new game and scanner
        RPS game = new RPS(moves);
        Scanner in = new Scanner(System.in);
        // If player is still playing game or not
        boolean playing = true;

        // While player does not input "q", play game
        int result = 0;
        while (playing) {

            System.out.println(PROMPT_MOVE);
            String playerMove = in.nextLine();
            // Generate computer's move
            String cpuMove = game.genCPUMove();
            
            // TODO: Check if the player enters q, otherwise play the 
            // round and update the game's variables
            if(playerMove.equals(QUIT)) {
                playing = false;
                break;
            }
            
            game.playerMoves[game.numGames] = playerMove;
            game.cpuMoves[game.numGames] = cpuMove;
            
            
            result = game.play(playerMove, cpuMove);
            if (result != -1 ) game.numGames++;
            
            if (result == 0) game.numTies++;
            else if (result == 1) game.numPlayerWins++;
            else if (result == 2) game.numCPUWins++;
            
        }

        game.end();
        in.close();
    }
}

