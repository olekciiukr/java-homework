package hw_01;

public class Main {
    public static void main(String[] args) {
        BugReport bug1 = new BugReport(1, "Crash", "HIGH", true, "Alex");

        BugReport bug2 = new BugReport(2, "Login error", "MEDIUM", true);

        BugReport bug3 = new BugReport(3, "LOW");

        BugReport copy = new BugReport(bug1);

        copy.title = "Changed bug";

        System.out.println(bug1.title);
        System.out.println(copy.title);

    }
}
