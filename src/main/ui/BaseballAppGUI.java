package ui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.Arrays;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;

import model.Event;
import model.EventLog;
import model.League;
import model.Player;

/*
 * The GUI for the Baseball app
 * 
 * Using Java Swing to visualize the methods
 */
@ExcludeFromJacocoGeneratedReport
public class BaseballAppGUI extends JFrame {
    private League league;
    private Player leagueStatPlayer = new Player("League", "League", "League");

    private JPanel mainPanel;

    private JButton addPlayerButton = new JButton("Add Player");
    private JButton searchPlayerButton = new JButton("Search Player");
    private JButton viewAllPlayersButton = new JButton("View All Players");
    private JButton saveButton = new JButton("Save League");
    private JButton loadButton = new JButton("Load League");
    
    private static final String JSON_STORE = "./data/league.json";
    private JsonWriter jsonWriter = new JsonWriter(JSON_STORE);
    private JsonReader jsonReader = new JsonReader(JSON_STORE);
    
    public BaseballAppGUI() {
        super("Baseball League Players Stats");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);

        WindowAdapter wa = new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();
            }
        };

        addWindowListener(wa);

        league = new League("League");

        addPlayerButton.addActionListener(ae -> addPlayerPage());
        searchPlayerButton.addActionListener(ae -> searchPlayerPage());
        viewAllPlayersButton.addActionListener(ae -> viewAllPlayersPage());
        saveButton.addActionListener(ae -> saveLeague());
        loadButton.addActionListener(ae -> loadLeague());
        initUI();
        setVisible(true);
    }

    public static void main(String[] args) {
        new BaseballAppGUI();
    }

    // initialize and home page
    private void initUI() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());
        
        mainPanel = new JPanel();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel titleLabel = new JLabel("Baseball League Players Stats");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));

        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(150));
        mainPanel.add(addPlayerButton);
        mainPanel.add(searchPlayerButton);
        mainPanel.add(viewAllPlayersButton);
        mainPanel.add(saveButton);
        mainPanel.add(loadButton);
        
        ImageIcon icon = new ImageIcon("./data/visual component.png");
        Image image = icon.getImage();
        image = image.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        icon = new ImageIcon(image);
        JLabel imgLabel = new JLabel(icon);
        mainPanel.add(imgLabel);

        add(mainPanel, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // EFFECTS: display the AddPlayerPage
    private void addPlayerPage() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());
        JPanel addPlayerPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel teamLabel = new JLabel("Team:");
        JTextField teamField = new JTextField();

        JLabel positionLabel = new JLabel("Position:");
        String[] positions = {"P", "C", "1B", "2B", "3B", "SS", "LF", "CF", "RF", "DH"};
        JComboBox<String> positionBox = new JComboBox<String>(positions);

        JButton confirmButton = createAddPlayerConfirmButton(nameField, teamField, positionBox);
        JButton backButton = createBackHomePageButton();

        addPlayerPanel.add(nameLabel);
        addPlayerPanel.add(nameField);
        addPlayerPanel.add(teamLabel);
        addPlayerPanel.add(teamField);
        addPlayerPanel.add(positionLabel);
        addPlayerPanel.add(positionBox);
        addPlayerPanel.add(backButton);
        addPlayerPanel.add(confirmButton);

        add(addPlayerPanel, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // EFFECTS: create the button returns back to the gome page
    private JButton createBackHomePageButton() {
        JButton back = new JButton("Back");
        back.addActionListener(ev -> initUI());

        return back;
    }

    // EFFECTS: create the confirm button for adding a new player
    private JButton createAddPlayerConfirmButton(JTextField nameField,
                                                 JTextField teamField,
                                                 JComboBox<String> positionBox) {
        JButton confirm = new JButton("Confirm");

        confirm.addActionListener(ae -> {
            String name = nameField.getText().trim();
            String team = teamField.getText().trim();
            String position = (String) positionBox.getSelectedItem();

            if (name.isEmpty() || team.isEmpty()) {
                JOptionPane.showMessageDialog(BaseballAppGUI.this,
                                                "Please fill in all fields.",
                                                "Error",
                                                JOptionPane.ERROR_MESSAGE);
                return;
            }

            league.addPlayer(new Player(name, team, position));
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Player " + name + " successfully added");
            initUI();
        });

        return confirm;
    }

    // EFFECTS: display the SearchPlayerPage
    private void searchPlayerPage() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout());

        JLabel searchLabel = new JLabel("Search player's name:");
        JTextField searchField = new JTextField(15);

        JTextArea resultArea = new JTextArea(10,50);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        
        JButton searchButton = createSearchPlayerButton(searchField, resultArea);
        JButton backButton = createBackHomePageButton();

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(backButton);

        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    // EFFECTS: create the search button for searching the player
    private JButton createSearchPlayerButton(JTextField searchField, JTextArea resultArea) {
        JButton search = new JButton("Search");

        search.addActionListener(ae -> {
            String name = searchField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(BaseballAppGUI.this, "Please enter a name",
                                                "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Player player = null;
            for (Player p: league.getPlayers()) {
                if (p.getName().equalsIgnoreCase(name)) {
                    player = p;
                    break;
                }
            }

            if (player != null) {
                playerInfoPage(player);
            } else {
                JOptionPane.showMessageDialog(BaseballAppGUI.this, "Couldn't find the player",
                                                "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return search;
    }

    // EFFECTS: display the viewAllPlayerPage
    private void viewAllPlayersPage() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        String[][] data = new String[league.getPlayers().size()][3];
        String[] info = {"Name", "Team", "Position"};

        for (int i = 0; i < league.getPlayers().size(); i++) {
            Player p = league.getPlayers().get(i);
            data[i][0] = p.getName();
            data[i][1] = p.getTeam();
            data[i][2] = p.getPosition();
        }

        JTable table = new JTable(data, info);
        table.setEnabled(false);
        
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel backPanel = new JPanel();
        JButton backButton = createBackHomePageButton();
        backPanel.add(backButton);

        add(backPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    // EFFECTS: display the playerInfoPage
    private void playerInfoPage(Player player) {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        JPanel headerPanel = createPlayerInfoHeaderPanel(player);

        JPanel centerPanel = createPlayerInfoCenterPanel(player);

        JPanel bottomPanel = new JPanel();
        JButton backButton = new JButton("Back");
        JButton addPitchingResultButton = new JButton("Add Pitching Result");
        JButton addBattingResultButton = new JButton("Add Batting Result");

        backButton.addActionListener(ae -> searchPlayerPage());
        addPitchingResultButton.addActionListener(ae -> addPitchingResultPage(player));
        addBattingResultButton.addActionListener(ae -> addBattingResultPage(player));
        bottomPanel.add(backButton);
        bottomPanel.add(addBattingResultButton);
        bottomPanel.add(addPitchingResultButton);

        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    
    // EFFECTS: create the header panel for the playerInfoPage
    private JPanel createPlayerInfoHeaderPanel(Player player) {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel(player.getName(), SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 28));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel infoLabel = new JLabel(player.getPosition() + " | " + player.getTeam());
        infoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(Box.createVerticalStrut(15));
        headerPanel.add(nameLabel);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(infoLabel);
        headerPanel.add(Box.createVerticalStrut(15));

        return headerPanel;
    }

    // EFFECTS: create the center panel for the playerInfoPage
    private JPanel createPlayerInfoCenterPanel(Player player) {
        JTable battingTable = getBattingStatsTable(player);
        JScrollPane battingScroll = new JScrollPane(battingTable);
        battingScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        battingTable.setFillsViewportHeight(true);

        JTable pitchingTable = getPitchingStatsTable(player);
        JScrollPane pitchingScroll = new JScrollPane(pitchingTable);
        pitchingScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        pitchingTable.setFillsViewportHeight(true);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(Box.createVerticalGlue());

        centerPanel.add(Box.createVerticalStrut(5));
        centerPanel.add(new JLabel("Batting Stats", SwingConstants.LEFT));
        centerPanel.add(battingScroll);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(new JLabel("Pitching Stats", SwingConstants.LEFT));
        centerPanel.add(pitchingScroll);

        return centerPanel;
    }

    // EFFECTS: create the batting stats table for the playerInfoPage
    private JTable getBattingStatsTable(Player player) {
        String[][] data = getBattingStatsValue(player);

        String[] stat = {"PA", "AB", "R", "H", "HR", "RBI", "BB", "HBP", "IBB",
                         "SO", "SB", "AVG", "OBP", "SLG", "OPS", "OPS+"};

        JTable table = new JTable(data, stat);
        table.setEnabled(false);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 14));
        return table;
    }

    // EFFECTS: getting the batting stats table for the playerInfoPage
    private String[][] getBattingStatsValue(Player player) {
        double leagueOPS = leagueStatPlayer.getBattingStats().calculateOnBasePlusSlugging();

        String pa = String.valueOf(player.getBattingStats().getPlateAppearance());
        String ab = String.valueOf(player.getBattingStats().getAtBat());
        String r = String.valueOf(player.getBattingStats().getRun());
        String h = String.valueOf(player.getBattingStats().getHit());
        String hr = String.valueOf(player.getBattingStats().getHomeRun());
        String rbi = String.valueOf(player.getBattingStats().getRunBattedIn());
        String bb = String.valueOf(player.getBattingStats().getBaseOnBalls());
        String hbp = String.valueOf(player.getBattingStats().getHitByPitch());
        String ibb = String.valueOf(player.getBattingStats().getIntentionalBaseOnBalls());
        String so = String.valueOf(player.getBattingStats().getStrikeOut());
        String sb = String.valueOf(player.getBattingStats().getStolenBase());
        String avg = String.valueOf(player.getBattingStats().calculateBattingAverage());
        String obp = String.valueOf(player.getBattingStats().calculateOnBasePercentage());
        String slg = String.valueOf(player.getBattingStats().calculateSluggingPercentage());
        String ops = String.valueOf(player.getBattingStats().calculateOnBasePlusSlugging());
        String opsPlus = String.valueOf(player.getBattingStats().calculateOnBasePlusSluggingPlus(leagueOPS));

        String[][] values = {{pa, ab, r, h, hr, rbi, bb, hbp, ibb, so, sb, avg, obp, slg, ops, opsPlus}};

        return values;
    }

    // EFFECTS: create the pitching stats table for the playerInfoPage
    private JTable getPitchingStatsTable(Player player) {
        String[][] data = getPitchingStatsValue(player);

        String[] stat = {"W", "L", "G", "GS", "HLD", "SV", "IP", "H", "HR",
                         "SO", "BB", "HBP", "R", "ER", "ERA", "FIP", "ERA+"};

        JTable table = new JTable(data, stat);
        table.setEnabled(false);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 14));
        return table;
    }

    // EFFECTS: getting the pitching stats table for the playerInfoPage
    private String[][] getPitchingStatsValue(Player player) {
        double leagueERA = leagueStatPlayer.getPitchingStats().calculateEarnedRunAverage();

        String w = String.valueOf(player.getPitchingStats().getWin());
        String l = String.valueOf(player.getPitchingStats().getLoss());
        String g = String.valueOf(player.getPitchingStats().getGame());
        String gs = String.valueOf(player.getPitchingStats().getStarts());
        String hld = String.valueOf(player.getPitchingStats().getHold());
        String sv = String.valueOf(player.getPitchingStats().getSave());
        String ip = String.valueOf(player.getPitchingStats().getInningsPitched());
        String h = String.valueOf(player.getPitchingStats().getHit());
        String hr = String.valueOf(player.getPitchingStats().getHomeRun());
        String so = String.valueOf(player.getPitchingStats().getStrikeOut());
        String bb = String.valueOf(player.getPitchingStats().getBaseOnBalls());
        String hbp = String.valueOf(player.getPitchingStats().getHitByPitch());
        String r = String.valueOf(player.getPitchingStats().getRun());
        String er = String.valueOf(player.getPitchingStats().getEarnedRun());
        String era = String.valueOf(player.getPitchingStats().calculateEarnedRunAverage());
        String fip = String.valueOf(player.getPitchingStats().calculateFieldingIndependentPitching());
        String eraPlus = String.valueOf(player.getPitchingStats().calculateEarnedRunAveragePlus(leagueERA));

        String[][] values = {{w, l, g, gs, hld, sv, ip, h, hr, so, bb, hbp, r, er, era, fip, eraPlus}};

        return values;
    }

    // EFFECTS: display the page for adding batting result
    private void addBattingResultPage(Player player) {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        String[] results = {"1B", "2B", "3B", "HR", "GO", "AO", "SO", "BB",
                            "IBB", "HBP", "SF", "SH", "SB", "CS", "Run"};
        JComboBox<String> resultBox = new JComboBox<String>(results);

        JTextField runBattedInField = new JTextField();

        JPanel addResultPanel = addBattingResultPanel(results, resultBox, runBattedInField);
        
        JButton confirmButton = createConfirmBattingResultButton(results, resultBox, runBattedInField, player);

        JPanel bottomPanel = new JPanel();
        JButton backButton = new JButton("Back");
        backButton.addActionListener(ae -> playerInfoPage(player));
        bottomPanel.add(confirmButton);
        bottomPanel.add(backButton);

        add(addResultPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    // EFFECTS: create the batting result panel for adding batting result page
    private JPanel addBattingResultPanel(String[] results, JComboBox<String> resultBox, JTextField runBattedInField) {
        JPanel addResultPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        JLabel resultLabel = new JLabel("Stat:");
        JLabel runBattedInLabel = new JLabel("Run Batted In (Leave blank if improper)");

        addResultPanel.add(resultLabel);
        addResultPanel.add(resultBox);
        addResultPanel.add(runBattedInLabel);
        addResultPanel.add(runBattedInField);

        return addResultPanel;
    }

    // EFFECTS: create the button for adding batting result
    private JButton createConfirmBattingResultButton(String[] results, JComboBox<String> resultBox,
            JTextField runBattedInField, Player player) {
        JButton confirm = new JButton("Confirm");

        confirm.addActionListener(ae -> {
            String result = (String) resultBox.getSelectedItem();
            if (Arrays.asList("SB", "CS", "Run").contains(result)) {
                player.addBattinngResult(result);
                leagueStatPlayer.addBattinngResult(result);
            } else {
                int runBattedIn = Integer.parseInt(runBattedInField.getText().trim());
                player.addBattinngResult(result, runBattedIn);
                leagueStatPlayer.addBattinngResult(result, runBattedIn);
            }
            
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Result successfully added");
            playerInfoPage(player);
        });

        return confirm;
    }

    // EFFECTS: display the page for adding pitching result
    private void addPitchingResultPage(Player player) {
        getContentPane().removeAll();
        setLayout(new BorderLayout());
        
        String[] results = {"1B", "2B", "3B", "HR", "GO", "AO", "DP", "TP", "CS", "SO", "BB", "IBB", "HBP", "E",
                            "W", "L", "H", "SV", "G", "GS"};
        JComboBox<String> resultBox = new JComboBox<String>(results);
        
        JTextField earnedRunField = new JTextField();
        JTextField runField = new JTextField();

        JPanel addResultPanel = addPitchingResultPanel(results, resultBox, earnedRunField, runField);

        JButton confirmButton = createConfirmPitchingResultButton(results, resultBox, earnedRunField,
                                                                  runField, player);


        JPanel bottomPanel = new JPanel();
        JButton backButton = new JButton("Back");
        backButton.addActionListener(ae -> playerInfoPage(player));
        bottomPanel.add(confirmButton);
        bottomPanel.add(backButton);

        add(addResultPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    // EFFECTS: create the pitching result panel for adding batting result page
    private JPanel addPitchingResultPanel(String[] results, JComboBox<String> resultBox,
            JTextField earnedRunField, JTextField runField) {
        JPanel addResultPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        JLabel resultLabel = new JLabel("Stat:");
        JLabel earnedRunLabel = new JLabel("Earned Run (Leave blank if improper)");
        JLabel runLabel = new JLabel("Run (Leave blank if improper)");

        addResultPanel.add(resultLabel);
        addResultPanel.add(resultBox);
        addResultPanel.add(earnedRunLabel);
        addResultPanel.add(earnedRunField);
        addResultPanel.add(runLabel);
        addResultPanel.add(runField);

        return addResultPanel;
    }

    // EFFECTS: create the button for adding pitching result
    private JButton createConfirmPitchingResultButton(String[] results, JComboBox<String> resultBox,
            JTextField earnedRunField, JTextField runField, Player player) {
        JButton confirm = new JButton("Confirm");
        confirm.addActionListener(ae -> {
            String result = (String) resultBox.getSelectedItem();
            if (Arrays.asList("W", "L", "H", "SV", "G", "GS").contains(result)) {
                player.addPitchingResult(result);
                leagueStatPlayer.addPitchingResult(result);
            } else {
                int earnedRun = Integer.parseInt(earnedRunField.getText().trim());
                int run = Integer.parseInt(runField.getText().trim());
                player.addPitchingResult(result, earnedRun, run);
                leagueStatPlayer.addPitchingResult(result, earnedRun, run);
            }
            
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Result successfully added");
            playerInfoPage(player);
        });

        return confirm;
    }

    // EFFECTS: save the league to the Json file
    private void saveLeague() {
        try {
            jsonWriter.open();
            jsonWriter.write(league);
            jsonWriter.close();
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Saved " + league.getName() + " to" + JSON_STORE);
            return;
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Unable to write to file: " + JSON_STORE,
                                            "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
    }

    // EFFECTS: load the league file using Json format
    private void loadLeague() {
        try {
            league = jsonReader.read();
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Loaded " + league.getName() + " from" + JSON_STORE);
            return;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(BaseballAppGUI.this, "Unable to read to file: " + JSON_STORE,
                                            "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    // EFFECT: print all logged events (when the window closes)
    private void printEventLog() {
        EventLog eventLog = EventLog.getInstance();
        for (Event event: eventLog) {
            System.out.println(event.toString());
        }
    }
}
