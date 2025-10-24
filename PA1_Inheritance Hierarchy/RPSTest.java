import java.io.*;
import java.util.*;

import static org.junit.Assert.*;
import org.junit.*;

public class RPSTest {
    private RPS rpsGame;
    String[] possibleMoves = { "scissors", "paper", "rock" };

    /* This sets up the test fixture. JUnit invokes this method before
    every testXXX method. The @Before tag tells JUnit to run this method
    before each test */
    @Before
    public void setUp() throws Exception {
        rpsGame = new RPS(possibleMoves);
    }

    /* The @Test tag tells JUnit this is a test to run */
    @Test
    public void playSanity_playerWin() throws IOException {
        System.out.println("Checking play outcomes for player win");

        int outcome = rpsGame.play("paper", "rock");
        assertEquals(1, outcome);
        outcome = rpsGame.play("rock", "scissors");
        assertEquals(1, outcome);
        rpsGame.play("scissors", "paper");
        assertEquals(1, outcome);
    }

    @Test
    public void playSanity_cpuWin() throws IOException {
        System.out.println("Checking play outcomes for CPU win");

        int outcome = rpsGame.play("rock", "paper");
        assertEquals(2, outcome);
        outcome = rpsGame.play("scissors", "rock");
        assertEquals(2, outcome);
        rpsGame.play("paper", "scissors");
        assertEquals(2, outcome);
    }

    @Test
    public void genCPUMoveSanity() throws IOException {
        System.out.println("Checking genCPUmove returns a valid move");

        String move = rpsGame.genCPUMove();
        assertTrue(Arrays.asList(possibleMoves).contains(move));
    }

}
