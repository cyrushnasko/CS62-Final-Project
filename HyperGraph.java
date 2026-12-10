import java.util.ArrayList;
import java.util.HashMap;

/**
 * HyperGraph is our graph of courses. Each course is a vertex, and is idneitified
 * by its index in the courses list. Two courses that have anything in common
 * share one Edge, which keeps track of every connection between them.
 * The graph is stored as an adjacency list.
 */
public class HyperGraph {

    private ArrayList<Course> courses;
    /** Lets us find a course's index from its id, for ex: "CSCI 62 PO". */
    private HashMap<String, Integer> idToIndex;
    /** adj.get(x) is the list of edges touching course x */
    private ArrayList<ArrayList<Edge>> adj;
    /** Every edge in the graph, stored once. */
    private ArrayList<Edge> edges;
    /** Finds the edge between two courses, using the key from edgeKey. */
    private HashMap<String, Edge> edgeLookup;

    /**
     * Makes a graph with one vertex per course, no edges added here. 
     * @param courses the courses in the graph, in the order they should be numbered (indexed).
     */
    public HyperGraph(ArrayList<Course> courses) {
        this.courses = courses;
        idToIndex = new HashMap<String, Integer>();
        adj = new ArrayList<ArrayList<Edge>>();
        edges = new ArrayList<Edge>();
        edgeLookup = new HashMap<String, Edge>();

        for (int i = 0; i < courses.size(); i++){
            idToIndex.put(courses.get(i).getId(), i);
            adj.add(new ArrayList<Edge>());
        }
    }

    /**
     * Adds a connection between two courses. If they don't have an edge yet,
     * a new one is made and added to both of their adjacency lists.
     * Otherwise the connection is added to the edge they already share.
     * A course can't be connected to itself so we will ignore that specific edge case
     * @param u the index of the first course
     * @param v the index of the second course
     * @param type the type of connection, ex: SAME_REQUIREMENT
     * @param value what the two courses share
     */
    public void addConnection(int u, int v, EdgeType type, String value){
        if (u == v){
            return;
        }
        Edge e = getEdge(u, v);
        if (e == null){
            e = new Edge(u, v);
            adj.get(u).add(e);
            adj.get(v).add(e);
            edges.add(e);
            edgeLookup.put(edgeKey(u, v), e);
        }
        e.addConnection(type, value);
    }

    /**
     * THis method creates a key for the edge between two courses. The smaller index always
     * goes first, so u and v give the same key in either order, every time. 
     * @param u the index of one course
     * @param v the index of the other course
     * @return a key like "12-845"
     */
    private String edgeKey(int u, int v){
        if (u < v){
            return u + "-" + v;
        }
        return v + "-" + u;
    }

    /**
     * 
     * @param u the index of one course
     * @param v the index of the other course
     * @return the edge between the two courses, or null if there isn't one
     */
    public Edge getEdge(int u, int v){
        return edgeLookup.get(edgeKey(u, v));
    }

    /**
     * 
     * @param u the index of one course
     * @param v the index of the other course
     * @return true if the two courses have an edge connecting them (are adjacent)
     */
    public boolean edgeExists(int u, int v){
        return getEdge(u, v) != null;
    }

    /**
     * 
     * @param v the index of a course
     * @return the edges touching that course
     */
    public ArrayList<Edge> adj(int v){
        return adj.get(v);
    }

    /**
     * 
     * @param id a course id, such as "CSCI 62 PO"
     * @return the index of that course, and in the case where the course id does not match it returns -1. 
     */
    public int indexOf(String id){
        if (!idToIndex.containsKey(id)){
            return -1;
        }
        return idToIndex.get(id);
    }

    /**
     * 
     * @param i the index of a course
     * @return the course at that index
     */
    public Course getCourse(int i){
        return courses.get(i);
    }

    /**
     * 
     * @return every course in the graph
     */
    public ArrayList<Course> getCourses(){
        return courses;
    }

    /**
     * 
     * @return every edge in the graph, each one listed once
     */
    public ArrayList<Edge> getEdges(){
        return edges;
    }

    /**
     * 
     * @return the number of courses in the graph
     */
    public int numberOfVertices(){
        return courses.size();
    }

    /**
     * 
     * @return the number of edges in the graph
     */
    public int numberOfEdges(){
        return edges.size();
    }
}