package ui;

import java.util.Arrays;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Player;
import model.League;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

/*
 * All of the function of this application are written here
 */
@ExcludeFromJacocoGeneratedReport
public class BaseballApp {
    private Scanner input;
    private Player leagueStats;

    private League league;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/league.json";

    public BaseballApp() {
        input = new Scanner(System.in);
        leagueStats = new Player("League", "League", "League");
        league = new League("temp name");
        league.addPlayer(leagueStats);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runApp();
    }

    public void runApp() {
        Boolean stop = false;
        while (!stop) {
            showMenu();
            String option = input.nextLine();
            if (option.equals("1")) {
                addNewPlayer();
            } else if (option.equals("2")) {
                searchPlayer();
            } else if (option.equals("3")) {
                viewAllPlayers();
            } else if (option.equals("4")) {
                saveLeague();
            } else if (option.equals("5")) {
                loadLeague();
            } else {
                stop = true;
            }
        }
    }

    // REQUIRES:
    // MODIFIES: this
    // EFFECTS: show the main menu for the baseball app
    public void showMenu() {
        System.out.println("\n=== Baseball Stats ===");
        System.out.println("1 -> Add New Player");
        System.out.println("2 -> Search Player");
        System.out.println("3 -> View All Players");
        System.out.println("4 -> Save League to File");
        System.out.println("5 -> Load League from File");
        System.out.println("0 -> Quit");
        System.out.print("Enter choice: ");
    }

    // REQUIRES:
    // MODIFIES: this, players
    // EFFECTS: give a player's information, add add it to the players list if the player
    //          does not already exist
    public void addNewPlayer() {
        String playerName = "";
        String teamName = "";
        String position = "";

        boolean playerExist = false;

        System.out.println("Enter player's name: ");
        playerName = input.nextLine();

        for (Player player: league.getPlayers()) {
            if (player.getName().equals(playerName)) {
                playerExist = true;
            }
        }

        if (playerExist) {
            return;
        }
    
        System.out.println("Enter player's team: ");
        teamName = input.nextLine();
        
        while (!Arrays.asList("P", "C", "1B", "2B", "SS", "3B", "RF", "CF", "LF", "DH").contains(position)) {
            System.out.println("Enter player's position: ");
            position = input.nextLine();
        }
        
        Player player = new Player(playerName, teamName, position);

        league.addPlayer(player);

        System.out.println("Player " + player.getName() + " added!");
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS: give a player's information, add add it to the players list if the player
    //          already exist, show the player menu for next step, otherwise print error message
    public void searchPlayer() {
        System.out.println("Enter player's name: ");
        String name = input.nextLine();
        showSearchPlayerMenu();

        for (Player player: league.getPlayers()) {
            if (player.getName().equals(name)) {
                String option = input.nextLine();
                if (option.equals("1")) {
                    printBattingStats(player);
                } else if (option.equals("2")) {
                    printPitchingStats(player);
                } else if (option.equals("3")) {
                    addBattingStats(player);
                } else {
                    addPitchingStats(player);
                }
                return;
            }
        }
        System.out.println("Cannot find the player");
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS: display the sub menu for a selected player
    public void showSearchPlayerMenu() {
        System.out.println("1 -> Check Player Batting Stats");
        System.out.println("2 -> Check Player Pitching Stats");
        System.out.println("3 -> Add New Batting Result");
        System.out.println("4 -> Add New Pitching Result");
    }

    // REQUIRES: player is not null
    // MODIFIES:
    // EFFECTS: print some of the player's batting stats in a table
    public void printBattingStats(Player player) {
        System.out.println("PA\tAB\tR\tH\tHR\tRBI\tBB\tHBP\tIBB\tSO\tSB\tAVG\tOBP\tSLG\tOPS\tOPS+");
        int pa = player.getBattingStats().getPlateAppearance();
        int ab = player.getBattingStats().getAtBat();
        int r = player.getBattingStats().getRun();
        int h = player.getBattingStats().getHit();
        int hr = player.getBattingStats().getHomeRun();
        int rbi = player.getBattingStats().getRunBattedIn();
        int bb = player.getBattingStats().getBaseOnBalls();
        int hbp = player.getBattingStats().getHitByPitch();
        int ibb = player.getBattingStats().getIntentionalBaseOnBalls();
        int so = player.getBattingStats().getStrikeOut();
        int sb = player.getBattingStats().getStolenBase();
        double avg = Math.round(1000.0 * player.getBattingStats().calculateBattingAverage()) / 1000.0;
        double obp = Math.round(1000.0 * player.getBattingStats().calculateOnBasePercentage()) / 1000.0;
        double slg = Math.round(1000.0 * player.getBattingStats().calculateSluggingPercentage()) / 1000.0;
        double ops = Math.round(1000.0 * player.getBattingStats().calculateOnBasePlusSlugging()) / 1000.0;
        double leagueOPS = leagueStats.getBattingStats().calculateOnBasePlusSlugging();
        double opsPlus = Math.round(10.0 * player.getBattingStats().calculateOnBasePlusSluggingPlus(leagueOPS)) / 10.0;
        System.out.println(pa + "\t" + ab + "\t" + r + "\t" + h + "\t" + hr + "\t" + rbi + "\t" + bb + "\t" + hbp
                              + "\t" + ibb + "\t" + so + "\t" + sb + "\t" + avg + "\t" + obp + "\t" + slg + "\t"
                              + ops + "\t" + opsPlus);
    }

    // REQUIRES: player is not null
    // MODIFIES:
    // EFFECTS: print some of the player's pitching stats in a table
    public void printPitchingStats(Player player) {
        System.out.println("W\tL\tG\tGS\tHLD\tSV\tIP\tH\tHR\tSO\tBB\tHBP\tR\tER\tERA\tFIP\tERA+");
        int w = player.getPitchingStats().getWin();
        int l = player.getPitchingStats().getLoss();
        int g = player.getPitchingStats().getGame();
        int gs = player.getPitchingStats().getStarts();
        int hld = player.getPitchingStats().getHold();
        int sv = player.getPitchingStats().getSave();
        double ip = Math.round(100.0 * player.getPitchingStats().getInningsPitched()) / 100.0;
        int h = player.getPitchingStats().getHit();
        int hr = player.getPitchingStats().getHomeRun();
        int so = player.getPitchingStats().getStrikeOut();
        int bb = player.getPitchingStats().getBaseOnBalls();
        int hbp = player.getPitchingStats().getHitByPitch();
        int r = player.getPitchingStats().getRun();
        int er = player.getPitchingStats().getEarnedRun();
        double era = Math.round(100 * player.getPitchingStats().calculateEarnedRunAverage()) / 100.0;
        double fip = Math.round(100 * player.getPitchingStats().calculateFieldingIndependentPitching()) / 100.0;
        double leagueERA = leagueStats.getPitchingStats().calculateEarnedRunAverage();
        double eraPlus = Math.round(10.0 * player.getPitchingStats().calculateEarnedRunAveragePlus(leagueERA)) / 10.0;
        System.out.println(w + "\t" + l + "\t" + g + "\t" + gs + "\t" + hld + "\t" + sv + "\t" + ip + "\t" + h
                             + "\t" + hr + "\t" + so + "\t" + bb + "\t" + hbp + "\t" + r + "\t" + er + "\t"
                             + era + "\t" + fip + "\t" + eraPlus);
    }

    // REQUIRES: player is not null, result inputted is valid (one of the possible situation in baseball)
    // MODIFIES:
    // EFFECTS: add a new batting result and update it to the player's and the whole league's record
    public void addBattingStats(Player player) {
        System.out.println("Enter player's batting result: ");
        String result = input.nextLine();
        if (Arrays.asList("SB", "CS", "Run").contains(result)) {
            player.addBattinngResult(result);
            leagueStats.addBattinngResult(result);
        } else {
            System.out.println("Enter player's RBI in this PA: ");
            int rbi = input.nextInt();
            player.addBattinngResult(result, rbi);
            leagueStats.addBattinngResult(result, rbi);
        }

    }

    // REQUIRES: player is not null, result inputted is valid (one of the possible situation in baseball)
    // MODIFIES:
    // EFFECTS: add a new pitching result and update it to the player's and the whole league's record
    public void addPitchingStats(Player player) {
        System.out.println("Enter player's pitching result: ");
        String result = input.nextLine();
        if (Arrays.asList("W", "L", "H", "SV", "G", "GS").contains(result)) {
            player.addPitchingResult(result);
            leagueStats.addPitchingResult(result);
        } else {
            System.out.println("Enter the earned run allowed in this PA: ");
            int er = input.nextInt();
            System.out.println("Enter the run allowed in this PA: ");
            int r = input.nextInt();
            player.addPitchingResult(result, er, r);
            leagueStats.addPitchingResult(result, er, r);
        }
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS: print the name, team, position of all players in the list
    public void viewAllPlayers() {
        System.out.println("Name\tTeam\tPos");
        for (Player player: league.getPlayers()) {
            if (player.getName().equals("League")) {
                continue;
            }
            System.out.println(player.getName() + "\t" + player.getTeam() + "\t" + player.getPosition());
        } 
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS: save the data to "./data/workroom.json"
    private void saveLeague() {
        System.out.println("Enter the name of the league: ");
        String name = input.nextLine();
        league.setName(name);
        try {
            jsonWriter.open();
            jsonWriter.write(league);
            jsonWriter.close();
            System.out.println("Saved " + league.getName() + " to" + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // REQUIRES:
    // MODIFIES:
    // EFFECTS: load the data from "./data/workroom.json"
    private void loadLeague() {
        try {
            league = jsonReader.read();
            System.out.println("Loaded " + league.getName() + " from" + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read to file: " + JSON_STORE);
        }
    }
}
