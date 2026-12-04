import java.util.ArrayList;
import java.util.HashSet;

public class Courses {

    private String id; // represents the department, then the number & suffix, and then the campus initials
    private String department;
    private String campus;
    private String title;
    private ArrayList<Section> sections;
    private HashSet<String> requirements; // Pomona requirements only
    private HashSet<String> instructors;
    private HashSet<String> timeSlots;

    public Courses(String department, int number, String suffix, String campus, String title) {
        this.department = department;
        this.campus = campus;
        this.title = title;

        id = department + " " + Integer.toString(number) + suffix + " " + campus;

    }

    public void addSection(Section s) {
        sections.add(s);
    }
}
