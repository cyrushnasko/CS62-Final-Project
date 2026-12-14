import java.util.ArrayList;
import java.util.HashSet;


public class Section {
    
    private int sectionNumber;
    private ArrayList<String> instructors;
    private HashSet<String> areas;
    private ArrayList<String> timeSlots;


    /**
     * Constructor
     * @param sectionNumber
     * @param instructors
     * @param areas
     * @param timeSlots
     */
    public Section(int sectionNumber, ArrayList<String> instructors, HashSet<String> areas, ArrayList<String> timeSlots) {
        this.sectionNumber = sectionNumber;
        this.instructors = instructors;
        this.areas = areas;
        this.timeSlots = timeSlots;
    }

    /**
     * 
     * @return course's section number
     */
    public int getSectionNumber() {
        return sectionNumber;
    }

    /**
     * 
     * @return course's instructors
     */
    public ArrayList<String> getInstructors() {
        return instructors;
    }

    /**
     * 
     * @return course's area requirements
     */
    public HashSet<String> getAreas() {
        return areas;
    }

    /**
     * 
     * @return course's time slots
     */
    public ArrayList<String> getTimeSlots() {
        return timeSlots;
    }

    /**
     * HyperSchedule stores time slots in seconds after midnight. 
     * This is a helper function that converts that integer into a readable time slot
     * After we realized that we had to parse the JSON file in python, we decided to do the conversion when we parse the data, 
     * so this method never actually gets used. 
     * @param seconds
     * @return string of the readable time slot
     */
    public static String secondsToTime(int seconds) {
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        if (minutes < 10){
            return Integer.toString(hours) + ":0" + Integer.toString(minutes);
        }
        return Integer.toString(hours) + ":" + Integer.toString(minutes);
    }

    /**    
     * 
     * to-string method
     * @return string
     */
    public String toString() {
        return "Section: " + Integer.toString(sectionNumber) + " " + timeSlots + instructors;
        //
    }
}
