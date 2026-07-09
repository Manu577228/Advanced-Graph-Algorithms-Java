<div align="center">
  <img src="https://avatars.githubusercontent.com/u/102406248?v=4" width="120" height="120" style="border-radius: 50%;" alt="code-with-Bharadwaj"/>
  
  <h1>🕸️ Advanced Graph Algorithms — Java !</h1>

  <p><strong>A comprehensive collection of the most powerful and rare Graph algorithms</strong><br/>
  As explored on <a href="https://www.youtube.com/@code-with-Bharadwaj">@code-with-Bharadwaj</a></p>

  <p>
    <img src="https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
    <img src="https://img.shields.io/badge/Topic-Graph%20Algorithms-00B4D8?style=for-the-badge"/>
    <img src="https://img.shields.io/badge/Level-Advanced-FF4C4C?style=for-the-badge"/>
    <img src="https://img.shields.io/badge/YouTube-@code--with--Bharadwaj-FF0000?style=for-the-badge&logo=youtube&logoColor=white"/>
  </p>
</div>

---

## 🎯 What Is This Repository?

This repository is the **official code companion** to the YouTube series by [@code-with-Bharadwaj](https://www.youtube.com/@code-with-Bharadwaj), covering **advanced Graph algorithms** that go far beyond textbook material.

These are not your standard BFS/DFS problems. These are **research-grade, competition-winning** algorithms used in network optimization, scheduling, combinatorics, and operations research. Each algorithm here solves a specific class of hard graph problems — **elegantly and efficiently.**

---

## 📁 Repository Structure

```
📦 Advanced-Graph-Algorithms-Java
 ┗ 📂 src
    ┗ 📂 main
       ┗ 📂 java
          ┗ 📂 org
             ┗ 📂 example
                ┣ 📂 BlossomAlgorithm
                ┣ 📂 ChuLiuEdmondsAlgorithm
                ┣ 📂 GomoryHuTree
                ┣ 📂 HowardsMinimumCycleMeanAlgorithm
                ┣ 📂 KarpsMinimumMeanCycleAlgorithm
                ┣ 📂 MatroidIntersectionAlgorithm
                ┣ 📂 MatroidUnionAlgorithm
                ┣ 📂 MaximumClosureofaGraphAlgorithm
                ┣ 📂 SteinerForestAlgorithm
                ┣ 📂 StoerWagnerGlobalMinimumCutAlgo
                ┗ 📄 Main.java
```

---

## 🧠 Algorithms Covered

### 1. 🌸 Blossom Algorithm (Edmonds' Matching)
One of the most celebrated algorithms in combinatorics. Finds a **maximum matching in general (non-bipartite) graphs** by contracting odd cycles ("blossoms") into single nodes.

- **Use case:** Maximum matching in general graphs, scheduling, pairing problems
- **Complexity:** `O(V³)` or `O(E √V)` with optimizations
- **Key insight:** Handles odd-length cycles which make general matching much harder than bipartite

---

### 2. 🌳 Chu-Liu/Edmonds' Algorithm
Finds the **Minimum Spanning Arborescence** — a minimum cost directed spanning tree rooted at a given node. The directed analogue of Prim's/Kruskal's for **directed graphs**.

- **Use case:** Minimum cost directed tree, network broadcasting, dependency resolution
- **Complexity:** `O(E log V)` with Fibonacci heaps
- **Key insight:** Iteratively contracts cycles just like Blossom, but for directed graphs

---

### 3. 🌊 Gomory-Hu Tree
Computes **all-pairs max-flow (min-cut) values** in an undirected graph using only `n-1` max-flow computations instead of the naive `O(n²)`.

- **Use case:** All-pairs min-cut, network reliability, community detection
- **Complexity:** `O(n)` max-flow calls → `O(n × maxflow)`
- **Key insight:** Encodes all pairwise min-cuts compactly in a single tree structure

---

### 4. ⏱️ Howard's Minimum Cycle Mean Algorithm
A **policy iteration** method for finding the minimum mean cycle in a weighted directed graph. Faster in practice than alternatives due to rapid convergence.

- **Use case:** Scheduling, performance analysis, timed automata, game theory
- **Complexity:** `O(n × m)` per iteration, converges very fast in practice
- **Key insight:** Works on the principle of value iteration from dynamic programming

---

### 5. 🔁 Karp's Minimum Mean Cycle Algorithm
A classic `O(nm)` algorithm to find the **cycle with minimum average edge weight** in a directed graph, based on properties of shortest path lengths.

- **Use case:** Optimal scheduling, feedback control, mean payoff games
- **Complexity:** `O(n × m)`
- **Key insight:** Uses the formula `min_cycle_mean = min over v of max over k of (d(v,n) - d(v,k)) / (n-k)`

---

### 6. 🔀 Matroid Intersection Algorithm
Finds the **maximum weight common independent set** of two matroids. One of the most general polynomial-time combinatorial optimization results.

- **Use case:** Bipartite matching, arborescences, colorful spanning trees, scheduling
- **Complexity:** `O(r² × oracle_calls)` where `r` = rank of matroids
- **Key insight:** Augmenting paths work in the intersection exchange graph

---

### 7. 🔗 Matroid Union Algorithm
Computes the **maximum weight union of matroids** — finds the largest independent set achievable by combining multiple matroids.

- **Use case:** Graph connectivity (k-arborescences), packing spanning trees
- **Complexity:** Polynomial via augmenting path / matroid oracle approach
- **Key insight:** Generalizes matroid intersection to k matroids simultaneously

---

### 8. 🔒 Maximum Closure of a Graph Algorithm
Given a directed graph with node weights (positive and negative), find the **subset of nodes (closure) with maximum total weight** such that if a node is selected, all its successors are too.

- **Use case:** Project selection, open-pit mining, feature dependency optimization
- **Complexity:** Reducible to **Max-Flow / Min-Cut** → `O(max_flow)`
- **Key insight:** Classic reduction: positive nodes → source side, negative nodes → sink side

---

### 9. 🌲 Steiner Forest Algorithm
A generalization of the **Steiner Tree** problem. Given pairs of terminals, find a **minimum cost subgraph** that connects each pair.

- **Use case:** Network design, VLSI routing, multi-commodity flow
- **Complexity:** NP-hard in general; approximation algorithms achieve factor `2`
- **Key insight:** LP relaxation + primal-dual method for the approximation

---

### 10. ✂️ Stoer-Wagner Global Minimum Cut Algorithm
Finds the **global minimum cut** of an undirected weighted graph — the minimum weight edge set whose removal disconnects the graph — without specifying source/sink.

- **Use case:** Network reliability, clustering, graph partitioning
- **Complexity:** `O(V³)` or `O(VE + V² log V)` with priority queues
- **Key insight:** Runs `n-1` "minimum cut phases", each finding a local minimum cut

---

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Maven (optional, for build management)
- IntelliJ IDEA (recommended) or any Java IDE

### Clone & Run

```bash
# Clone the repository
git clone https://github.com/Manu577228/Advanced-Graph-Algorithms-Java.git

# Navigate to the project
cd Advanced-Graph-Algorithms-Java

# Compile from root
javac src/main/java/org/example/Main.java

# Run
java -cp src/main/java org.example.Main
```

---

## 📊 Algorithm Quick Reference

| Algorithm | Graph Type | Problem Solved | Complexity |
|---|---|---|---|
| Blossom Algorithm | Undirected | Max Matching (general) | O(V³) |
| Chu-Liu/Edmonds | Directed | Min Spanning Arborescence | O(E log V) |
| Gomory-Hu Tree | Undirected | All-pairs Min Cut | O(n · maxflow) |
| Howard's MCM | Directed | Min Mean Cycle (fast) | O(nm) practical |
| Karp's MCM | Directed | Min Mean Cycle (exact) | O(nm) |
| Matroid Intersection | General | Max Common Independent Set | O(r² · oracle) |
| Matroid Union | General | Max Union Independent Set | Polynomial |
| Max Closure | Directed + Weights | Max Weight Closure | O(maxflow) |
| Steiner Forest | Undirected | Min Cost Multi-pair Connect | O(approx) |
| Stoer-Wagner | Undirected | Global Min Cut | O(VE + V² log V) |

---

## 🎓 Who Is This For?

- 🏆 **Competitive programmers** targeting ICPC World Finals / Codeforces Grandmaster
- 💼 **Software engineers** working in network optimization and operations research
- 🎓 **Graduate students** studying combinatorial optimization and graph theory
- 📺 **Viewers** of [@code-with-Bharadwaj](https://www.youtube.com/@code-with-Bharadwaj) following along with the series

---

## 🔗 Related Repository

Also check out the companion repo covering **DP Optimization Algorithms**:

[![DP Algorithms](https://img.shields.io/badge/Repo-DP%20Optimization%20Algorithms-6C63FF?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Manu577228)

---

## 📺 YouTube Channel

All these algorithms are explained visually with worked examples on the channel:

<div align="center">

[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://www.youtube.com/@code-with-Bharadwaj)

**@code-with-Bharadwaj**  
*Making hard algorithms easy to understand* 🔥

</div>

---

## 🤝 Contributing

Contributions are welcome! If you have a cleaner implementation, additional test cases, or visualizations:

1. Fork this repository
2. Create your feature branch: `git checkout -b feature/improve-blossom`
3. Commit your changes: `git commit -m 'Add test cases for Stoer-Wagner'`
4. Push to the branch: `git push origin feature/improve-blossom`
5. Open a Pull Request

---

## ⭐ Support

If this helped you crack a tough problem or understand a complex algorithm — **star the repo** and **share it** with your network!

And don't forget to **subscribe** to [@code-with-Bharadwaj](https://www.youtube.com/@code-with-Bharadwaj) for more cutting-edge algorithm content. 🚀

---

<div align="center">
  <sub>Built with ❤️ by <a href="https://www.youtube.com/@code-with-Bharadwaj">@code-with-Bharadwaj</a> · Happy Coding! 💻</sub>
</div>
