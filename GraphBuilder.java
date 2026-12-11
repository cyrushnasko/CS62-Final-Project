import java.util.ArrayList;

/**
 * GraphBuilder turns a list of courses into a HyperGraph, by
 * comparing each pair of courses, and adding a new connection for
 * everything the two courses have in common
 */
public class GraphBuilder {

    /**
     * Builds the graph from a list of courses.
     * @param courses the courses to put in the graph 
     * @return a graph with every connection between the courses added
     */
    public static HyperGraph build(ArrayList<Course> courses){
        HyperGraph graph = new HyperGraph(courses);

        // j starts at i + 1 so each pair is only compared once
        for (int i = 0; i < courses.size(); i++){
            for (int j = i + 1; j < courses.size(); j++){
                compare(graph, i, j);
            }
        }
        return graph;
    }

    /**
     * Compares two courses in our graph, and adds a connection to the graph correlating with the courses
     * similarities
     * @param graph the graph to add the connections to
     * @param i the index of the first course
     * @param j the index of the second course
     */
    private static void compare(HyperGraph graph, int i, int j){
        Course a = graph.getCourse(i);
        Course b = graph.getCourse(j);

        for (String requirement : a.getRequirements()){
            if (b.getRequirements().contains(requirement)){
                graph.addConnection(i, j, EdgeType.SAME_REQUIREMENT, requirement);
            }
        }

        for (String instructor : a.getInstructors()){
            if (b.getInstructors().contains(instructor)){
                graph.addConnection(i, j, EdgeType.SAME_INSTRUCTOR, instructor);
            }
        }

        if (a.getDepartment().equals(b.getDepartment()) && a.getCampus().equals(b.getCampus())){
            graph.addConnection(i, j, EdgeType.SAME_DEPARTMENT, a.getDepartment() + " " + a.getCampus());
        }

        for (String timeSlot : a.getTimeSlots()){
            if (b.getTimeSlots().contains(timeSlot)){
                graph.addConnection(i, j, EdgeType.SAME_TIME, timeSlot);
            }
        }
    }
}