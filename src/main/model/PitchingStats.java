package model;

import java.util.Arrays;
import java.util.List;

import org.json.JSONObject;

/*
 * Recording the pitching results for the player.
 * Provides methods that can calculate performance metric like ERA, WHIP, ERA+.
 */

public class PitchingStats {
    
    private int win; 
    private int loss;
    private int game;
    private int starts;
    private int hold;
    private int save;
    private double outsPitched;
    private int hit;
    private int homeRun;
    private int strikeOut;
    private int baseOnBalls;
    private int hitByPitch;
    private int intentionalBaseOnBalls;
    private int run;
    private int earnedRun;

    public PitchingStats() {
        win = 0; 
        loss = 0;
        game = 0;
        starts = 0;
        hold = 0;
        save = 0;
        outsPitched = 0.0;
        hit = 0;
        homeRun = 0;
        strikeOut = 0;
        baseOnBalls = 0;
        hitByPitch = 0;
        intentionalBaseOnBalls = 0;
        run = 0;
        earnedRun = 0;
    }

    public int getWin() {
        return win;
    }

    public int getLoss() {
        return loss;
    }

    public int getGame() {
        return game;
    }

    public int getStarts() {
        return starts;
    }

    public int getHold() {
        return hold;
    }

    public int getSave() {
        return save;
    }

    
    // REQUIRES:
    // MODIFIES: 
    // EFFECTS: return the innings picthed = outsPitched / 3.0
    public double getInningsPitched() {
        return outsPitched / 3.0;
    }

    public int getHit() {
        return hit;
    }

    public int getHomeRun() {
        return homeRun;
    }

    public int getStrikeOut() {
        return strikeOut;
    }

    public int getBaseOnBalls() {
        return baseOnBalls;
    }

    public int getHitByPitch() {
        return hitByPitch;
    }

    public int getIntentionalBaseOnBalls() {
        return intentionalBaseOnBalls;
    }

    public int getRun() {
        return run;
    }

    public int getEarnedRun() {
        return earnedRun;
    }

    // REQUIRES: inningsPitched > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the pitcher's Walks Plus Hits Per Inning Pitched (WHIP)
    //          WHIP = (baseOnBalls + hit)  / inningPitched
    public double calculateWalksPlusHitsPerInningsPicthed() {
        double walkPlusHitsPerInningsPitched = 0.0;
        if (getInningsPitched() > 0) {
            walkPlusHitsPerInningsPitched = (baseOnBalls + hit) / getInningsPitched();
        }
        return walkPlusHitsPerInningsPitched;
    }

    // REQUIRES: inningsPitched > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the pitcher's Earned Run Average (ERA) = (earnedRun * 9) / inningsPitched
    public double calculateEarnedRunAverage() {
        double earnedRunAverage = 0.0;
        if (getInningsPitched() > 0) {
            earnedRunAverage = (earnedRun * 9) / getInningsPitched();
        }
        
        return earnedRunAverage;
    }

    // REQUIRES: leagueERA > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the pitcher's Adjust ERA+ = 100 * leagueERA / ERA
    public double calculateEarnedRunAveragePlus(double leagueERA) {
        double earnedRunAveragePlus = 100;
        if (calculateEarnedRunAverage() > 0) {
            earnedRunAveragePlus = 100 * leagueERA / calculateEarnedRunAverage();
        }
        
        return earnedRunAveragePlus;
    }

    // REQUIRES: inningsPitched > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the picther's Fielding Independent Pitching (FIP)
    //          FIP = (13*HR + 3*(BB+HBP) - 2*SO) / inningsPitched + 3.2;
    public double calculateFieldingIndependentPitching() {
        double fieldingIndependentPitching = 0.0;
        if (getInningsPitched() > 0) {
            fieldingIndependentPitching = (13 * homeRun + 3 * (baseOnBalls + hitByPitch) - 2 * strikeOut)
                                            / getInningsPitched() + 3.2;
        }
        return fieldingIndependentPitching;
    }

    // REQUIRES: result must be one of "W", "L", "H", "SV", "G", "GS"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result
    public void addPitchingResult(String result) {
        if (result.equals("W")) {
            win++;
        } else if (result.equals("L")) {
            loss++;
        } else if (result.equals("H")) {
            hold++;
        } else if (result.equals("SV")) {
            save++;
        } else if (result.equals("G")) {
            game++;
        } else {
            starts++;
        }
    }

    // REQUIRES: result must be one of "1B", "2B", "3B", "HR", "GO", "AO", "DP", "TP",
    //                                 "CS", "SO", "BB", "IBB", "HBP", "E"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result, earnedRun, and run
    public void addPitchingResult(String result, int earnedRun, int run) {
        this.run += run;
        this.earnedRun += earnedRun;
        List<String> outResult = Arrays.asList("GO", "AO", "DP", "TP", "CS", "SO");
        List<String> hitResult = Arrays.asList("1B", "2B", "3B", "HR");
        List<String> walkResult = Arrays.asList("BB", "IBB", "HBP");
        if (outResult.contains(result)) {
            addOutResult(result);
        } else if (hitResult.contains(result)) {
            addHitResult(result);
        } else if (walkResult.contains(result)) {
            addWalkResult(result);
        }
    }

    // REQUIRES: result must be one of "GO", "AO", "DP", "TP", "CS", "SO"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the out result
    private void addOutResult(String result) {
        outsPitched++;
        if (result.equals("DP")) {
            outsPitched++;
        } else if (result.equals("TP")) {
            outsPitched += 2;
        } else if (result.equals("SO")) {
            strikeOut++;
        }
    }

    // REQUIRES: result must be one of "BB", "IBB", "HBP"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the walk result
    private void addHitResult(String result) {
        hit++;
        if (result.equals("HR")) {
            homeRun++;
        }
    }

    // REQUIRES: result must be one of "GO", "AO", "DP", "TP", "CS", "SO"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the out result
    private void addWalkResult(String result) {
        if (result.equals("BB")) {
            baseOnBalls++;
        } else if (result.equals("HBP")) {
            hitByPitch++;
        } else {
            intentionalBaseOnBalls++;
        }
    }
    
    // EFFECT: change pitching stats info to Json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("W", win);
        json.put("L", loss);
        json.put("G", game);
        json.put("GS", starts);
        json.put("HLD", hold);
        json.put("SV", save);
        json.put("outsPitched", outsPitched);
        json.put("H", hit);
        json.put("HR", homeRun);
        json.put("SO", strikeOut);
        json.put("BB", baseOnBalls);
        json.put("HBP", hitByPitch);
        json.put("IBB", intentionalBaseOnBalls);
        json.put("R", run);
        json.put("ER", earnedRun);
        return json;
    }

    public static PitchingStats fromJson(JSONObject json) {
        PitchingStats ps = new PitchingStats();

        ps.win = json.getInt("W");
        ps.loss = json.getInt("L");
        ps.game = json.getInt("G");
        ps.starts = json.getInt("GS");
        ps.hold = json.getInt("HLD");
        ps.save = json.getInt("SV");
        ps.outsPitched = json.getInt("outsPitched");
        ps.hit = json.getInt("H");
        ps.homeRun = json.getInt("HR");
        ps.strikeOut = json.getInt("SO");
        ps.baseOnBalls = json.getInt("BB");
        ps.hitByPitch = json.getInt("HBP");
        ps.intentionalBaseOnBalls = json.getInt("IBB");
        ps.run = json.getInt("R");
        ps.earnedRun = json.getInt("ER");

        return ps;
    }
}
