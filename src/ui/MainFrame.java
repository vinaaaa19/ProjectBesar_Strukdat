package ui;

import Graph.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private final SocialGraph graph;
    private final RecommendationSystem recommendationSystem;
    private final BFSPathFinder bfs;
    private final DFSConnectionFinder dfs;

    private JTextArea outputArea;

    public MainFrame() {

        graph = new SocialGraph();
        recommendationSystem = new RecommendationSystem(graph);
        bfs = new BFSPathFinder(graph);
        dfs = new DFSConnectionFinder(graph);

        initializeUI();
    }

    // ======================================================
    // UI
    // ======================================================

    private void initializeUI() {

        setTitle("Social Network Graph");

        setSize(1200, 760);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        // ======================================================
        // COLORS
        // ======================================================

        Color background = new Color(92, 64, 51);

        Color buttonColor = new Color(165, 135, 125);

        Color exitColor = new Color(170, 70, 70);

        // ======================================================
        // MAIN PANEL
        // ======================================================

        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.setBackground(background);

        // ======================================================
        // TITLE
        // ======================================================

        JLabel title = new JLabel("SOCIAL NETWORK GRAPH");

        title.setHorizontalAlignment(SwingConstants.CENTER);

        title.setFont(
                getCustomFont(Font.BOLD, 30)
        );

        title.setForeground(Color.WHITE);

        title.setBorder(
                new EmptyBorder(20, 0, 20, 0)
        );

        // ======================================================
        // BUTTON PANEL
        // ======================================================

        JPanel buttonPanel = new JPanel();

        buttonPanel.setLayout(
                new GridLayout(5, 2, 20, 20)
        );

        buttonPanel.setBackground(background);

        buttonPanel.setBorder(
                new EmptyBorder(10, 180, 20, 180)
        );

        // ======================================================
        // BUTTONS
        // ======================================================

        JButton addUserButton =
                createButton("Add User", buttonColor);

        JButton addFriendButton =
                createButton("Add Friendship", buttonColor);

        JButton recommendationButton =
                createButton("Recommendations", buttonColor);

        JButton mutualButton =
                createButton("Mutual Friends", buttonColor);

        JButton shortestButton =
                createButton("Shortest Path", buttonColor);

        JButton connectionButton =
                createButton("Connection Paths", buttonColor);

        JButton displayButton =
                createButton("Display Network", buttonColor);

        JButton statsButton =
                createButton("Statistics", buttonColor);

        JButton searchButton =
                createButton("Search User", buttonColor);

        JButton exitButton =
                createButton("EXIT", exitColor);

        // ======================================================
        // ADD BUTTONS
        // ======================================================

        buttonPanel.add(addUserButton);
        buttonPanel.add(addFriendButton);

        buttonPanel.add(recommendationButton);
        buttonPanel.add(mutualButton);

        buttonPanel.add(shortestButton);
        buttonPanel.add(connectionButton);

        buttonPanel.add(displayButton);
        buttonPanel.add(statsButton);

        buttonPanel.add(searchButton);
        buttonPanel.add(exitButton);

        // ======================================================
        // OUTPUT AREA
        // ======================================================

        outputArea = new JTextArea();

        outputArea.setEditable(false);

        outputArea.setFont(
                getCustomFont(Font.PLAIN, 16)
        );

        outputArea.setBackground(Color.WHITE);

        outputArea.setForeground(Color.BLACK);

        outputArea.setMargin(
                new Insets(20, 20, 20, 20)
        );

        outputArea.setLineWrap(true);

        outputArea.setWrapStyleWord(true);

        outputArea.setText(
                "WELCOME TO SOCIAL NETWORK GRAPH\n\n"
                        + "Please add users and friendships to begin."
        );

        JScrollPane scrollPane =
                new JScrollPane(outputArea);

        scrollPane.setBorder(
                new EmptyBorder(0, 120, 30, 120)
        );

        scrollPane.setPreferredSize(
                new Dimension(900, 220)
        );

        // ======================================================
        // CENTER PANEL
        // ======================================================

        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(
                new BorderLayout()
        );

        centerPanel.setBackground(background);

        centerPanel.add(buttonPanel, BorderLayout.NORTH);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // ======================================================
        // ADD COMPONENTS
        // ======================================================

        mainPanel.add(title, BorderLayout.NORTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // ======================================================
        // BUTTON ACTIONS
        // ======================================================

        addUserButton.addActionListener(e -> {

            String user =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter username:"
                    );

            if (user == null || user.isBlank()) {
                return;
            }

            boolean added = graph.addUser(user);

            if (added) {

                JOptionPane.showMessageDialog(
                        this,
                        "User added successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "User already exists."
                );
            }
        });

        // ======================================================

        addFriendButton.addActionListener(e -> {

            String user1 =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter first user:"
                    );

            String user2 =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter second user:"
                    );

            if (user1 == null || user2 == null) {
                return;
            }

            boolean added =
                    graph.addFriendship(user1, user2);

            if (added) {

                JOptionPane.showMessageDialog(
                        this,
                        "Friendship added successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add friendship."
                );
            }
        });

        // ======================================================

        recommendationButton.addActionListener(e -> {

            String user =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter username:"
                    );

            if (user == null) {
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    recommendationSystem
                            .getFriendRecommendations(user)
            );
        });

        // ======================================================

        mutualButton.addActionListener(e -> {

            String user1 =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter first user:"
                    );

            String user2 =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter second user:"
                    );

            if (user1 == null || user2 == null) {
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    recommendationSystem
                            .getMutualFriends(user1, user2)
            );
        });

        // ======================================================

        shortestButton.addActionListener(e -> {

            String start =
                    JOptionPane.showInputDialog(
                            this,
                            "Start user:"
                    );

            String end =
                    JOptionPane.showInputDialog(
                            this,
                            "Target user:"
                    );

            if (start == null || end == null) {
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    bfs.findShortestPath(start, end)
            );
        });

        // ======================================================

        connectionButton.addActionListener(e -> {

            String start =
                    JOptionPane.showInputDialog(
                            this,
                            "Start user:"
                    );

            String end =
                    JOptionPane.showInputDialog(
                            this,
                            "Target user:"
                    );

            if (start == null || end == null) {
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    dfs.findAllPaths(start, end)
            );
        });

        // ======================================================

        displayButton.addActionListener(e ->
                outputArea.setText(
                        graph.displayNetwork()
                )
        );

        // ======================================================

        statsButton.addActionListener(e -> {

            String stats =
                    "===== SOCIAL NETWORK STATISTICS =====\n\n"
                            + "Total Users : "
                            + graph.getTotalUsers()
                            + "\n\n"
                            + "Total Friendships : "
                            + graph.getTotalFriendships()
                            + "\n\n"
                            + "Most Connected User : "
                            + graph.getMostConnectedUser();

            JOptionPane.showMessageDialog(
                    this,
                    stats
            );
        });

        // ======================================================

        searchButton.addActionListener(e -> {

            String user =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter username:"
                    );

            if (user == null) {
                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    graph.searchUser(user)
            );
        });

        // ======================================================

        exitButton.addActionListener(e -> {

            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to exit?",
                            "Exit",
                            JOptionPane.YES_NO_OPTION
                    );

            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    // ======================================================
    // BUTTON STYLE
    // ======================================================

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setFont(
                getCustomFont(Font.BOLD, 15)
        );

        button.setPreferredSize(
                new Dimension(220, 65)
        );

        return button;
    }

    // ======================================================
    // CUSTOM FONT
    // ======================================================

    private Font getCustomFont(int style, int size) {

        return new Font("AmerType Md BT", style, size);
    }
}