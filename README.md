# 🚀 Career Gap Analyzer & Re-Entry Bridge Platform
### Java Mini Project | Complete Code, Architecture & Presentation Suite

> A modern, algorithmic Java platform designed to diagnose resume career breaks, benchmark skill currency against 2026 industry standards, calculate an objective Market Readiness Index (0–100), and generate behavioral STAR interview repositioning strategies.

---

## 📌 Features at a Glance

- **Intelligent Timeline Diagnosis:** Uses an Interval-Merging Algorithm to consolidate overlapping and concurrent jobs, accurately calculating true unemployment gaps without false positives.
- **2026 Skill Currency & Obsolescence Engine:** Checks candidate skills against role blueprints and automatically detects legacy tech (e.g., Struts, JSP, SVN) with direct upgrades (Spring Boot 3, React, Git).
- **Multi-Factor Readiness Index (0–100):** Weighted mathematical formula scoring Timeline Continuity (35%), Skill Currency (35%), Gap Productivity (20%), and Experience Resilience (10%).
- **Behavioral STAR Re-Entry Formulation:** Generates tailored Situation, Task, Action, and Result scripts to address career breaks with confidence during interviews.
- **Personalized 30-60-90 Day Roadmap:** Actionable, phased milestones ending in concrete GitHub deliverables.
- **Dual User Interface (Zero Dependencies):**
  - **Embedded Web Dashboard (`http://localhost:8080`):** Interactive SVG score gauge, dynamic visual career timeline bar, tabs, and print/PDF export.
  - **Native Java Swing Desktop GUI:** Custom-painted graphics gauge, real-time recalculation, and file export.
- **100% Pure Standard Java:** Compiles and runs with standard JDK (Java 17/21/25). No external Maven/Gradle builds or JAR dependencies required.

---

## 📁 Project Structure

```
CareerGapAnalyzer/
│
├── run.bat                          # 1-Click Windows execution script
├── README.md                        # Project documentation
│
├── src/com/analyzer/
│   ├── Main.java                    # Entry point: starts Web Server & Swing GUI
│   ├── TestRunner.java              # Automated test suite
│   │
│   ├── model/                       # Encapsulated Domain Models
│   │   ├── CandidateProfile.java    # Candidate details, skills, experiences
│   │   ├── ExperienceEntry.java     # Employment interval & technologies used
│   │   ├── GapEntry.java            # Detected gap, duration, severity level
│   │   ├── SkillGapAnalysis.java    # Matched, missing, & outdated skills
│   │   ├── RoadmapItem.java         # 30-60-90 day milestone phases
│   │   └── CareerReport.java        # Consolidated report output
│   │
│   ├── engine/                      # Core Business Logic & Algorithms
│   │   ├── TimelineAnalyzer.java    # Interval-merging & gap detection algorithm
│   │   ├── BenchmarkData.java       # 2026 role benchmarks & legacy tech dictionary
│   │   ├── ReadinessScorer.java     # 4-factor mathematical scoring engine
│   │   ├── StrategyAdvisor.java     # STAR pitch & upskilling roadmap generator
│   │   ├── AnalysisEngine.java      # Pipeline orchestrator
│   │   └── SampleData.java          # Preloaded realistic test personas
│   │
│   ├── ui/
│   │   └── SwingDashboard.java      # Java Swing desktop GUI with custom 2D gauge
│   │
│   └── web/
│       ├── AppHttpServer.java       # Native JDK HttpServer (REST API endpoints)
│       └── SimpleJson.java          # Zero-dependency JSON serializer & parser
│
├── web/                             # Embedded Web Dashboard Assets
│   ├── index.html                   # Modern glassmorphism dashboard UI
│   ├── styles.css                   # Responsive styles & print layout
│   └── app.js                       # Interactive AJAX client & visual timeline
│
└── docs/                            # Presentation & Academic Documentation
    ├── PRESENTATION_SLIDES_AND_SCRIPT.md  # Complete 10-slide deck, speaker script & Viva Q&A
    └── PROJECT_SYNOPSIS_AND_SRS.md        # Academic report & Software Requirements Spec
```

---

## ⚡ How to Run the Project

### Option 1: 1-Click Windows Batch Runner (Recommended)
Simply double-click:
```cmd
run.bat
```
This script will automatically:
1. Compile all Java source files into `bin/`.
2. Start the embedded web server on `http://localhost:8080`.
3. Open your default web browser to the dashboard.
4. Launch the Java Swing Desktop GUI window.

---

### Option 2: Command Line (PowerShell / Terminal)
From the `CareerGapAnalyzer` directory:

1. **Compile:**
   ```powershell
   javac -d bin (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
   ```

2. **Run:**
   ```powershell
   java -cp bin com.analyzer.Main
   ```

3. **Open Dashboard in Browser:**
   Navigate to: [http://localhost:8080](http://localhost:8080)

---

## 🎭 Built-in Demo Personas for Live Presentation

The project includes 3 pre-configured demo personas ready to demonstrate with a single click:
1. **Priya Sharma (Maternity Returnee - 24 Month Gap):**
   - 5 years prior experience in Java.
   - Detects legacy **Struts** and **JSP**, recommending **Spring Boot 3**.
   - Generates an empathetic, high-confidence STAR pitch for explaining childcare sabbaticals.
2. **Rahul Verma (QA to Full-Stack Switcher - 14 Month Gap):**
   - 4 years in Automation Testing (Selenium).
   - Identifies transition gap and recommends architecture milestones.
3. **Amit Patel (Post-Layoff Cloud Upskilling - 7 Month Gap):**
   - 6 years in Infrastructure.
   - High readiness score (88/100) due to CKA certification during the break.

---

## 📚 Presentation Materials Included

In the [`docs/`](docs/) folder:
- **[`PRESENTATION_SLIDES_AND_SCRIPT.md`](docs/PRESENTATION_SLIDES_AND_SCRIPT.md):** Slide-by-slide bullet points, word-for-word speaker script, timing guide, and the top 5 Viva Voce evaluation questions with model answers.
- **[`PROJECT_SYNOPSIS_AND_SRS.md`](docs/PROJECT_SYNOPSIS_AND_SRS.md):** Academic format with Abstract, Problem Definition, Functional & Non-Functional Requirements, Mermaid Class Diagram, Data Flow Diagram, and Algorithm Formulations.
