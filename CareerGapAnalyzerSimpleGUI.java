package com.analyzer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * ============================================================================
 * CAREER GAP ANALYZER - BASIC SWING GUI (BEGINNER VERSION)
 * ============================================================================
 * Simple Java GUI using standard Swing components:
 *  - JFrame, JPanel, JLabel, JTextField, JButton, JTextArea, JScrollPane
 *  - Standard ActionListener for button clicks
 *  - Clean, easy-to-explain code for viva / presentation
 * ============================================================================
 */
public class CareerGapAnalyzerSimpleGUI extends JFrame implements ActionListener {

    // UI Input Components
    private JTextField txtName;
    private JTextField txtRole;
    private JTextField txtExperience;
    private JTextField txtGapMonths;
    private JTextField txtReason;
    private JTextField txtCourses;
    private JTextField txtSkills;
    private JButton btnAnalyze;
    private JButton btnLoadSample;
    private JTextArea txtResult;

    // Constructor to set up the GUI Window
    public CareerGapAnalyzerSimpleGUI() {
        // 1. Set window title and size
        setTitle("Career Gap Analyzer - Simple College Project");
        setSize(780, 720);
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Create Top Input Panel (using simple GridLayout)
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(8, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        inputPanel.add(new JLabel("Candidate Name:"));
        txtName = new JTextField("Priya Sharma");
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Target Role:"));
        txtRole = new JTextField("Java Developer");
        inputPanel.add(txtRole);

        inputPanel.add(new JLabel("Prior Experience (in Years):"));
        txtExperience = new JTextField("5");
        inputPanel.add(txtExperience);

        inputPanel.add(new JLabel("Career Break Duration (in Months):"));
        txtGapMonths = new JTextField("24");
        inputPanel.add(txtGapMonths);

        inputPanel.add(new JLabel("Reason for Career Break:"));
        txtReason = new JTextField("Maternity leave & childcare");
        inputPanel.add(txtReason);

        inputPanel.add(new JLabel("Upskilling / Courses Done:"));
        txtCourses = new JTextField("Spring Boot 3, AWS Certified Practitioner");
        inputPanel.add(txtCourses);

        inputPanel.add(new JLabel("Skills (comma separated):"));
        txtSkills = new JTextField("Java, Spring Boot, SQL, Git, Struts, JSP");
        inputPanel.add(txtSkills);

        // Action Buttons
        btnLoadSample = new JButton("Load Sample Data");
        btnLoadSample.addActionListener(this);
        inputPanel.add(btnLoadSample);

        btnAnalyze = new JButton("Calculate Readiness & Analyze");
        btnAnalyze.setBackground(new Color(37, 99, 235));
        btnAnalyze.setForeground(Color.WHITE);
        btnAnalyze.setFont(new Font("Arial", Font.BOLD, 12));
        btnAnalyze.addActionListener(this);
        inputPanel.add(btnAnalyze);

        // 3. Create Result Display Area
        txtResult = new JTextArea();
        txtResult.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtResult.setEditable(false);
        txtResult.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(txtResult);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Career Gap & Readiness Output"));

        // 4. Add components to Main Window
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Run initial calculation with default sample
        calculateAndDisplay();
    }

    // Handles button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLoadSample) {
            txtName.setText("Priya Sharma");
            txtRole.setText("Java Developer");
            txtExperience.setText("5");
            txtGapMonths.setText("24");
            txtReason.setText("Maternity leave & childcare");
            txtCourses.setText("Spring Boot 3, AWS Certified Practitioner");
            txtSkills.setText("Java, Spring Boot, SQL, Git, Struts, JSP");
            calculateAndDisplay();
        } else if (e.getSource() == btnAnalyze) {
            calculateAndDisplay();
        }
    }

    // Simple Calculation & Report Generation Method
    private void calculateAndDisplay() {
        String name = txtName.getText();
        String role = txtRole.getText();
        int experience = 0;
        int gapMonths = 0;

        try {
            experience = Integer.parseInt(txtExperience.getText().trim());
            gapMonths = Integer.parseInt(txtGapMonths.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for Experience and Gap Months.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String reason = txtReason.getText();
        String courses = txtCourses.getText();
        String skillsInput = txtSkills.getText();

        // 1. Skill Matching Logic
        String[] requiredSkills = {"Java", "Spring Boot", "REST APIs", "SQL", "Git", "Docker", "Microservices"};
        ArrayList<String> candidateSkills = new ArrayList<>();
        for (String s : skillsInput.split(",")) {
            if (!s.trim().isEmpty()) candidateSkills.add(s.trim());
        }

        ArrayList<String> matched = new ArrayList<>();
        ArrayList<String> missing = new ArrayList<>();

        for (String req : requiredSkills) {
            boolean hasSkill = false;
            for (String userSkill : candidateSkills) {
                if (userSkill.equalsIgnoreCase(req)) {
                    hasSkill = true;
                    break;
                }
            }
            if (hasSkill) matched.add(req);
            else missing.add(req);
        }

        // 2. Legacy Tech Detection
        ArrayList<String> legacyList = new ArrayList<>();
        for (String s : candidateSkills) {
            if (s.equalsIgnoreCase("Struts")) legacyList.add("Struts -> Upgrade to Spring Boot 3");
            if (s.equalsIgnoreCase("JSP")) legacyList.add("JSP -> Upgrade to React or REST APIs");
            if (s.equalsIgnoreCase("SVN")) legacyList.add("SVN -> Upgrade to Git / GitHub");
        }

        // 3. Readiness Score Calculation (0 to 100)
        // Part A: Continuity (Max 35)
        int continuityScore;
        if (gapMonths <= 3) continuityScore = 35;
        else if (gapMonths <= 6) continuityScore = 28;
        else if (gapMonths <= 12) continuityScore = 22;
        else if (gapMonths <= 24) continuityScore = 15;
        else continuityScore = 8;

        // Part B: Skill Score (Max 35)
        int skillScore = (int) (((double) matched.size() / requiredSkills.length) * 35);

        // Part C: Productivity Score (Max 20)
        int productivityScore = 8;
        if (courses.toLowerCase().contains("certif") || courses.toLowerCase().contains("course")) productivityScore += 6;
        if (courses.toLowerCase().contains("project") || courses.toLowerCase().contains("github")) productivityScore += 6;

        // Part D: Experience Buffer (Max 10)
        int experienceScore = Math.min(10, experience * 2);

        int totalScore = continuityScore + skillScore + productivityScore + experienceScore;

        String status;
        if (totalScore >= 80) status = "JOB READY (High Market Competitiveness)";
        else if (totalScore >= 60) status = "PROMISING (Targeted 30-Day Refresh Recommended)";
        else status = "HIGH OBSOLESCENCE RISK (Structured 90-Day Bridge Recommended)";

        // 4. Build Output Report
        StringBuilder sb = new StringBuilder();
        sb.append("========================================================================\n");
        sb.append("                  CAREER GAP EVALUATION REPORT                          \n");
        sb.append("========================================================================\n\n");
        sb.append("Candidate Name:      ").append(name).append("\n");
        sb.append("Target Role:         ").append(role).append("\n");
        sb.append("Prior Experience:    ").append(experience).append(" Years\n");
        sb.append("Career Break:        ").append(gapMonths).append(" Months\n");
        sb.append("Break Reason:        ").append(reason).append("\n\n");

        sb.append("------------------------------------------------------------------------\n");
        sb.append("READINESS SCORE:     ").append(totalScore).append(" / 100\n");
        sb.append("MARKET STATUS:       ").append(status).append("\n");
        sb.append("------------------------------------------------------------------------\n");
        sb.append("SCORE BREAKDOWN:\n");
        sb.append(" • Timeline Continuity:    ").append(continuityScore).append(" / 35 pts\n");
        sb.append(" • Skill Currency:         ").append(skillScore).append(" / 35 pts (").append(matched.size()).append("/").append(requiredSkills.length).append(" matched)\n");
        sb.append(" • Learning Productivity:  ").append(productivityScore).append(" / 20 pts\n");
        sb.append(" • Prior Experience Buffer:").append(experienceScore).append(" / 10 pts\n\n");

        sb.append("SKILL ASSESSMENT:\n");
        sb.append(" • Matched In-Demand Skills: ").append(matched).append("\n");
        sb.append(" • Missing Critical Skills:  ").append(missing).append("\n");
        if (!legacyList.isEmpty()) {
            sb.append(" • Legacy Framework Upgrades Needed:\n");
            for (String l : legacyList) sb.append("    -> ").append(l).append("\n");
        }
        sb.append("\n");

        sb.append("BEHAVIORAL STAR INTERVIEW PITCH (How to explain your gap to recruiters):\n");
        sb.append("[S - Situation] I took a planned career break of ").append(gapMonths).append(" months for ").append(reason).append(".\n");
        sb.append("[T - Task]      My priority was to stay technically relevant and ensure zero skill stagnation.\n");
        sb.append("[A - Action]    I dedicated regular hours to practical upskilling: ").append(courses).append(".\n");
        sb.append("[R - Result]    I return with full availability, updated tools, and ").append(experience).append(" years of foundational experience.\n\n");

        sb.append("30-60-90 DAY BRIDGING ROADMAP:\n");
        sb.append(" • Days 1 - 30:  Master modern Java features, OOP best practices, and Git.\n");
        sb.append(" • Days 31 - 60: Build an end-to-end Spring Boot REST API with Docker.\n");
        sb.append(" • Days 61 - 90: Conduct mock interviews and apply to Returnship hiring programs.\n");

        txtResult.setText(sb.toString());
        txtResult.setCaretPosition(0);
    }

    // Main Method to launch the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CareerGapAnalyzerSimpleGUI gui = new CareerGapAnalyzerSimpleGUI();
            gui.setVisible(true);
        });
    }
}
