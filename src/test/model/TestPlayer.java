package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
 * Tests for the class Player
 */

public class TestPlayer {
    private Player testPlayer;

    private BattingStats testBattingStats = new BattingStats();
    private PitchingStats testPitchingStats = new PitchingStats();
    
    @BeforeEach
    void runBefore() {
        testPlayer = new Player("Mookie Betts", "Red Sox", "SS", testBattingStats, testPitchingStats);
    }

    @Test
    void testConstruct() {
        assertEquals("Mookie Betts", testPlayer.getName());
        assertEquals("Red Sox", testPlayer.getTeam());
        assertEquals("SS", testPlayer.getPosition());
        assertEquals(testBattingStats, testPlayer.getBattingStats());
        assertEquals(testPitchingStats, testPlayer.getPitchingStats());
    }

    @Test
    void testChangePlayerName() {
        testPlayer.changePlayerName("Shohei Ohtani");
        assertEquals("Shohei Ohtani", testPlayer.getName());
    }

    @Test
    void testChangeTeamName() {
        testPlayer.changeTeamName("Dodgers");
        assertEquals("Dodgers", testPlayer.getTeam());
    }

    @Test
    void testChangePosition() {
        testPlayer.changePosition("RF");
        assertEquals("RF", testPlayer.getPosition());
    }

    @Test
    void testAddResult() {
        assertEquals(0, testPlayer.getBattingStats().getHit());
        assertEquals(0, testPlayer.getBattingStats().getRunBattedIn());
        testPlayer.addBattinngResult("1B", 1);
        assertEquals(1, testPlayer.getBattingStats().getHit());
        assertEquals(1, testPlayer.getBattingStats().getRunBattedIn());
        
        assertEquals(0, testPlayer.getBattingStats().getStolenBase());
        testPlayer.addBattinngResult("SB");
        assertEquals(1, testPlayer.getBattingStats().getStolenBase());

        assertEquals(0, testPlayer.getPitchingStats().getHomeRun());
        assertEquals(0, testPlayer.getPitchingStats().getEarnedRun());
        assertEquals(0, testPlayer.getPitchingStats().getRun());
        testPlayer.addPitchingResult("HR", 2, 3);
        assertEquals(1, testPlayer.getPitchingStats().getHomeRun());
        assertEquals(2, testPlayer.getPitchingStats().getEarnedRun());
        assertEquals(3, testPlayer.getPitchingStats().getRun());
        
        assertEquals(0, testPlayer.getPitchingStats().getWin());
        testPlayer.addPitchingResult("W");
        assertEquals(1, testPlayer.getPitchingStats().getWin());
    }
}
