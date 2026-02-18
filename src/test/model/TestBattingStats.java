package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
 * Tests for the class BattingStats
 */

public class TestBattingStats {
    private BattingStats testBattingStats;
    
    @BeforeEach
    void runBefore() {
        testBattingStats = new BattingStats();
    }

    @Test
    void sampleTest() {
        assertEquals(0, testBattingStats.getPlateAppearance());
        assertEquals(0, testBattingStats.getAtBat());
        assertEquals(0, testBattingStats.getRun());
        assertEquals(0, testBattingStats.getHit());
        assertEquals(0, testBattingStats.getOneBaseHit());
        assertEquals(0, testBattingStats.getTwoBaseHit());
        assertEquals(0, testBattingStats.getThreeBaseHit());
        assertEquals(0, testBattingStats.getHomeRun());
        assertEquals(0, testBattingStats.getRunBattedIn());
        assertEquals(0, testBattingStats.getSacrificeFly());
        assertEquals(0, testBattingStats.getSacrificeHit());
        assertEquals(0, testBattingStats.getBaseOnBalls());
        assertEquals(0, testBattingStats.getHitByPitch());
        assertEquals(0, testBattingStats.getIntentionalBaseOnBalls());
        assertEquals(0, testBattingStats.getStrikeOut());
        assertEquals(0, testBattingStats.getStolenBase());
        assertEquals(0, testBattingStats.getCaughtStealing());
        
        assertEquals(0, testBattingStats.calculateBattingAverage());
        assertEquals(0, testBattingStats.calculateOnBasePercentage());
        assertEquals(0, testBattingStats.calculateOnBasePlusSlugging());
        assertEquals(100, testBattingStats.calculateOnBasePlusSluggingPlus(0));
        assertEquals(0, testBattingStats.calculateSluggingPercentage());
    }

    @Test
    void testCalculateBattingAverage() {
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("3B", 1);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("GO", 0);
        testBattingStats.addBattinngResult("AO", 0);

        // relevant data now should be: H = 2, AB = 5
        double expectedResult = 2 / 5;
        assertEquals(2, testBattingStats.getHit());
        // assertEquals(5, testBattingStats.getAtBat());
        assertEquals(1, testBattingStats.getBaseOnBalls());
        assertEquals(6, testBattingStats.getPlateAppearance());
        assertEquals(expectedResult, testBattingStats.calculateBattingAverage());
    }

    @Test
    void testCalculateOnBasePercentage() {
        testBattingStats.addBattinngResult("2B", 0);
        testBattingStats.addBattinngResult("HBP", 1);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("GO", 0);
        testBattingStats.addBattinngResult("AO", 0);

        // relevant data now should be: H = 1, BB+HBP = 2, AB = 6
        double expectedResult = (1 + 2) / 6;
        assertEquals(expectedResult, testBattingStats.calculateOnBasePercentage());
    }

    @Test
    void testCalculateSluggingPercentage() {
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("2B", 0);
        testBattingStats.addBattinngResult("HR", 2);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("IBB", 0);
        testBattingStats.addBattinngResult("SF", 0);
        testBattingStats.addBattinngResult("SH", 0);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("GO", 0);
        testBattingStats.addBattinngResult("AO", 0);

        // relevant data now should be: 1B = 2, 2B = 1, 3B = 0, HR = 1, AB = 7
        double expectedResult = (1 * 2 + 2 * 1 + 3 * 0 + 4 * 1) / 7;
        assertEquals(4, testBattingStats.getHit());
        assertEquals(1, testBattingStats.getTwoBaseHit());
        assertEquals(0, testBattingStats.getThreeBaseHit());
        assertEquals(1, testBattingStats.getHomeRun());
        assertEquals(7, testBattingStats.getAtBat());
        assertEquals(expectedResult, testBattingStats.calculateSluggingPercentage());
    }

    @Test
    void testCalculateOnBasePlusSlugging() {
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("2B", 0);
        testBattingStats.addBattinngResult("HR", 2);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("GO", 0);
        testBattingStats.addBattinngResult("AO", 0);

        // relevant data now should be: 1B = 2, 2B = 1, 3B = 0, HR = 1, BB = 2, AB = 8, PA = 10
        double expectedResult = (4 + 2) / 10 + (1 * 2 + 2 * 1 + 3 * 0 + 4 * 1) / 8;
        assertEquals(expectedResult, testBattingStats.calculateOnBasePlusSlugging());
    }

    @Test
    void testCalculateOnBasePlusSluggingPlus() {
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("1B", 0);
        testBattingStats.addBattinngResult("2B", 0);
        testBattingStats.addBattinngResult("HR", 2);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("BB", 1);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("SO", 0);
        testBattingStats.addBattinngResult("GO", 0);
        testBattingStats.addBattinngResult("AO", 0);

        // relevant data now should be: OPS = (4 + 2) / 10 + (1 * 2 + 2 * 1 + 3 * 0 + 4 * 1) / 8
        // define leagueOPS as 0.72 for now
        double expectedOPS = (4 + 2) / 10 + (1 * 2 + 2 * 1 + 3 * 0 + 4 * 1) / 8;
        double leagueOPS = 0.72;
        double expectedResult = 100 * expectedOPS / leagueOPS;
        assertEquals(expectedResult, testBattingStats.calculateOnBasePlusSluggingPlus(leagueOPS));
    }

    @Test
    void testAddBattinngResult() {
        assertEquals(0, testBattingStats.getStolenBase());
        assertEquals(0, testBattingStats.getCaughtStealing());
        assertEquals(0, testBattingStats.getRun());

        testBattingStats.addBattinngResult("SB");
        testBattingStats.addBattinngResult("CS");
        testBattingStats.addBattinngResult("CS");
        testBattingStats.addBattinngResult("CS");
        testBattingStats.addBattinngResult("Run");
        testBattingStats.addBattinngResult("Run");
        
        assertEquals(1, testBattingStats.getStolenBase());
        assertEquals(3, testBattingStats.getCaughtStealing());
        assertEquals(2, testBattingStats.getRun());
    }
}
