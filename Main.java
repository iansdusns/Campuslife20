class Course {

    private String name;
    private String instructor;
    private int credits;

    Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    String getName() { return name; }
    String getInstructor() { return instructor; }
    int getCredits() { return credits; }

    public String toString() {
        return "Course{name='" + name + "', instructor='"
                + instructor + "', credits=" + credits + "}";
    }
}
abstract class PlanItem {

    protected String title;
    protected int estimatedHours;
    protected int daysUntilDue;
    protected boolean completed;

    PlanItem(String title, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    String getTitle() { return title; }
    int getEstimatedHours() { return estimatedHours; }
    int getDaysUntilDue() { return daysUntilDue; }
    boolean isCompleted() { return completed; }

    void markCompleted() {
        completed = true;
    }

    // can be overridden
    boolean isUrgent() {
        return daysUntilDue <= 2 && !completed;
    }

    // polymorphism
    abstract String getCategory();

    public String toString() {
        return getCategory() +
                "{title='" + title +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}
class Assignment extends PlanItem {

    private Course course;

    Assignment(String title, Course course,
               int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.course = course;
    }

    Course getCourse() { return course; }

    @Override
    boolean isUrgent() {
        return daysUntilDue <= 3 && !completed;
    }

    @Override
    String getCategory() {
        return "Assignment (" + course.getName() + ")";
    }
}
class ExamPreparation extends PlanItem {

    private Course course;

    ExamPreparation(String title, Course course,
                    int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.course = course;
    }

    @Override
    boolean isUrgent() {
        return daysUntilDue <= 5 && !completed;
    }

    @Override
    String getCategory() {
        return "ExamPrep (" + course.getName() + ")";
    }
}
class ClubEvent extends PlanItem {

    ClubEvent(String title, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
    }

    @Override
    boolean isUrgent() {
        return daysUntilDue <= 1 && !completed;
    }

    @Override
    String getCategory() {
        return "ClubEvent";
    }
}
class StudySession {

    private Course course;
    private int minutes;

    StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    Course getCourse() { return course; }

    double hours() {
        return minutes / 60.0;
    }
}
public class Main {

    public static void main(String[] args) {

        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Dr. Kim", 3);

        PlanItem[] items = {
                new Assignment("Lab 3", oop, 4, 2),
                new Assignment("Project", oop, 10, 6),
                new ExamPreparation("Midterm Revision", math, 8, 4),
                new ClubEvent("Programming Club", 2, 1)
        };

        System.out.println("ALL PLAN ITEMS:");
        int totalRemaining = 0;

        for (PlanItem item : items) {
            System.out.println(item);

            if (!item.isCompleted()) {
                totalRemaining += item.getEstimatedHours();
            }

            if (item.isUrgent()) {
                System.out.println("   !!! URGENT !!!");
            }
        }

        System.out.println("\nTotal remaining hours: " + totalRemaining);

        // mark one as completed
        items[0].markCompleted();

        System.out.println("\nAfter completing one item:");
        System.out.println(items[0]);

        totalRemaining = 0;
        PlanItem mostUrgent = null;

        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalRemaining += item.getEstimatedHours();
            }

            if (item.isUrgent()) {
                mostUrgent = item;
            }
        }

        System.out.println("New remaining hours: " + totalRemaining);

        if (mostUrgent != null) {
            System.out.println("Most urgent: " + mostUrgent.getTitle());
        }
    }
}
