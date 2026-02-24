import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // ===== COURSES =====
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Math", "Prof. Kim", 3);
        Course english = new Course("English", "Dr. Smith", 2);

        System.out.println(" COURSES ");
        System.out.println(oop);
        System.out.println(math);
        System.out.println(english);

        // ===== ASSIGNMENTS =====
        ArrayList<AssignmentTask> tasks = new ArrayList<>();

        tasks.add(new AssignmentTask("Project", oop, 5, 3));
        tasks.add(new AssignmentTask("Homework", math, 2, 1));
        tasks.add(new AssignmentTask("Essay", english, 4, 0));
        tasks.add(new AssignmentTask("Final", oop, 6, 5));

        System.out.println("\n=== ASSIGNMENTS ===");
        for (AssignmentTask t : tasks) {
            if (!t.completed && t.daysUntilDue < 2) {
                System.out.println("URGENT: " + t);
            } else {
                System.out.println(t);
            }
        }

        // ===== TOTAL REMAINING HOURS =====
        int totalHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.completed) {
                totalHours = totalHours + t.estimatedHours;
            }
        }

        System.out.println("\nTotal remaining hours: " + totalHours);

        // ===== STUDY SESSIONS =====
        ArrayList<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(math, 120));
        sessions.add(new StudySession(oop, 60));
        sessions.add(new StudySession(english, 30));

        System.out.println("\n=== STUDY SESSIONS ===");
        for (StudySession s : sessions) {
            System.out.println(s);
        }

        // ===== TOTAL STUDY TIME PER COURSE =====
        double oopHours = 0;
        double mathHours = 0;
        double englishHours = 0;

        for (StudySession s : sessions) {
            if (s.course == oop) {
                oopHours += s.getHours();
            }
            if (s.course == math) {
                mathHours += s.getHours();
            }
            if (s.course == english) {
                englishHours += s.getHours();
            }
        }

        System.out.println("\nStudy time:");
        System.out.println("OOP: " + oopHours + " hours");
        System.out.println("Math: " + mathHours + " hours");
        System.out.println("English: " + englishHours + " hours");

        // ===== MARK ONE COMPLETED =====
        tasks.get(1).completed = true;

        System.out.println("\nUpdated assignment:");
        System.out.println(tasks.get(1));

        // NEW TOTAL
        int newTotal = 0;
        for (AssignmentTask t : tasks) {
            if (!t.completed) {
                newTotal += t.estimatedHours;
            }
        }

        System.out.println("New remaining hours: " + newTotal);
    }
}


// ===== COURSE =====
class Course {
    String name;
    String instructor;
    int credits;

    Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String toString() {
        return name + " (" + instructor + ", credits: " + credits + ")";
    }
}


// ===== ASSIGNMENT =====
class AssignmentTask {
    String title;
    Course course;
    int estimatedHours;
    int daysUntilDue;
    boolean completed;

    AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String toString() {
        return title + " | Course: " + course.name +
                " | Hours: " + estimatedHours +
                " | Due in: " + daysUntilDue +
                " days | Completed: " + completed;
    }
}


// ===== STUDY SESSION =====
class StudySession {
    Course course;
    int minutes;

    StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    double getHours() {
        return minutes / 60.0;
    }

    public String toString() {
        return "Study Session - " + course.name +
                " : " + minutes + " minutes";
    }
}
