import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.HashMap;

/**
 * This class reads data/SP2027.txt and turns it into Course objects. This is required in order to build our graph from the 
 * data that we pulled from the hyperschedule api. 
 * Each line of the file is one section, so sections of the same course
 * must be combined into one course. 
 */
public class DataLoader {

    /**
     * Reads the file and makes a Course for every course in the file. 
     * @param path where the data file is, in our case, it is: "data/SP2027.txt"
     * @return every course, sorted by id. Returns an empty list if the file wasn't read
     */
    public static ArrayList<Course> load(String path){
        Scanner scanner;
        try {
            scanner = new Scanner(new File(path));
        } catch (FileNotFoundException e) {
            System.out.println("Could not read " + path);
            return new ArrayList<Course>();
        }

        ArrayList<Course> courses = new ArrayList<Course>();
        // finds a course by its id, so sections of the same course end up together
        HashMap<String, Course> coursesById = new HashMap<String, Course>();

        while (scanner.hasNextLine()){
            // department, number, suffix, campus, section, instructors, areas, time slots, title
            String[] fields = scanner.nextLine().split("\t");
            String department = fields[0];
            int number = Integer.parseInt(fields[1]);
            String suffix = fields[2];
            String campus = fields[3];
            int sectionNumber = Integer.parseInt(fields[4]);
            ArrayList<String> instructors = toList(fields[5]);
            HashSet<String> areas = new HashSet<String>(toList(fields[6]));
            ArrayList<String> timeSlots = toList(fields[7]);
            String title = fields[8];

            String id = department + " " + number + suffix + " " + campus;
            if (!coursesById.containsKey(id)){
                Course course = new Course(department, number, suffix, campus, title);
                courses.add(course);
                coursesById.put(id, course);
            }
            coursesById.get(id).addSection(new Section(sectionNumber, instructors, areas, timeSlots));
        }
        scanner.close();

        return courses;
    }

    /**
     * Splits a list field like "1A5;CSCI" into its respective items. 
     * @param field the text between two tabs
     * @return the items, or an empty list if the input is empty
     */
    private static ArrayList<String> toList(String field){
        ArrayList<String> list = new ArrayList<String>();
        if (field.isEmpty()){
            return list;
        }
        for (String item : field.split(";")){
            list.add(item);
        }
        return list;
    }
}