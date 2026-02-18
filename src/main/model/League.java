package model;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

/*
 * Reppresenting a whole league of the players
 * The league can add/remove players, and get all current players in the league
 * Json also provided to save/load the information of all the players in the league
 */

public class League {
    private String name;
    private List<Player> players;

    public League(String name) {
        this.name = name;
        players = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setName(String newName) {
        name = newName;
    }

    // EFFECT: add new Player to players
    public void addPlayer(Player player) {
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            if (p.getName().equals(player.getName())) {
                EventLog.getInstance().logEvent(new Event("Player" + player.getName() + " already added"));
                return;

            }
            if (p.getName().compareTo(player.getName()) > 0) {
                players.add(i, player);
                break;
            }
        }

        if (!players.contains(player)) {
            players.add(player);
        }

        EventLog.getInstance().logEvent(new Event("Added new player (name/team/position) " + player.getName() + " "
                                                    + player.getTeam() + " " + player.getPosition()));
    }

    // EFFECTS: get the size of players
    public int numPlayers() {
        return players.size();
    }

    // EFFECT: change league info info to Json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("players", playersToJson());
        return json;
    }

    // EFFECT: return players in this league as a JSON array
    private JSONArray playersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Player p: players) {
            jsonArray.put(p.toJson());
        }

        return jsonArray;
    }
}
