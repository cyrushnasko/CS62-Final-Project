import java.util.ArrayList;
import java.util.HashSet;

/**
 * A Section is one offering of a course, like section 1 of CSCI 62 PO.
 * It keeps track of who teaches it, which area tags it has, and when it meets.
 * A Course is made up of one or more Sections.
 */
public class Section {

    private int sectionNumber;
    private ArrayList<String> instructors;
    /** Every area tag from Hyperschedule, not just the Pomona requirements. */
    private HashSet<String> areas;
    /** A day and a start time, for example: "T 13:15". */
    private ArrayList<String> timeSlots;


    /**
     * Constructor. Makes a section from one line of our data file.
     * @param sectionNumber the section number
     * @param instructors the names of the instructors teaching this section
     * @param areas the area tags for this section, for example: "1A5"
     * @param timeSlots when the section meets, for example: "T 13:15"
     */
    public Section(int sectionNumber, ArrayList<String> instructors, HashSet<String> areas, ArrayList<String> timeSlots) {
        this.sectionNumber = sectionNumber;
        this.instructors = instructors;
        this.areas = areas;
        this.timeSlots = timeSlots;
    }

    /**
     * 
     * @return section's number
     */
    public int getSectionNumber() {
        return sectionNumber;
    }

    /**
     * 
     * @return section's instructors, including placeholders like "Staff"
     */
    public ArrayList<String> getInstructors() {
        return instructors;
    }

    /**
     * 
     * @return section's area tags
     */
    public HashSet<String> getAreas() {
        return areas;
    }

    /**
     * 
     * @return section's time slots
     */
    public ArrayList<String> getTimeSlots() {
        return timeSlots;
    }

    /**
     * 
     * to-string method
     * @return the section's number, time slots, and instructors
     */
    public String toString() {
        return "Section: " + Integer.toString(sectionNumber) + " " + timeSlots + instructors;
    }
}