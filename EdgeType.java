/**
 * The different ways two courses can be connected in our graph, all explained below. There are only 4 types of connections. 
 */
public enum EdgeType {
    /** Both courses fulfill the same Pomona requirement. */
    SAME_REQUIREMENT,
    /** Both courses are taught by the same instructor. */
    SAME_INSTRUCTOR,
    /** Both courses are in the same department at the same campus. */
    SAME_DEPARTMENT,
    /** Both courses have a section that starts at the same time on the same day. */
    SAME_TIME
}