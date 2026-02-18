package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
 * Tests for the class PitchingStats
 */

public class TestPitchingStats {
    private PitchingStats testPitchingStats;
    
    @BeforeEach
    void runBefore() {
        testPitchingStats = new PitchingStats();
    }

    @Test
    void testConstruct() {
        assertEquals(0, testPitchingStats.getWin());
        assertEquals(0, testPitchingStats.getLoss());
        assertEquals(0, testPitchingStats.getGame());
        assertEquals(0, testPitchingStats.getStarts());
        assertEquals(0, testPitchingStats.getHold());
        assertEquals(0, testPitchingStats.getSave());
        assertEquals(0, testPitchingStats.getInningsPitched());
        assertEquals(0, testPitchingStats.getHit());
        assertEquals(0, testPitchingStats.getHomeRun());
        assertEquals(0, testPitchingStats.getStrikeOut());
        assertEquals(0, testPitchingStats.getBaseOnBalls());
        assertEquals(0, testPitchingStats.getHitByPitch());
        assertEquals(0, testPitchingStats.getIntentionalBaseOnBalls());
        assertEquals(0, testPitchingStats.getRun());
        assertEquals(0, testPitchingStats.getEarnedRun());
        assertEquals(0, testPitchingStats.calculateEarnedRunAverage());
        assertEquals(100, testPitchingStats.calculateEarnedRunAveragePlus(4.2));
        assertEquals(0, testPitchingStats.calculateFieldingIndependentPitching());
        assertEquals(0, testPitchingStats.calculateWalksPlusHitsPerInningsPicthed());
    }

    @Test
    void testCalculateWalksPlusHitsPerInningPicthed() {
        testPitchingStats.addPitchingResult("1B", 0, 0);
        testPitchingStats.addPitchingResult("E", 0, 0);
        testPitchingStats.addPitchingResult("BB", 0, 0);
        testPitchingStats.addPitchingResult("HBP", 0, 0);
        testPitchingStats.addPitchingResult("HR", 3, 4);

        for (int i = 0; i < 4; i++) {
            testPitchingStats.addPitchingResult("SO", 0, 0);
        }
        
        testPitchingStats.addPitchingResult("AO", 0, 0);
        testPitchingStats.addPitchingResult("GO", 0, 0);
        testPitchingStats.addPitchingResult("CS", 0, 0);
        testPitchingStats.addPitchingResult("DP", 0, 0);
        testPitchingStats.addPitchingResult("TP", 0, 0);

        // relevant data now should be: H = 2, BB = 1, IP = 4
        double expectResult = (2.0 + 1.0) / 4;
        assertEquals(expectResult, testPitchingStats.calculateWalksPlusHitsPerInningsPicthed());
    }

    @Test
    void testCalculateEarnedRunAverage() {
        testPitchingStats.addPitchingResult("1B", 0, 0);
        testPitchingStats.addPitchingResult("E", 0, 0);
        testPitchingStats.addPitchingResult("BB", 0, 0);
        testPitchingStats.addPitchingResult("HR", 3, 4);

        for (int i = 0; i < 4; i++) {
            testPitchingStats.addPitchingResult("SO", 0, 0);
        }
        
        testPitchingStats.addPitchingResult("AO", 0, 0);
        testPitchingStats.addPitchingResult("GO", 0, 0);
        testPitchingStats.addPitchingResult("CS", 0, 0);
        testPitchingStats.addPitchingResult("DP", 0, 0);
        testPitchingStats.addPitchingResult("TP", 0, 0);

        // relevant data now should be: ER = 3, IP = 4
        double expectResult = 3.0 / 4 * 9;
        assertEquals(expectResult, testPitchingStats.calculateEarnedRunAverage());
    }
        

    @Test
    void testCalculateEarnedRunAveragePlus() {
        testPitchingStats.addPitchingResult("1B", 0, 0);
        testPitchingStats.addPitchingResult("E", 0, 0);
        testPitchingStats.addPitchingResult("BB", 0, 0);
        testPitchingStats.addPitchingResult("HR", 3, 4);

        for (int i = 0; i < 4; i++) {
            testPitchingStats.addPitchingResult("SO", 0, 0);
        }
        
        testPitchingStats.addPitchingResult("AO", 0, 0);
        testPitchingStats.addPitchingResult("GO", 0, 0);
        testPitchingStats.addPitchingResult("CS", 0, 0);
        testPitchingStats.addPitchingResult("DP", 0, 0);
        testPitchingStats.addPitchingResult("TP", 0, 0);

        // relevant data now should be: ERA = 3 / 4 * 9
        // define leagueERA as 4.2 for now
        double expectedERA = 3.0 / 4 * 9;
        double leagueERA = 4.2;
        double expectResult = 100 * leagueERA / expectedERA;
        assertEquals(expectResult, testPitchingStats.calculateEarnedRunAveragePlus(leagueERA));
    }

    @Test
    void testCalculateFieldingIndependentPitching() {
        testPitchingStats.addPitchingResult("HR", 1, 1);
        testPitchingStats.addPitchingResult("BB", 0, 0);
        testPitchingStats.addPitchingResult("IBB", 0, 0);
        testPitchingStats.addPitchingResult("HBP", 0, 0);
        testPitchingStats.addPitchingResult("SO", 0, 0);
        testPitchingStats.addPitchingResult("SO", 0, 0);
        testPitchingStats.addPitchingResult("SO", 0, 0);
        testPitchingStats.addPitchingResult("SO", 0, 0);
        testPitchingStats.addPitchingResult("AO", 0, 0);
        testPitchingStats.addPitchingResult("AO", 0, 0);
        testPitchingStats.addPitchingResult("GO", 0, 0);
        testPitchingStats.addPitchingResult("GO", 0, 0);
        testPitchingStats.addPitchingResult("GO", 0, 0);
        
        // relevant data now should be: HR = 1, BB = 1, HBP = 1, SO = 4, IP = 3
        double expectResult = (13 * 1 + 3 * (1 + 1) - 2 * 4) / 3.0 + 3.2;
        assertEquals(1, testPitchingStats.getHomeRun());
        assertEquals(1, testPitchingStats.getBaseOnBalls());
        assertEquals(1, testPitchingStats.getHitByPitch());
        assertEquals(3.0, testPitchingStats.getInningsPitched());
        assertEquals(4, testPitchingStats.getStrikeOut());
        assertEquals(expectResult, testPitchingStats.calculateFieldingIndependentPitching());
    }
    
    @Test
    void testAddPitchingResult() {     
        assertEquals(0, testPitchingStats.getWin());
        assertEquals(0, testPitchingStats.getLoss());
        assertEquals(0, testPitchingStats.getGame());
        assertEquals(0, testPitchingStats.getStarts());
        assertEquals(0, testPitchingStats.getHold());
        assertEquals(0, testPitchingStats.getSave());
        
        testPitchingStats.addPitchingResult("W");
        testPitchingStats.addPitchingResult("W");
        testPitchingStats.addPitchingResult("L");
        testPitchingStats.addPitchingResult("H");
        testPitchingStats.addPitchingResult("H");
        testPitchingStats.addPitchingResult("H");
        testPitchingStats.addPitchingResult("SV");
        testPitchingStats.addPitchingResult("G");
        testPitchingStats.addPitchingResult("G");
        testPitchingStats.addPitchingResult("G");
        testPitchingStats.addPitchingResult("GS");

        assertEquals(2, testPitchingStats.getWin());
        assertEquals(1, testPitchingStats.getLoss());
        assertEquals(3, testPitchingStats.getGame());
        assertEquals(1, testPitchingStats.getStarts());
        assertEquals(3, testPitchingStats.getHold());
        assertEquals(1, testPitchingStats.getSave());
    }
}
