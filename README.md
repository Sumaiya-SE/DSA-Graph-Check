# Directed Graph Acyclicity Checker  
### (Sink Elimination + DFS Cycle Detection)

---

## 📖 Overview  

This project is an **algorithm-focused implementation** designed to demonstrate core concepts in **Data Structures and Algorithms (DSA)**, specifically graph processing techniques.

The system determines whether a given **directed graph is acyclic (DAG)** using a hybrid approach:

- **Sink Elimination Algorithm** for iterative graph reduction  
- **Depth-First Search (DFS)** for cycle detection and reconstruction

---

## 🎯 Objectives  

This project was developed to:

- Demonstrate practical implementation of graph algorithms  
- Strengthen understanding of **topological properties of DAGs**  
- Compare deterministic elimination techniques vs traversal-based cycle detection  
- Provide clear, traceable output for academic learning  

---

## ✨ Key Features  

- 📂 File-based graph input support  
- 🧱 Adjacency list graph representation  
- 🔁 Sink Elimination algorithm implementation  
- 🔍 DFS-based cycle detection and reconstruction  
- 🧾 Step-by-step algorithm execution logs  
- ⏱️ Execution time measurement for performance analysis  

---

## 🧱 Project Structure  


AcyclicChecker/
│
├── src/
│ ├── Main.java
│ ├── DirectedGraph.java
│ ├── GraphParser.java
│ ├── CycleChecker.java
│
├── benchmarks/
│ ├── acyclic/
│ ├── cyclic/
│
└── README.md


---

## ⚙️ Compilation & Execution  

### 🔧 Compile  
From the project root:

```bash
javac -d out src/*.java
▶️ Run
java -cp out Main <input-file>
✅ Example Execution
java -cp out Main benchmarks\acyclic\a_40_0.txt
```


## 📂 Input Format

Each input file represents a directed graph:

<number_of_vertices>
<from> <to>
<from> <to>
...
Example:
4
0 1
1 2
2 3

Represents:

0 → 1 → 2 → 3
🧠 Algorithms Implemented
1️⃣ Sink Elimination Algorithm

A sink is defined as a vertex with no outgoing edges.

Process:

Identify sink nodes
Remove sink nodes iteratively
Repeat until:
Graph becomes empty → Graph is acyclic
No sink exists → Graph is cyclic
2️⃣ Depth-First Search (DFS) Cycle Detection

If sink elimination fails:

DFS traversal is performed
Back edges are used to detect cycles
The detected cycle path is reconstructed and displayed

---

##⏱️ Time Complexity
Operation	Complexity
Sink Elimination	O(V + E)
DFS Cycle Detection	O(V + E)
Overall Complexity: O(V + E)


---


## 📊 Sample Output

- 🟢 Acyclic Graph
--- Sink Elimination Algorithm ---
Step 1: Found sink 3. Removing 3
Step 2: Found sink 2. Removing 2
Step 3: Found sink 1. Removing 1
Step 4: Found sink 0. Removing 0

Execution time: 0.215 seconds

ANSWER: YES — The graph is acyclic

- 🔴 Cyclic Graph
--- Sink Elimination Algorithm ---
No sink found in the remaining graph.

Execution time: 0.312 seconds

ANSWER: NO — The graph is cyclic

Cycle found: 1 -> 2 -> 3 -> 1

---


## 📌 Notes
Input files must strictly follow the defined format
Execution time excludes file parsing overhead
Designed for academic demonstration of graph algorithms

---


## 🚀 Future Improvements
Graph visualization module
Support for weighted directed graphs
Interactive GUI dashboard
Optimized handling for large-scale graphs (millions of nodes)
Parallelized cycle detection for performance scaling


---


## 📚 Technologies Used
Java
Java Collections Framework (HashMap, HashSet)
Graph Theory Algorithms (DSA concepts)
