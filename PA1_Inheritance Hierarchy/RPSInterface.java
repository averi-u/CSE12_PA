/**
 * An interface that specifies the functionality of RPS (Rock Paper Scissors)
 */
public interface RPSInterface {
    /**
     * Generates next cpu move
     * @return String representing the move, depending on random int
     */
    public String genCPUMove();

    /**
     * Takes the player move, the CPU move, and determines who wins.
     * @param playerMove - move of the player
     * @param cpuMove - move of the CPU
     * @return -1 for invalid move, 0 for tie, 1 for player win, 2 for cpu win
     */
    public int play(String playerMove, String cpuMove);

    /**
     * Print out the end game stats: moves played and win percentages
     */
    public void end();
}
