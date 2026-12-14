import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;

public class GraphVisualizer {
    
       public static void visualize(HyperGraph graph) {

            // tell GraphStream to use swing to display the graph
            System.setProperty("org.graphstrem.ui", "swing");

            // empty graph for GraphStream
            Graph visualizedGraph = new SingleGraph("Visual Graph");

            // create a node for every course in the hypergraph
            for (Course courses : graph.getCourses()) {
                Node currentNode = visualizedGraph.addNode(courses.getId());
                // set the node's label to be the course name and number
                currentNode.setAttribute("ui.label", courses.getId());

            }

            for (Edge edges : graph.getEdges()) {
                
            }
        
    }
}
