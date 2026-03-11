package hw_01;

public class BugReport {
    int id;
    String title;
    String severity;
    boolean isOpen;
    String assignedTo;

    public BugReport(int id, String title, String severity, boolean isOpen, String assignedTo) {
        this.id = id;
        this.title = title;
        this.severity = severity;
        this.isOpen = isOpen;
        this.assignedTo = assignedTo;


    }

    public BugReport(int id, String severity, String title, boolean isOpen) {
        this.id = id;
        this.severity = severity;
        this.title = title;
        this.isOpen = isOpen;
        this.assignedTo = "Unassigned";
    }

    public BugReport(int id, String title) {
        this.id = id;
        this.title = title;
        this.isOpen = true;
        this.assignedTo = "Unassigned";
    }

    public BugReport(BugReport other) {
        this.id = other.id;
        this.title = other.title;
        this.severity = other.severity;
        this.isOpen = other.isOpen;
        this.assignedTo = other.assignedTo;

    }
}