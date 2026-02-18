package persistence;

import model.BattingStats;
import model.Event;
import model.EventLog;
import model.League;
import model.PitchingStats;
import model.Player;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

/*
 * Read and load League from a Json file
 */

public class JsonReader {
    private String source;

    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public League read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        EventLog.getInstance().logEvent(new Event("League loaded"));
        return parseLeague(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    //EFFECTS: parse 
    private League parseLeague(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        League lg = new League(name);
        addPlayers(lg, jsonObject);
        return lg;
    }

    // MODIFIES: lg
    // EFFECTS: parses players from JSON object and adds it to League
    private void addPlayers(League lg, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("players");
        for (Object json : jsonArray) {
            JSONObject nextPlayer = (JSONObject) json;
            addPlayer(lg, nextPlayer);
        }
    }

    // MODIFIES: lg
    // EFFECTS: parses Player from JSON object and adds it to League
    private void addPlayer(League lg, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String team = jsonObject.getString("team");
        String position = jsonObject.getString("position");

        JSONObject battingStatsJson = jsonObject.getJSONObject("battingStats");
        JSONObject pitchingStatsJson = jsonObject.getJSONObject("pitchingStats");

        BattingStats battingStats = BattingStats.fromJson(battingStatsJson);
        PitchingStats pitchingStats = PitchingStats.fromJson(pitchingStatsJson);

        Player player = new Player(name, team, position, battingStats, pitchingStats);
        lg.addPlayer(player);
    }

}
