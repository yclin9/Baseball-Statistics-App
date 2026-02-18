package model;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;

/*
 * Tests for the class League
 */

public class TestLeague {
    League league;
    Player player1;
    Player player2;
    Player player3;
    Player player4;

    @BeforeEach
    public void runBefore() {
        league = new League("MLB");
        player1 = new Player("Aaron Judge", "Yankees", "CF");
        player2 = new Player("Manny Machado", "Padres", "3B");
        player3 = new Player("Mookie Betts", "Dodgers", "SS");
        player4 = new Player("Yu Darvish", "Padres", "P");
    }

    @Test
    public void testConstructors() {
        assertEquals("MLB", league.getName());
        assertEquals(0, league.getPlayers().size());
    }

    @Test
    public void testSetName() {
        assertEquals("MLB", league.getName());
        league.setName("CPBL");
        assertEquals("CPBL", league.getName());
    }

    @Test
    public void testAddPlayers() {
        assertEquals(0, league.getPlayers().size());

        league.addPlayer(player2);
        league.addPlayer(player2);
        league.addPlayer(new Player("Manny Machado", "test", "test"));
        league.addPlayer(player3);
        league.addPlayer(player1);
        league.addPlayer(player4);

        assertEquals(4, league.getPlayers().size());

        assertEquals(player1, league.getPlayers().get(0));
        assertEquals(player2, league.getPlayers().get(1));
        assertEquals(player3, league.getPlayers().get(2));
        assertEquals(player4, league.getPlayers().get(3));
    }
}
