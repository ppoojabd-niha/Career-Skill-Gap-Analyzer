package com.analyzer;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * ============================================================================
 * CAREER GAP ANALYZER - BASIC & BEGINNER-FRIENDLY COLLEGE VERSION
 * ============================================================================
 * Concepts Used:
 *  - Classes & Objects (OOP)
 *  - Constructors, Encapsulation, Getters & Setters
 *  - ArrayList & Loops (for, while, if-else)
 *  - Scanner for User Input
 *  - Simple Arithmetic Scoring Formula
 * ============================================================================
 */

// 1. Class representing a single job experience
class SimpleJob {
    String jobTitle;
    String company;
    int startYear;
    int startMonth; // 1 to 12
    int endYear;
    int endMonth;   // 1 to 12

    // Constructor
    public SimpleJob(String jobTitle, String company, int startYear, int startMonth, int endYear, int endMonth) {
        this.jobTitle = jobTitle;
        this.company = company;
        this.startYear = startYear;
        this.startMonth = startMonth;
        this.endYear = endYear;
        this.endMonth = endMonth;
    }

    // Convert dates into total months from year 0 for easy gap subtraction
    public int getStartInMonths() {
        return (startYear * 12) + startMonth;
    }

    public int getEndInMonths() {
        return (endYear * 12) + endMonth;
    }

    public int getDurationInMonths() {
        return getEndInMonths() - getStartInMonths();
    }
}

// 2. Class representing a detected career gap
class SimpleGap {
    int startYear, startMonth;
    int endYear, endMonth;
    int gapMonths;
    String severity; // "LOW", "MODERATE", "HIGH"

    public SimpleGap(int startYear, int startMonth, int endYear, int endMonth, int gapMonths) {
        this.startYear = startYear;
        this.startMonth = startMonth;
        this.endYear = endYear;
        this.endMonth = endMonth;
        this.gapMonths = gapMonths;

        // Determine severity
        if (gapMonths <= 6) {
            this.severity = "LOW (Minimal Impact)";
        } else if (gapMonths <= 18) {
            this.severity = "MODERATE (Requires Refresh & Certification)";
        } else {
            this.severity = "HIGH (Requires Structured 90-Day Bridge)";
        }
    }
}

// 3. Main Application Class
public class CareerGapAnalyzerBasic {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================================");
        System.out.println("          CAREER GAP ANALYZER & READINESS SYSTEM          ");
        System.out.println("==========================================================");

        System.out.println("Choose Mode:");
        System.out.println("1. Load Pre-configured Sample (Priya Sharma - 24 Month Gap)");
        System.out.println("2. Enter Custom Candidate Data");
        System.out.print("Enter choice (1 or 2): ");
        int choice = 1;
        try {
            choice = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            choice = 1;
        }

        String name;
        String targetRole;
        int priorExperienceYears;
        String breakReason;
        String upskillingDone;
        ArrayList<String> candidateSkills = new ArrayList<>();
        ArrayList<SimpleJob> jobs = new ArrayList<>();

        if (choice == 1) {
            // Sample Demo Data (Ideal for fast presentation!)
            name = "Priya Sharma";
            targetRole = "Java Developer";
            priorExperienceYears = 5;
            breakReason = "Maternity leave and childcare";
            upskillingDone = "Completed Spring Boot 3 online course and AWS certification";

            // Add Skills
            candidateSkills.add("Java");
            candidateSkills.add("Spring Boot");
            candidateSkills.add("SQL");
            candidateSkills.add("Git");
            candidateSkills.add("Struts"); // legacy skill
            candidateSkills.add("JSP");    // legacy skill

            // Add Job 1: 2017/07 to 2020/02 (Wipro)
            jobs.add(new SimpleJob("Software Engineer", "Wipro", 2017, 7, 2020, 2));
            // Add Job 2: 2020/04 to 2022/09 (Capgemini)
            jobs.add(new SimpleJob("Senior Java Developer", "Capgemini", 2020, 4, 2022, 9));
            // Break from 2022/09 to 2024/09 (24 months)

            System.out.println("\nLoaded Sample Profile: " + name);
        } else {
            // Interactive Input
            System.out.print("\nEnter Candidate Full Name: ");
            name = sc.nextLine();

            System.out.print("Enter Target Role (e.g., Java Developer): ");
            targetRole = sc.nextLine();

            System.out.print("Enter Prior Experience (in Years): ");
            priorExperienceYears = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Reason for Career Break: ");
            breakReason = sc.nextLine();

            System.out.print("Enter Any Courses/Certifications Done During Break: ");
            upskillingDone = sc.nextLine();

            System.out.print("Enter Skills (separated by commas): ");
            String skillsLine = sc.nextLine();
            for (String s : skillsLine.split(",")) {
                if (!s.trim().isEmpty()) candidateSkills.add(s.trim());
            }

            System.out.print("How many previous jobs do you want to enter? ");
            int numJobs = Integer.parseInt(sc.nextLine());
            for (int i = 1; i <= numJobs; i++) {
                System.out.println("\n--- Job #" + i + " ---");
                System.out.print("Job Title: ");
                String title = sc.nextLine();
                System.out.print("Company Name: ");
                String company = sc.nextLine();
                System.out.print("Start Year (e.g. 2019): ");
                int sy = Integer.parseInt(sc.nextLine());
                System.out.print("Start Month (1-12): ");
                int sm = Integer.parseInt(sc.nextLine());
                System.out.print("End Year (e.g. 2022): ");
                int ey = Integer.parseInt(sc.nextLine());
                System.out.print("End Month (1-12): ");
                int em = Integer.parseInt(sc.nextLine());

                jobs.add(new SimpleJob(title, company, sy, sm, ey, em));
            }
        }

        // ====================================================================
        // STEP 1: DETECT CAREER GAPS (Timeline Analysis)
        // ====================================================================
        ArrayList<SimpleGap> detectedGaps = new ArrayList<>();
        int totalGapMonths = 0;

        // Check gaps between consecutive jobs
        for (int i = 0; i < jobs.size() - 1; i++) {
            SimpleJob currentJob = jobs.get(i);
            SimpleJob nextJob = jobs.get(i + 1);

            int gap = nextJob.getStartInMonths() - currentJob.getEndInMonths();
            if (gap > 1) { // gap greater than 1 month
                detectedGaps.add(new SimpleGap(currentJob.endYear, currentJob.endMonth, nextJob.startYear, nextJob.startMonth, gap));
                totalGapMonths += gap;
            }
        }

        // Check trailing gap from last job to current year (e.g., 2024 or 2026)
        if (!jobs.isEmpty()) {
            SimpleJob lastJob = jobs.get(jobs.size() - 1);
            int currentYear = 2024;
            int currentMonth = 10;
            int trailingGap = ((currentYear * 12) + currentMonth) - lastJob.getEndInMonths();
            if (trailingGap > 1) {
                detectedGaps.add(new SimpleGap(lastJob.endYear, lastJob.endMonth, currentYear, currentMonth, trailingGap));
                totalGapMonths += trailingGap;
            }
        }

        // ====================================================================
        // STEP 2: SKILL MATCHING & OBSOLESCENCE CHECK
        // ====================================================================
        // Standard in-demand benchmark skills for Java Developer
        String[] requiredSkills = {"Java", "Spring Boot", "REST APIs", "SQL", "Git", "Docker", "Microservices"};
        ArrayList<String> matchedSkills = new ArrayList<>();
        ArrayList<String> missingSkills = new ArrayList<>();

        for (String req : requiredSkills) {
            boolean found = false;
            for (String candSkill : candidateSkills) {
                if (candSkill.equalsIgnoreCase(req)) {
                    found = true;
                    break;
                }
            }
            if (found) {
                matchedSkills.add(req);
            } else {
                missingSkills.add(req);
            }
        }

        // Check for legacy/outdated tech
        ArrayList<String> legacyAlerts = new ArrayList<>();
        for (String s : candidateSkills) {
            if (s.equalsIgnoreCase("Struts")) legacyAlerts.add("Struts -> Upgrade to Spring Boot 3");
            if (s.equalsIgnoreCase("JSP")) legacyAlerts.add("JSP -> Upgrade to React or REST APIs");
            if (s.equalsIgnoreCase("SVN")) legacyAlerts.add("SVN -> Upgrade to Git / GitHub");
        }

        // ====================================================================
        // STEP 3: READINESS SCORING CALCULATION (0 - 100)
        // ====================================================================
        // Formula:
        // 1. Timeline Continuity Score (Max 35)
        int continuityScore;
        if (totalGapMonths <= 3) continuityScore = 35;
        else if (totalGapMonths <= 6) continuityScore = 28;
        else if (totalGapMonths <= 12) continuityScore = 22;
        else if (totalGapMonths <= 24) continuityScore = 15;
        else continuityScore = 8;

        // 2. Skill Match Score (Max 35)
        int skillScore = (int) (((double) matchedSkills.size() / requiredSkills.length) * 35);

        // 3. Upskilling Productivity (Max 20)
        int productivityScore = 8;
        if (upskillingDone.toLowerCase().contains("course") || upskillingDone.toLowerCase().contains("certif")) {
            productivityScore += 6;
        }
        if (upskillingDone.toLowerCase().contains("project") || upskillingDone.toLowerCase().contains("github")) {
            productivityScore += 6;
        }

        // 4. Prior Experience Buffer (Max 10)
        int experienceScore = Math.min(10, priorExperienceYears * 2);

        // Total
        int totalScore = continuityScore + skillScore + productivityScore + experienceScore;

        String readinessTier;
        if (totalScore >= 80) readinessTier = "JOB READY (High Market Competitiveness)";
        else if (totalScore >= 60) readinessTier = "PROMISING (Targeted 30-Day Refresh Needed)";
        else readinessTier = "HIGH OBSOLESCENCE RISK (Structured 90-Day Bridge Needed)";

        // ====================================================================
        // STEP 4: PRINT THE CONSOLIDATED REPORT
        // ====================================================================
        System.out.println("\n");
        System.out.println("**********************************************************");
        System.out.println("              FINAL CAREER GAP ANALYSIS REPORT            ");
        System.out.println("**********************************************************");
        System.out.println("Candidate Name:      " + name);
        System.out.println("Target Role:         " + targetRole);
        System.out.println("Prior Experience:    " + priorExperienceYears + " Years");
        System.out.println("Total Career Gap:    " + totalGapMonths + " Months");
        System.out.println("Stated Gap Reason:   " + breakReason);
        System.out.println("----------------------------------------------------------");
        System.out.println("READINESS SCORE:     " + totalScore + " / 100");
        System.out.println("MARKET STATUS:       " + readinessTier);
        System.out.println("----------------------------------------------------------");
        System.out.println("SCORE BREAKDOWN:");
        System.out.println(" • Timeline Continuity:    " + continuityScore + " / 35 pts");
        System.out.println(" • Skill Currency:         " + skillScore + " / 35 pts (" + matchedSkills.size() + "/" + requiredSkills.length + " skills matched)");
        System.out.println(" • Learning Productivity:  " + productivityScore + " / 20 pts");
        System.out.println(" • Experience Buffer:      " + experienceScore + " / 10 pts");

        System.out.println("\nDETECTED GAPS:");
        if (detectedGaps.isEmpty()) {
            System.out.println("  No significant career gaps detected.");
        } else {
            int gIdx = 1;
            for (SimpleGap g : detectedGaps) {
                System.out.println("  [" + gIdx++ + "] From " + g.startMonth + "/" + g.startYear + " to " + g.endMonth + "/" + g.endYear
                        + " (" + g.gapMonths + " months) -> Severity: " + g.severity);
            }
        }

        System.out.println("\nSKILL ASSESSMENT:");
        System.out.print("  ✓ Matched: ");
        System.out.println(matchedSkills.isEmpty() ? "None" : String.join(", ", matchedSkills));
        System.out.print("  ⚠ Missing: ");
        System.out.println(missingSkills.isEmpty() ? "None" : String.join(", ", missingSkills));

        if (!legacyAlerts.isEmpty()) {
            System.out.println("  🔄 Legacy Tech Upgrades:");
            for (String alert : legacyAlerts) {
                System.out.println("     • " + alert);
            }
        }

        System.out.println("\n----------------------------------------------------------");
        System.out.println("BEHAVIORAL STAR INTERVIEW PITCH (How to explain your gap):");
        System.out.println("----------------------------------------------------------");
        System.out.println("[S - Situation] I took a planned career pause of " + totalGapMonths + " months to address " + breakReason + ".");
        System.out.println("[T - Task]      My objective was to maintain technical engagement and avoid cognitive stagnation.");
        System.out.println("[A - Action]    I dedicated structured weekly hours to upskilling: " + upskillingDone + ".");
        System.out.println("[R - Result]    I return with 100% focused availability, refreshed knowledge, and " + priorExperienceYears + " years of foundational experience.");

        System.out.println("\n----------------------------------------------------------");
        System.out.println("RECOMMENDED 30-60-90 DAY LEARNING ROADMAP:");
        System.out.println("----------------------------------------------------------");
        System.out.println("Days 1 - 30:  Refresh modern Java 17/21 features, Stream API, and Git workflows.");
        System.out.println("Days 31 - 60: Build and deploy a Spring Boot REST API project with Docker.");
        System.out.println("Days 61 - 90: Rehearse STAR interview questions and apply to Returnship hiring programs.");
        System.out.println("**********************************************************\n");
    }
}
