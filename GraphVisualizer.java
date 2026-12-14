import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;

public class GraphVisualizer {
    
        /**
         * 
         * @param graph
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
            visualizedGraph.display();
        
    }
}
