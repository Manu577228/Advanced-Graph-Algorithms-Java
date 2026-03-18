package org.example.SteinerForestAlgorithm;

//The Steiner Forest Algorithm finds a minimum-cost subgraph that
//connects multiple groups of required vertices (called terminal sets) in a graph.
//Unlike the Steiner Tree (which connects all terminals), each terminal
//group must be connected only within its own group, minimizing the total edge cost.


import java.util.*;

class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

class DSU {
    int parent[];

    DSU(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if (pa != pb) {
            parent[pb] = pa;
        }
    }
}

public class SteinerForestAlgorithm {
    public static void main(String[] args) {
        int n = 5;

        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 1)); // A-B
        edges.add(new Edge(1, 2, 2)); // B-C
        edges.add(new Edge(0, 3, 4)); // A-D
        edges.add(new Edge(1, 3, 3)); // B-D
        edges.add(new Edge(3, 4, 1)); // D-E

        int[][] groups = {
                {0, 2},
                {3, 4}
        };

        int totalCost = 0;

        for (int[] group : groups) {

            DSU dsu = new DSU(n);

            edges.sort(Comparator.comparingInt(e -> e.w));

            int cost = 0;

            for (Edge e : edges) {

                if (dsu.find(group[0]) == dsu.find(group[1])) {
                    break;
                }

                int pu = dsu.find(e.u);
                int pv = dsu.find(e.v);

                if (pu != pv) {
                    dsu.union(pu, pv);
                    cost += e.w;
                }

                if (dsu.find(group[0]) == dsu.find(group[1])) {
                    break;
                }
            }

            totalCost += cost;
        }

        System.out.println("Minimum Steiner Forest Cost: " + totalCost);
    }
}