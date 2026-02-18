package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import persistence.JsonReader;

/*
 * Tests for the class JsonReader
 */

@ExcludeFromJacocoGeneratedReport
public class TestJsonReader {
    
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            League lg = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testReaderEmptyLeague() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyLeague.json");
        try {
            League lg = reader.read();
            assertEquals("MLB", lg.getName());
            assertEquals(0, lg.numPlayers());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralLeague() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralLeague.json");
        try {
            League lg = reader.read();
            assertEquals("MLB", lg.getName());
            assertEquals(2, lg.numPlayers());
            
            Player p1 = lg.getPlayers().get(0);
            Player p2 = lg.getPlayers().get(1);

            assertEquals("Aaron Judge", p1.getName());
            assertEquals("Yankees", p1.getTeam());
            assertEquals("CF", p1.getPosition());
            assertEquals(0, p1.getBattingStats().getHit());
            assertEquals(0, p1.getBattingStats().getHomeRun());
            assertEquals(0, p1.getBattingStats().getPlateAppearance());

            assertEquals("Yu Darvish", p2.getName());
            assertEquals("Padres", p2.getTeam());
            assertEquals("P", p2.getPosition());
            assertEquals(0, p2.getPitchingStats().getStrikeOut());
            assertEquals(0, p2.getPitchingStats().getHit());
            assertEquals(0, p2.getPitchingStats().getEarnedRun());
            
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
