// UOW Student ID: W2120015
// IIT Student ID: 20230010
// Name: Sumaiya Shahudeen
// DirectedGraph.java - Adjacency list representation of a directed graph

import java.util.*;

/*
 * Represents a directed graph using two adjacency maps:
 *  - outgoing: maps each vertex to the set of vertices it has edges TO
 *  - incoming: maps each vertex to the set of vertices that have edges TO it
 * Keeping both maps allows O(degree) vertex removal instead of O(V+E), which is important for the sink elimination algorithm.
*/

public class DirectedGraph {
    // outgoing.get(v) gives the set of vertices that v points to
    private final Map<Integer, Set<Integer>> outgoing;
    // incoming.get(v) gives the set of vertices that point to v
    private final Map<Integer, Set<Integer>> incoming;
    private final Set<Integer> vertices;

    public DirectedGraph() {
        outgoing = new HashMap<>();
        incoming = new HashMap<>();
        vertices = new HashSet<>();
    }

    // Adds a vertex to the graph if it doesn't already exist
    public void addVertex(int v) {
        if (!vertices.contains(v)) {
            vertices.add(v);
            outgoing.put(v, new HashSet<>());
            incoming.put(v, new HashSet<>());
        }
    }

    // Adds a directed edge from 'from' to 'to', adding the vertices if they don't exist
    public void addEdge(int from, int to) {
        addVertex(from);
        addVertex(to);
        outgoing.get(from).add(to);
        incoming.get(to).add(from);
    }

    // Checks if the graph has no vertices (i.e., is empty)
    public boolean isEmpty() {
        return vertices.isEmpty();
    }

    // Returns the number of vertices in the graph
    public int vertexCount() {
        return vertices.size();
    }

    // Returns a copy of the vertex set to prevent concurrent modification issues
    public Set<Integer> getVertices() {
        return new HashSet<>(vertices);
    }

    // Returns an array of vertices that the given vertex v points to (i.e., its outgoing edges)
    public int[] getOutgoing(int v) {
        Set<Integer> set = outgoing.get(v);
        if (set == null) return new int[0];
        int[] result = new int[set.size()];
        int i = 0;
        for (int w : set) result[i++] = w;
        return result;
    }

    // Finds and returns a sink vertex (one with no outgoing edges), or -1 if none exists
    public int findSink() {
        for (int v : vertices) {
            if (outgoing.get(v).isEmpty()) {
                return v;
            }
        }
        return -1;
    }

    // Removes a vertex and all its edges from the graph
    public void removeVertex(int v) {
        if (!vertices.contains(v)) return;

        // Remove references to 'v' from nodes that point to it
        for (int u : incoming.get(v)) {
            outgoing.get(u).remove(v);
        }

        // Remove references to 'v' from nodes it points to
        for (int w : outgoing.get(v)) {
            incoming.get(w).remove(v);
        }

        outgoing.remove(v);
        incoming.remove(v);
        vertices.remove(v);
    }
}