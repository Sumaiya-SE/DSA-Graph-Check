// UOW Student ID: W2120015
// IIT Student ID: 20230010
// Name: Sumaiya Shahudeen
// GraphParser.java - Reads a directed graph from a benchmark input file

import java.io.*;

/*
 * Parses directed graph input files into a DirectedGraph object.
 * Expected file format:
 *   Line 1:  a single integer N — the number of vertices (vertices are numbered 0 to N-1)
 *   Line 2+: two integers per line "from to" representing a directed edge from -> to
*/

public class GraphParser {
    public static DirectedGraph parse(String filename) throws IOException {
        DirectedGraph graph = new DirectedGraph();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean firstLine = true;

            // Read the first line to get the number of vertices, then read edges
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // The first line contains the number of vertices, so we add them to the graph
                if (firstLine) {
                    int numVertices = Integer.parseInt(line);
                    for (int i = 0; i < numVertices; i++) graph.addVertex(i);
                    firstLine = false;
                } 
                // Subsequent lines contain edges in the format "from to"
                else {
                    String[] parts = line.split("\\s+");
                    if (parts.length >= 2) {
                        graph.addEdge(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
                    }
                }
            }
        }
        return graph;
    }
}