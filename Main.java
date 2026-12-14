import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main runs our project. It loads the courses, builds the graph, and then
 * shows a menu so the user can pick which question to ask.
 */
public class Main {

    /**
     * Loads the data, builds the graph, and runs the menu until the user quits.
     * @param args not used
     */
    public static void main(String[] args){
        ArrayList<Course> courses = DataLoader.load("data/SP2027.txt");
        HyperGraph graph = GraphBuilder.build(courses);
        System.out.println("Loaded " + graph.numberOfVertices() + " courses and " + graph.numberOfEdges() + " edges.");

        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println();
            System.out.println("1. Courses that fulfill the most requirements");
            System.out.println("2. Most similar course to a course");
            System.out.println("3. Distance between two courses");
            System.out.println("4. Most similar pair of courses");
            System.out.println("5. Least similar pair of courses");
            System.out.println("6. Visualize entire course graph");
            System.out.println("7. Visualize a course and all of its connections");
            System.out.println("8. Quit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            // course ids are made uppercase so "csci 62 po" still works
            if (choice.equals("1")){
                Queries.mostRequirements(graph);
            }else if (choice.equals("2")){
                System.out.print("Course (e.g. CSCI 62 PO): ");
                Queries.mostSimilarTo(graph, scanner.nextLine().trim().toUpperCase());
            }else if (choice.equals("3")){
                System.out.print("First course: ");
                String fromId = scanner.nextLine().trim().toUpperCase();
                System.out.print("Second course: ");
                String toId = scanner.nextLine().trim().toUpperCase();
                Queries.distance(graph, fromId, toId);
            }else if (choice.equals("4")){
                Queries.mostSimilarPair(graph);
            }else if (choice.equals("5")){
                Queries.leastSimilarPair(graph);
            }else if (choice.equals("6")){
                GraphVisualizer.visualize(graph);
            }else if (choice.equals("7")){
                System.out.print("Please provide course (ex: CSCI 62 PO): ");
                String chosenCourseID = scanner.nextLine().trim().toUpperCase();
                GraphVisualizer.visualizeNeighbors(graph, chosenCourseID);
            }else if (choice.equals("8")){
                break;
            }else{
                System.out.println("Please type a number from 1 to 8");
            }
        }
        scanner.close();
        // a graph window keeps the program running, so we end it ourselves
        System.exit(0);
    }
}