import java.util.ArrayList;
import java.util.HashMap;

/**
 * An Edge connects two courses that have something in common.
 * Instead of making a new edge for each type of connection, one Edge holds all of
 * the connections between the same two courses. 
 * The courses are stored by their index
 */
public class Edge {

    private int u;
    private int v;
    /** Each type maps to the values the two courses share, for example: SAME_REQUIREMENT can have: [1A2, 1ADR]. */
    private HashMap<EdgeType, ArrayList<String>> connections;

    /**
     * Constructor, makes an edge between two courses with no connections yet.
     * @param u the index of the first course
     * @param v the index of the second course
     */
    public Edge(int u, int v) {
        this.u = u;
        this.v = v;
        connections = new HashMap<EdgeType, ArrayList<String>>();
    }

    /**
     * Adds a connection to this edge. If this is the first connection of
     * this type, a new list is made for it
     * @param type the type of connection, for example SAME_INSTRUCTOR
     * @param value what the two courses share, for example "Name of shared professor"
     */
    public void addConnection(EdgeType type, String value){
        if (!connections.containsKey(type)){
            connections.put(type, new ArrayList<String>());
        }
        connections.get(type).add(value);
    }

    /**
     * Counts how similar the two courses are. Every shared requirement counts
     * as one connection. Instructor, department, and time each count as at most
     * one, so courses with lots of shared instructors or time slots don't
     * take over (such as certain senior seminars with tons of teachers listed). 
     * @return the number of connections between the two courses
     */
    public int numConnections(){
        int count = 0;
        for (EdgeType type : connections.keySet()){
            if (type == EdgeType.SAME_REQUIREMENT){
                count += connections.get(type).size();
            }else{
                count += 1;
            }
        }
        return count;
    }

    /**
     * Since the same edge is stored in both courses adjacency lists,
     * this gives back whichever end of the edge we didn't start from.
     * @param x the index of one course on this edge
     * @return the index of the other course
     */
    public int other(int x){
        if (x == u){
            return v;
        }
        return u;
    }

    /**
     * 
     * @return the index of the first course
     */
    public int from(){
        return u;
    }

    /**
     * 
     * @return the index of the second course
     */
    public int to(){
        return v;
    }

    /**
     * 
     * @return all of the connections, grouped by type
     */
    public HashMap<EdgeType, ArrayList<String>> getConnections(){
        return connections;
    }

    /**
     * to string method, types are always printed in the same order.
     * @return each type of connection followed by the shared values
     */
    public String toString(){
        String result = "";
        for (EdgeType type : EdgeType.values()){
            if (connections.containsKey(type)){
                result += type + " " + connections.get(type) + " ";
            }
        }
        return result.trim();
    }
}