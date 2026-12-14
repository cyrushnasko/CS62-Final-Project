import java.util.ArrayDeque;

/**
 * Queries has the features of our project
 * Each method answers one question about the graph and prints the answer.
 */
public class Queries {

    /**
     * Feature 1. Prints the courses that fulfill the most Pomona requirements
     * @param graph the graph of courses
     */
    public static void mostRequirements(HyperGraph graph){
        int most = 0;
        for (Course c : graph.getCourses()){
            most = Math.max(most, c.numRequirements());
        }

        System.out.println("These courses fulfill " + most + " Pomona requirements:");
        for (Course c : graph.getCourses()){
            if (c.numRequirements() == most){
                System.out.println("  " + c);
            }
        }
    }

    /**
     * Feature 2. Prints the courses that share the most connections with
     * the input course
     * @param graph the graph of courses
     * @param id the id of the course such as "CSCI 62 PO"
     */
    public static void mostSimilarTo(HyperGraph graph, String id){
        int start = graph.indexOf(id);
        if (start == -1){
            System.out.println("Could not find " + id);
            return;
        }

        int most = 0;
        for (Edge e : graph.adj(start)){
            most = Math.max(most, e.numConnections());
        }

        System.out.println("Most similar to " + id + " (" + most + " connections):");
        for (Edge e : graph.adj(start)){
            if (e.numConnections() == most){
                System.out.println("  " + graph.getCourse(e.other(start)).getId() + ": " + e);
            }
        }
    }

    /**
     * Feature 3, part a) Prints how many steps apart two input courses are, and the path
     * between them.
     * @param graph the graph of courses
     * @param fromId the id of the starting course
     * @param toId the id of the course that the path will end at
     */
    public static void distance(HyperGraph graph, String fromId, String toId){
        int start = graph.indexOf(fromId);
        int end = graph.indexOf(toId);
        if (start == -1 || end == -1){
            System.out.println("Could not find one of those courses.");
            return;
        }

        // we run BFS from the end, so following edgeTo from the start
        // walks the path in the right order
        int[] distTo = new int[graph.numberOfVertices()];
        int[] edgeTo = new int[graph.numberOfVertices()];
        bfs(graph, end, distTo, edgeTo);

        if (distTo[start] == -1){
            System.out.println(fromId + " and " + toId + " are not connected by any path.");
            return;
        }

        System.out.println("Distance from " + fromId + " to " + toId + ": " + distTo[start]);
        int current = start;
        while (current != end){
            int next = edgeTo[current];
            System.out.println("  " + graph.getCourse(current).getId() + " -> " + graph.getCourse(next).getId() + ": " + graph.getEdge(current, next));
            current = next;
        }
    }

    /**
     * Feature 3, part b) Prints the pairs of courses with the most connections
     * between them.
     * @param graph the graph of courses
     */
    public static void mostSimilarPair(HyperGraph graph){
        int most = 0;
        for (Edge e : graph.getEdges()){
            most = Math.max(most, e.numConnections());
        }

        System.out.println("Most similar courses (" + most + " connections):");
        for (Edge e : graph.getEdges()){
            if (e.numConnections() == most){
                System.out.println("  " + graph.getCourse(e.from()).getId() + " and " + graph.getCourse(e.to()).getId() + ": " + e);
            }
        }
    }

    /**
     * Feature 3, part c) Runs BFS from every course to find the two courses that are
     * the most steps apart. Courses that can't reach each other are skipped, then it 
     * prints one example pair and how many pairs are tied with it.
     * @param graph the graph of courses
     */
    public static void leastSimilarPair(HyperGraph graph){
        int n = graph.numberOfVertices();
        int[] distTo = new int[n];
        int[] edgeTo = new int[n];

        int farthest = 0;
        int count = 0;
        String example = "";

        for (int start = 0; start < n; start++){
            bfs(graph, start, distTo, edgeTo);
            // only look at courses after start, so each pair is counted once
            for (int end = start + 1; end < n; end++){
                if (distTo[end] > farthest){
                    farthest = distTo[end];
                    count = 1;
                    example = graph.getCourse(start).getId() + " and " + graph.getCourse(end).getId();
                }else if (distTo[end] == farthest){
                    count++;
                }
            }
        }

        System.out.println("Least similar courses are " + farthest + " steps apart, for example " + example + ".");
        System.out.println(count + " pairs are that far apart.");
    }

    /**
     * BFS starting from one course
     * Afterwards, distTo[v] is how many steps course v is from the starting course, and
     * (-1 if it can't be reached), and edgeTo[v] is the course right
     * before v on the way there.
     * @param graph the graph of courses
     * @param start the index of the course to start from
     * @param distTo filled in with the distance to every course
     * @param edgeTo filled in with the course before every course
     */
    private static void bfs(HyperGraph graph, int start, int[] distTo, int[] edgeTo){
        for (int v = 0; v < distTo.length; v++){
            distTo[v] = -1;
        }
        ArrayDeque<Integer> q = new ArrayDeque<Integer>();
        q.addLast(start);
        distTo[start] = 0;

        while (!q.isEmpty()){
            int v = q.removeFirst();
            for (Edge e : graph.adj(v)){
                int adj = e.other(v);
                // distTo is -1 if we haven't visited it yet
                if (distTo[adj] == -1){
                    distTo[adj] = distTo[v] + 1;
                    edgeTo[adj] = v;
                    q.addLast(adj);
                }
            }
        }
    }
}