package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import persistence.JsonReader;
import persistence.JsonWriter;

/*
 * Tests for the class JsonWriter
 */

@ExcludeFromJacocoGeneratedReport
public class TestJsonWriterTest {
    League lg;
    Player p1;
    Player p2;

    @BeforeEach
    void runBefore() {
        lg = new League("MLB");
        p1 = new Player("Aaron Judge", "Yankees", "OF");
        p2 = new Player("Yu Darvish", "Padres", "P");
    }
    
    @Test
    void testWriterInvalidFile() {
        JsonWriter writer = new JsonWriter("./data/my\\0illegal:fileName.json");
        try {
            writer.open();
            fail("IOException expected");
        } catch (IOException e) {
            //expected
        }
    }

    @Test
    void testWriterEmptyLeague() {
        JsonWriter writer = new JsonWriter("./data/testWriterEmptyLeague.json");
        try {
            writer.open();
            writer.write(lg);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyLeague.json");
            lg = reader.read();
            assertEquals("MLB", lg.getName());
            assertEquals(0, lg.numPlayers());
        }  catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralLeague() {
        JsonWriter writer = new JsonWriter("./data/testWriterGeneralLeague.json");
        try {
            lg.addPlayer(p1);
            lg.addPlayer(p1);
            lg.addPlayer(p2);

            writer.open();
            writer.write(lg);
            writer.close();
            
            assertEquals("MLB", lg.getName());
            assertEquals(2, lg.numPlayers());
            assertEquals(p1, lg.getPlayers().get(0));
            assertEquals(p2, lg.getPlayers().get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralLeagueStats() {
        JsonWriter writer = new JsonWriter("./data/testWriterGeneralLeague.json");
        try {
            League lg = new League("MLB");
            
            p1.addBattinngResult("1B", 1);
            p1.addBattinngResult("SO", 0);
            
            p2.addPitchingResult("SO", 0, 0);
            p2.addPitchingResult("HR", 2, 1);
            
            lg.addPlayer(p1);
            lg.addPlayer(p2);

            writer.open();
            writer.write(lg);
            writer.close();

            assertEquals("MLB", lg.getName());
            assertEquals(2, lg.numPlayers());
            assertEquals(p1, lg.getPlayers().get(0));
            assertEquals(p2, lg.getPlayers().get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    } 
}
