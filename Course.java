import java.util.ArrayList;
import java.util.HashSet;
import java.util.Arrays;

/**
 * A Course is one class offered next semester, like CSCI 62 PO.
 * It combines all of the sections of that class, so it keeps track of
 * every instructor, Pomona requirement, and time slot across them.
 * Each Course is one node in our graph.
 */
public class Course {

    /** The department, then the number and suffix, and then the campus initials, e.g. "CSCI 62L PO". */
    private String id;
    private String department;
    private String campus;
    private String title;
    private ArrayList<Section> sections;
    /** Only Pomona requirements are stored here. */
    private HashSet<String> requirements;
    private HashSet<String> instructors;
    private HashSet<String> timeSlots;

    /** The Pomona requirement tags we count. This set is shared by all courses. */
    private static final HashSet<String> POMONA_REQUIREMENTS = new HashSet<>(Arrays.asList("1A1", "1A2", "1A3", "1A4", "1A5", "1A6", "1WIR", "1FL", "1SIR", "1ADR", "1PE"));
    /** Names used when a course has no real instructor yet. These are skipped. This set is shared by all courses. */
    private static final HashSet<String> PLACEHOLDER_INSTRUCTORS = new HashSet<>(Arrays.asList("Staff", "Scripps Staff", "Faculty TBD", "Registrar Staff"));

    /**
     * Constructor. Makes a course with no sections yet.
     * @param department the department, e.g. "CSCI"
     * @param number the course number, e.g. 62
     * @param suffix the letter after the number, e.g. "L" for a lab, or "" if there is none
     * @param campus the campus initials, e.g. "PO"
     * @param title the course title
     */
    public Course(String department, int number, String suffix, String campus, String title) {
        this.department = department;
        this.campus = campus;
        this.title = title;

        id = department + " " + Integer.toString(number) + suffix + " " + campus;

        sections = new ArrayList<Section>();
        requirements = new HashSet<String>();
        instructors = new HashSet<String>();
        timeSlots = new HashSet<String>();

    }

    /**
     * Adds a section to this course. Along with storing the section, it:
     * keeps any of the section's area tags that are Pomona requirements,
     * adds the section's time slots, and adds the section's instructors
     * (skipping placeholders like "Staff").
     * Since these are HashSets, nothing gets added twice.
     * @param s the section to add
     */
    public void addSection(Section s) {
        sections.add(s);
        for (String area : s.getAreas()){
            if (POMONA_REQUIREMENTS.contains(area)){
                requirements.add(area);
            }
        }
        timeSlots.addAll(s.getTimeSlots());

        for (String instructor : s.getInstructors()){
            if (!PLACEHOLDER_INSTRUCTORS.contains(instructor)){
                instructors.add(instructor);
            }
        }
    }

    /**
     * 
     * @return course's id, e.g. "CSCI 62 PO"
     */
    public String getId(){
        return id;
    }

    /**
     * 
     * @return course's Pomona requirements
     */
    public HashSet<String> getRequirements(){
        return requirements;
    }

    /**
     * 
     * @return course's title
     */
    public String getTitle(){
        return title;
    }

    /**
     * 
     * @return course's department
     */
    public String getDepartment(){
        return department;
    }

    /**
     * 
     * @return course's campus initials
     */
    public String getCampus(){
        return campus;
    }

    /**
     * 
     * @return course's sections
     */
    public ArrayList<Section> getSections(){
        return sections;
    }

    /**
     * 
     * @return course's instructors, not including placeholders
     */
    public HashSet<String> getInstructors(){
        return instructors;
    }

    /**
     * 
     * @return course's time slots across all of its sections
     */
    public HashSet<String> getTimeSlots(){
        return timeSlots;
    }

    /**
     * 
     * @return how many Pomona requirements the course fulfills
     */
    public int numRequirements(){
        return requirements.size();
    }

    /**
     * 
     * to-string method
     * @return the course's id, title, requirements, and instructors
     */
    public String toString(){
        return id + ": " + title + " " + requirements + instructors;
    }
}