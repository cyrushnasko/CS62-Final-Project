import java.util.ArrayList;
import java.util.HashSet;
import java.util.Arrays;

public class Course {

    private String id; // represents the department, then the number & suffix, and then the campus initials
    private String department;
    private String campus;
    private String title;
    private ArrayList<Section> sections;
    private HashSet<String> requirements; // Pomona requirements only
    private HashSet<String> instructors;
    private HashSet<String> timeSlots;
    //below are static sets that are shared and the same among all courses, used to handle the Pomona Requirements and the palceholder professors that some courses have
    private static final HashSet<String> POMONA_REQUIREMENTS = new HashSet<>(Arrays.asList("1A1", "1A2", "1A3", "1A4", "1A5", "1A6", "1WIR", "1FL", "1SIR", "1ADR", "1PE"));
    private static final HashSet<String> PLACEHOLDER_INSTRUCTORS = new HashSet<>(Arrays.asList("Staff", "Scripps Staff", "Faculty TBD", "Registrar Staff"));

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

    public void addSection(Section s) {
        sections.add(s); //add the section to the sections arraylist
        //now we will loop through each area tag in the section, and if they match a tag in the POMONA_REQUIREMENTS, we add it to requirements
        for (String area : s.getAreas()){
            if (POMONA_REQUIREMENTS.contains(area)){
                requirements.add(area);
            }
        }
        //now we add the timeslots to the the timeslots hashset
        timeSlots.addAll(s.getTimeSlots());

        for (String instructor : s.getInstructors()){
            if (!PLACEHOLDER_INSTRUCTORS.contains(instructor)){
                instructors.add(instructor);
            }
        }
    }

    public String getId(){
        return id;
    }

    public HashSet<String> getRequirements(){
        return requirements;
    }

    public String getTitle(){
        return title;
    }

    public String getDepartment(){
        return department;
    }

    public String getCampus(){
        return campus;
    }

    public ArrayList<Section> getSections(){
        return sections;
    }

    public HashSet<String> getInstructors(){
        return instructors;
    }

    public HashSet<String> getTimeSlots(){
        return timeSlots;
    }

    public int numRequirements(){
        return requirements.size();
    }

    public String toString(){
        return id + ": " + title + " " + requirements + instructors;
    }
}
