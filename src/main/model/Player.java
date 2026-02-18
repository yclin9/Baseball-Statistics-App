package model;

import org.json.JSONObject;

/*
 * Storing the following informations for a single player
 * name, team, position: stored by String
 * batting stats: stored by BattingStats
 * pitching stats: stored by PitchingStats
 * 
 * Provides methods that can modify the player's information
 */

public class Player {
    private String name;
    private String team;
    private String position;
    private BattingStats battingStats;
    private PitchingStats pitchingStats;
    
    public Player(String name, String team, String position) {
        this.name = name;
        this.team = team;
        this.position = position;
        battingStats = new BattingStats();
        pitchingStats = new PitchingStats();
    }
    
    public Player(String name, String team, String position,
                  BattingStats battingStats, PitchingStats pitchingStats) {
        this.name = name;
        this.team = team;
        this.position = position;
        this.battingStats = battingStats;
        this.pitchingStats = pitchingStats;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public String getPosition() {
        return position;
    }

    public BattingStats getBattingStats() {
        return battingStats;
    }

    public PitchingStats getPitchingStats() {
        return pitchingStats;
    }

    public void changePlayerName(String newPlayerName) {
        EventLog.getInstance().logEvent(new Event("Player's name changed from " + name + " to " + newPlayerName));

        name = newPlayerName;
    }

    public void changeTeamName(String newTeamName) {
        EventLog.getInstance().logEvent(new Event("Player " + name + " changed team from "
                                                    + team + " to " + newTeamName));

        team = newTeamName;
    }

    public void changePosition(String newPosition) {
        EventLog.getInstance().logEvent(new Event("Player " + name + " changed position from "
                                                    + position + " to " + newPosition));
        position = newPosition;
    }

    // REQUIRES: result must be one of "SB", "CS", "Run"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result
    public void addBattinngResult(String result) {
        this.getBattingStats().addBattinngResult(result);

        EventLog.getInstance().logEvent(new Event("Added player " + name + "'s new batting result: " + result));
    }

    // REQUIRES: result must be one of "1B", "2B", "3B", "HR", "GO", "AO", "SO", "BB", "IBB", "HBP", "SF", "SH"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result and runBattedIn (RBI)
    public void addBattinngResult(String result, int runBattedIn) {
        this.getBattingStats().addBattinngResult(result, runBattedIn);

        EventLog.getInstance().logEvent(new Event("Added player " + name + "'s new batting result: " + result + " with "
                                                    + String.valueOf(runBattedIn) + " RBI"));
    }
    

    // REQUIRES: result must be one of "W", "L", "H", "SV", "G", "GS"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result
    public void addPitchingResult(String result) {
        this.getPitchingStats().addPitchingResult(result);

        EventLog.getInstance().logEvent(new Event("Added player " + name + "'s new pitching result: " + result));
    }

    // REQUIRES: result must be one of "1B", "2B", "3B", "HR", "GO", "AO", "DP", "TP",
    //                                 "CS", "SO", "BB", "IBB", "HBP", "E"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result, earnedRun, and run
    public void addPitchingResult(String result, int earnedRun, int run) {
        this.getPitchingStats().addPitchingResult(result, earnedRun, run);

        EventLog.getInstance().logEvent(new Event("Added player " + name + "'s new batting result: " + result + " with "
                                                + String.valueOf(run) + " R and " + String.valueOf(earnedRun) + "ER"));
    }

    // EFFECT: change player's info to Json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("team", team);
        json.put("position", position);
        json.put("battingStats", battingStats.toJson());
        json.put("pitchingStats", pitchingStats.toJson());
        return json;
    }
}
