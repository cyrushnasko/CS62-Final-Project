import java.util.ArrayList;
import java.util.HashSet;


public class Section {
    
    private int sectionNumber;
    private ArrayList<String> instructors;
    private HashSet<String> areas;
    private ArrayList<String> timeSlots;

    public Section(int sectionNumber, ArrayList<String> instructors, HashSet<String> areas, ArrayList<String> timeSlots) {
        this.sectionNumber = sectionNumber;
        this.instructors = instructors;
        this.areas = areas;
        this.timeSlots = timeSlots;
    }

    public int getSectionNumber() {
        return sectionNumber;
    }

    public ArrayList<String> getInstructors() {
        return instructors;
    }

    public HashSet<String> getAreas() {
        return areas;
    }

    public ArrayList<String> getTimeSlots() {
        return timeSlots;
    }

    private String secondsToTime(int seconds) {
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        return Integer.toString(hours) + ":" + Integer.toString(minutes);
    }

    public String toString() {
        return "Section +"
    }
}
