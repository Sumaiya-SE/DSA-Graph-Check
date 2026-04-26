// UOW Student ID: W2120015
// IIT Student ID: 20230010
// Name: Sumaiya Shahudeen
// Main.java - Entry point for the Acyclicity Checker

/*
Compile First and then Run with an input file:
How to compile (from the AcyclicityChecker folder):
    javac -d out src/*.java

How to run:
    format: java -cp out Main <input-file-name>
Example:
    java -cp out Main benchmarks\cyclic\c_80_0.txt
*/    

public class Main {
    public static void main(String[] args) {
        // Check for input file argument
        if (args.length < 1) {
            System.out.println("Usage: java Main <input-file>");
            System.out.println("Example: java -cp out AcyclicChecker.Main benchmarks\\acyclic\\a_40_0.txt");
            return;
        }

        String filename = args[0];
        System.out.println("\nInput file: " + filename);

        /*
        Task 3: Parse the graph from the input file
        GraphParser reads the vertex count from line 1, then reads each
        edge line and calls addEdge() to build the graph structure.
        */

        DirectedGraph graph;
        try {
            graph = GraphParser.parse(filename);
        } catch (Exception e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        int initialVertexCount = graph.vertexCount(); // Capture count here to report before parsing
        System.out.println("Total vertices (V): " + initialVertexCount);

        /* 
        Tasks 4 & 5: Run the acyclicity check with timing
        The timer starts immediately before the algorithm and stops immediately after, 
        so only the algorithm time is measured (file parsing time is excluded). 
        */

        long start = System.nanoTime();

        CycleChecker.Result result = CycleChecker.isAcyclic(graph);

        long now = System.nanoTime();
        double elapsed = (now - start) / 1_000_000_000.0;     
        // Print execution time and complexity analysis
        System.out.printf("\nExecution time: %.3f seconds%n", elapsed);

        // if the graph is acyclic, print YES. Otherwise, print NO and the cycle found.
        if (result.acyclic) {
            System.out.println("\nANSWER: YES — The graph is acyclic\n.");
        } else {
            System.out.println("\nANSWER: NO — The graph is cyclic\nCycle found: " + CycleChecker.formatCycle(result.cycle) + "\n");
        } 
    }
}