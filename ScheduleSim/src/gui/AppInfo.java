package gui;

/**
 * Group details shown on the About screen. The Leader edits ONLY this file to
 * fill in the group number, section, and member names.
 */
final class AppInfo {
    static final String TITLE = "CPU and Disk Scheduling Simulator";
    static final String COURSE = "ICS26012 - Operating Systems";
    static final String TERM = "1st Semester, AY 2026-2027";
    static final String FACILITATOR = "Asst. Prof. Bernard G. Sanidad, DIT, DBA";

    static final String GROUP_NO = "QuadCore";
    static final String SECTION = "3ITA";

    /** { member name, assigned algorithm, coordination role } */
    static final String[][] MEMBERS = {
        {"Kathleen Casey Pascual", "Shortest Remaining Time First (SRTF)", "Leader"},
        {"Samantha Nicole Arca", "Round Robin (RR)", "Documentation Lead"},
        {"Enzo Pekson", "SCAN", "Video Lead"},
        {"Elijah Gabriel Manzano", "C-LOOK", "Testing Lead"},
    };

    private AppInfo() { }
}
