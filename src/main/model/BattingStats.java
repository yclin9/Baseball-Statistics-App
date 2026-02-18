package model;

import java.util.Arrays;
import java.util.List;

import org.json.JSONObject;

/*
 * Recording the batting results for the player.
 * Provides methods that can calculate performance metric like AVG, OBP, SLG, OPS+.
 */
public class BattingStats {
    
    private int plateAppearance;
    private int atBat;
    private int run;
    private int hit;
    private int oneBaseHit;
    private int twoBaseHit;
    private int threeBaseHit;
    private int homeRun;
    private int runBattedIn;
    private int sacrificeFly;
    private int sacrificeHit;
    private int baseOnBalls;
    private int hitByPitch;
    private int intentionalBaseOnBalls;
    private int strikeOut;
    private int stolenBase;
    private int caughtStealing;

    public BattingStats() {
        plateAppearance = 0;
        atBat = 0;
        run = 0;
        hit = 0;
        oneBaseHit = 0;
        twoBaseHit = 0;
        threeBaseHit = 0;
        homeRun = 0;
        sacrificeFly = 0;
        baseOnBalls = 0;
        hitByPitch = 0;
        intentionalBaseOnBalls = 0;
        strikeOut = 0;
        stolenBase = 0;
        caughtStealing = 0;
    }

    public int getPlateAppearance() {
        return plateAppearance;
    }

    public int getAtBat() {
        return atBat;
    }

    public int getRun() {
        return run;
    }
    
    public int getHit() {
        return hit;
    }

    public int getOneBaseHit() {
        return oneBaseHit;
    }

    public int getTwoBaseHit() {
        return twoBaseHit;
    }

    public int getThreeBaseHit() {
        return threeBaseHit;
    }

    public int getHomeRun() {
        return homeRun;
    }

    public int getRunBattedIn() {
        return runBattedIn;
    }

    public int getSacrificeFly() {
        return sacrificeFly;
    }

    public int getSacrificeHit() {
        return sacrificeHit;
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

    public int getStrikeOut() {
        return strikeOut;
    }

    public int getStolenBase() {
        return stolenBase;
    }

    public int getCaughtStealing() {
        return caughtStealing;
    }

    // REQUIRES: atBat > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the batter's Batting Average (AVG) = hit / atBat
    public double calculateBattingAverage() {
        double battingAverage = 0.0;
        if (atBat > 0) {
            battingAverage = hit / atBat;
        }
        return battingAverage;
    }

    // REQUIRES: (atBat + baseOnBalls + hitByPitch + sacrificeFly) > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the batter's On Base Percentage (OBP)
    //          OBP = (hit + baseOnBalls + hitByPitch) / (atBat + baseOnBalls + hitByPitch + sacrificeFly)
    public double calculateOnBasePercentage() {
        double onBasePercentage = 0.0;
        if ((atBat + baseOnBalls + hitByPitch + sacrificeFly) > 0) {
            onBasePercentage = (hit + baseOnBalls + hitByPitch) / (atBat + baseOnBalls + hitByPitch + sacrificeFly);
        }
        return onBasePercentage;
    }

    // REQUIRES: atBat > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the batter's Slugging Percentage (SLG)
    //          SLG = (oneBaseHit + 2*twoBaseHit + 3*threeBaseHit + 4*homeRun) / atBat
    public double calculateSluggingPercentage() {
        double sluggingPercentage = 0.0;
        if (atBat > 0) {
            sluggingPercentage = (1 * oneBaseHit + 2 * twoBaseHit + 3 * threeBaseHit
                                + 4 * homeRun) / atBat;
        }
        return sluggingPercentage;
    }

    // REQUIRES: atBat > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the batter's On Base Plus Slugging (OPS) = OBP + SLG
    public double calculateOnBasePlusSlugging() {
        double onBasePlusSlugging;
        onBasePlusSlugging = calculateOnBasePercentage() + calculateSluggingPercentage();
        return onBasePlusSlugging;
    }

    // REQUIRES: atBat > 0
    // MODIFIES: 
    // EFFECTS: calculate and return the batter's Adjust OPS+ = 100 * OPS / leagueOPS
    public double calculateOnBasePlusSluggingPlus(double leagueOPS) {
        double onBasePlusSluggingPlus = 100;
        if (leagueOPS > 0) {
            onBasePlusSluggingPlus = 100 * calculateOnBasePlusSlugging() / leagueOPS;
        }
        return onBasePlusSluggingPlus;
    }

    // REQUIRES: result must be one of "SB", "CS", "Run"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result
    public void addBattinngResult(String result) {
        if (result.equals("SB")) {
            stolenBase++;
        } else if (result.equals("CS")) {
            caughtStealing++;
        } else {
            run++;
        }
    }

    // REQUIRES: result must be one of "1B", "2B", "3B", "HR", "GO", "AO", "SO", "BB", "IBB", "HBP", "SF", "SH"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the pitcher based on the result and runBattedIn (RBI)
    public void addBattinngResult(String result, int runBattedIn) {
        plateAppearance++;
        this.runBattedIn += runBattedIn;
        List<String> nonAtBatResult = Arrays.asList("BB", "IBB", "HBP", "SF", "SH");
        List<String> hitResult = Arrays.asList("1B", "2B", "3B", "HR");
        if (nonAtBatResult.contains(result)) {
            addNonAtBatResult(result);
        } else if (hitResult.contains(result)) {
            addHitResult(result);
        } else {
            atBat++;
            if (result.equals("SO")) {
                strikeOut++;
            }
        }
    }

    // REQUIRES: result must be one of "BB", "IBB", "HBP", "SF", "SH"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the hitter based on the non-at-bat result
    private void addNonAtBatResult(String result) {
        if (result.equals("BB")) {
            baseOnBalls++;
        } else if (result.equals("IBB")) {
            intentionalBaseOnBalls++;
        } else if (result.equals("HBP")) {
            hitByPitch++;
        } else if (result.equals("SF")) {
            sacrificeFly++;
        } else {
            sacrificeHit++;
        }
    }

    // REQUIRES: result must be one of "1B", "2B", "3B", "HR"
    // MODIFIES: this
    // EFFECTS: update the corresponding data of the hitter based on the hit result
    private void addHitResult(String result) {
        atBat++;
        hit++;
        if (result == "1B") {
            oneBaseHit++;
        } else if (result == "2B") {
            twoBaseHit++;
        } else if (result == "3B") {
            threeBaseHit++;
        } else {
            homeRun++;
        }
    }

    // EFFECT: change batting stats info to Json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("PA", plateAppearance);
        json.put("AB", atBat);
        json.put("R", run);
        json.put("H", hit);
        json.put("1B", oneBaseHit);
        json.put("2B", twoBaseHit);
        json.put("3B", threeBaseHit);
        json.put("HR", homeRun);
        json.put("RBI", runBattedIn);
        json.put("SF", sacrificeFly);
        json.put("SH", sacrificeHit);
        json.put("BB", baseOnBalls);
        json.put("HBP", hitByPitch);
        json.put("IBB", intentionalBaseOnBalls);
        json.put("SO", strikeOut);
        json.put("SB", stolenBase);
        json.put("CS", caughtStealing);
        return json;
    }

    public static BattingStats fromJson(JSONObject json) {
        BattingStats bs = new BattingStats();

        bs.plateAppearance = json.getInt("PA");
        bs.atBat = json.getInt("AB");
        bs.run = json.getInt("R");
        bs.hit = json.getInt("H");
        bs.oneBaseHit = json.getInt("1B");
        bs.twoBaseHit = json.getInt("2B");
        bs.threeBaseHit = json.getInt("3B");
        bs.homeRun = json.getInt("HR");
        bs.runBattedIn = json.getInt("RBI");
        bs.strikeOut = json.getInt("SO");
        bs.sacrificeFly = json.getInt("SF");
        bs.sacrificeHit = json.getInt("SH");
        bs.baseOnBalls = json.getInt("BB");
        bs.hitByPitch = json.getInt("HBP");
        bs.intentionalBaseOnBalls = json.getInt("IBB");
        bs.strikeOut = json.getInt("SO");
        bs.stolenBase = json.getInt("SB");
        bs.caughtStealing = json.getInt("CS");

        return bs;
    }
}
