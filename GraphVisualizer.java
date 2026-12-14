import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.ui.view.Viewer;


/**
 * The GraphVisualizer class provides methods for either 
 * visualizing the entire graph or just one course and its connections.
 * 
 * We utilize GraphStream to visualize our graphs. Its files can be found in "lib"
 * 
 * PSA: visualizing the entire graph is incredibly messy, so it is recommended 
 * to visualize one course and its connections. 
 */
public class GraphVisualizer {
    
    /**
     * Method for visualizing the entire graph
     * @param graph the entire HyperGraph of courses
     */
    public static void visualize(HyperGraph graph) {

        // tell GraphStream to use swing to display the graph
        System.setProperty("org.graphstream.ui", "swing");

        // empty graph for GraphStream
        Graph visualizedGraph = new SingleGraph("Visual Graph");

        // create a node for every course in the hypergraph
        for (Course courses : graph.getCourses()) {
            Node currentNode = visualizedGraph.addNode(courses.getId());
            // set the node's label to be the course name and number
            currentNode.setAttribute("ui.label", courses.getId());

        }

        // copy every edge in the hypergraph into GraphStream
        for (Edge edges : graph.getEdges()) {
            // retrieve IDs for the connected courses 
            String course1ID = graph.getCourse(edges.from()).getId();
            String course2ID = graph.getCourse(edges.to()).getId();

            // add the edge between course1 & course2
            org.graphstream.graph.Edge currentEdge = visualizedGraph.addEdge(course1ID + "-" + course2ID, course1ID, course2ID);

            // adjust edge thickness based on # of connections (more connections -> more thickness)
            currentEdge.setAttribute("ui.style", "size: " + edges.numConnections() + "px;");
        }

        // display graph
        Viewer viewer = visualizedGraph.display();
        // closing the window should only close the window, not quit the whole program
        viewer.setCloseFramePolicy(Viewer.CloseFramePolicy.HIDE_ONLY);
    }

    /**
     * Method for visualizing one course and its connections
     * @param graph the entire HyperGraph of courses
     * @param courseID selected course for examination
     */
    public static void visualizeNeighbors(HyperGraph graph, String courseID) {
        // index of selected course
        int index = graph.indexOf(courseID);
        // if the course does not exist
        if (index == -1) {
            System.out.println("Not a valid Spring 2027 course");
            return;
        }

        // tell GraphStream to use swing to display the graph
        System.setProperty("org.graphstream.ui", "swing");
        // create new graph for visualization
        Graph visualizedGraph = new SingleGraph("Course Neighbors");

        // add original node/course
        Node courseNode = visualizedGraph.addNode(courseID);
        courseNode.setAttribute("ui.label", courseID);
        // make the node blue and larger to establish it as the starting node
        courseNode.setAttribute("ui.style", "fill-color: blue; size: 20px;");

        // loop over every adjacent edge 
        for (Edge adjEdges : graph.adj(index)) {
            int adjIndex = adjEdges.other(index);
            String adjID = graph.getCourse(adjIndex).getId();   // course ID of each neighbor

            // add neighboring nodes to the graph
            Node adjNode = visualizedGraph.addNode(adjID);
            adjNode.setAttribute("ui.label", adjID);

            // add the edge between the selected course and its neighbor
            org.graphstream.graph.Edge currentEdge = visualizedGraph.addEdge(courseID + "-" + adjID, courseID, adjID);

            // adjust edge thickness based on # of connections 
            currentEdge.setAttribute("ui.style", "size: " + adjEdges.numConnections() + "px;");

        }

        // display graph
        Viewer viewer = visualizedGraph.display();
        // closing the window should only close the window, not quit the whole program
        viewer.setCloseFramePolicy(Viewer.CloseFramePolicy.HIDE_ONLY);
    }
}
