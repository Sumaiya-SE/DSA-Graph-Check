// UOW Student ID: W2120015
// IIT Student ID: 20230010
// Name: Sumaiya Shahudeen
// CycleChecker.java - Sink elimination algorithm + DFS cycle finder

import java.util.*;

/*
 This code uses two methods on a DirectedGraph:
 1. isAcyclic()
    - Checks if the graph has no cycles using the sink removal method.
 2. findCycle()
    - Uses DFS to detect and return a cycle path if one exists.

 Sink Elimination Idea:
 - An acyclic graph always has at least one sink 
   (a node with no outgoing edges).
 Steps:
   1. If the graph is empty → it is acyclic.
   2. If no sink exists → the graph contains a cycle.
   3. Remove a sink and repeat the process.
 - Removing sinks does not affect existing cycles.

 Cycle Detection (DFS):
 - If a cycle exists, DFS is used to find and return the actual cycle path.
*/

public class CycleChecker {

    // Result object returned by isAcyclic().
    // Contains the yes/no answer and, if cyclic, the cycle path.
    public static class Result {
        public final boolean acyclic;
        public final List<Integer> cycle;

        public Result(boolean acyclic, List<Integer> cycle) {
            this.acyclic = acyclic;
            this.cycle = cycle;
        }
    }

    // Main method to check if the graph is acyclic using sink elimination.
    public static Result isAcyclic(DirectedGraph original) {
        // Work on a copy so the original graph is preserved
        DirectedGraph graph = deepCopy(original); 

        System.out.println("\n--- Sink Elimination Algorithm ---");
        int step = 1;

        //Step 1: Repeat until the graph is empty
        while (!graph.isEmpty()) {
            int sink = graph.findSink();

            if (sink == -1) {
                // No sink found - graph is cyclic
                System.out.println("\nNo sink found in the remaining graph. Result: Graph is cyclic.");
                List<Integer> cycle = findCycle(graph);
                return new Result(false, cycle);
            }

            // Sink found - remove it and continue
            System.out.println("Step " + step + ": Found sink : " + sink + ". Removing " + sink + " from the graph.");
            graph.removeVertex(sink);
            step++;
        }

        return new Result(true, null);
    }

    // Uses DFS to find a cycle in the graph, if one exists.
    public static List<Integer> findCycle(DirectedGraph graph) {
        Map<Integer, Integer> colour = new HashMap<>(); 
        for (int v : graph.getVertices()) colour.put(v, 0);

        // Start DFS from each unvisited vertex
        for (int start : graph.getVertices()) {
            if (colour.get(start) == 0) {
                List<Integer> stack = new ArrayList<>();
                List<Integer> cycle = dfs(start, graph, colour, stack);
                if (cycle != null) return cycle;
            }
        }
        // No cycle found (should not happen if called correctly)
        return Collections.emptyList();
    }

    // Helper method for DFS cycle detection. Returns the cycle path if found.
    private static List<Integer> dfs(int v, DirectedGraph graph, Map<Integer, Integer> colour, List<Integer> stack) {
        // Mark the vertex as being visited (grey)
        colour.put(v, 1); // Grey
        stack.add(v);

        for (int w : graph.getOutgoing(v)) {
            // If we encounter a grey vertex, we found a cycle
            if (colour.get(w) == 1) return extractCycle(stack, w);
            // If we encounter a white vertex, continue DFS
            if (colour.get(w) == 0) {
                List<Integer> cycle = dfs(w, graph, colour, stack);
                if (cycle != null) return cycle;
            }
        }

        // Mark the vertex as fully processed (black) and remove it from the stack
        colour.put(v, 2); // Black
        stack.remove(stack.size() - 1);
        return null;
    }

    public static String formatCycle(List<Integer> cycle) {
        if (cycle == null || cycle.isEmpty()) return "No cycle";

        StringBuilder result = new StringBuilder();

        // Format the cycle as "v1 > v2 > v3 > v1..."
        for (int i = 0; i < cycle.size(); i++) {
            result.append(cycle.get(i));

            if (i < cycle.size() - 1) {
                result.append(" > ");
            }
        }

        return result.toString();
    }

    // Extracts the cycle path from the DFS stack starting from the cycle start vertex.
    private static List<Integer> extractCycle(List<Integer> stack, int cycleStart) {
        List<Integer> cycle = new ArrayList<>();
        boolean found = false;
        for (int v : stack) {
            if (v == cycleStart) found = true;
            if (found) cycle.add(v);
        }
        cycle.add(cycleStart);
        return cycle;
    }

    // Creates a deep copy of the graph to avoid modifying the original.
    private static DirectedGraph deepCopy(DirectedGraph original) {
        DirectedGraph copy = new DirectedGraph();
        for (int v : original.getVertices()) copy.addVertex(v);
        for (int v : original.getVertices()) {
            for (int w : original.getOutgoing(v)) copy.addEdge(v, w);
        }
        return copy;
    }
}