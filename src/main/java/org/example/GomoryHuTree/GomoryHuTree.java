package org.example.GomoryHuTree;

//Gomory–Hu Tree is an algorithm that converts an undirected weighted graph into a tree that
//preserves all pairwise minimum cuts.
//For any two vertices u and v, the minimum cut value in the original graph equals
//the minimum edge weight on the path between u and v in the Gomory–Hu tree.

//It reduces O(n²) min-cut computations to only O(n − 1) max-flow computations.

//Key Idea
//
//Instead of computing minimum cut for every pair of vertices, we build a
//tree where each edge stores a minimum cut value.
//
//Then min-cut(u,v) = minimum edge weight on the path between u and v in the tree.

import java.util.*;

public class GomoryHuTree {
    static int V = 4;
    static int[][] capacity = new int[V][V];
    static int[] parent = new int[V];
    static int[] cutValue = new int[V];

    static boolean bfs(int s, int t, int[] parentFlow, int[][] residual) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        visited[s] = true;

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v = 0; v < V; v++) {
                if (!visited[v] && residual[u][v] > 0) {
                    parentFlow[v] = u;
                    visited[v] = true;
                    q.add(v);

                    if (v == t) return true;
                }
            }
        }

        return false;
    }


    static int maxFlow(int s, int t, boolean[] reachable) {
        int[][] residual = new int[V][V];
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                residual[i][j] = capacity[i][j];

        int flow = 0;
        int[] parentFlow = new int[V];

        while (true) {
            Arrays.fill(parentFlow, -1);
            if (!bfs(s, t, parentFlow, residual)) break;
            int pathFlow = Integer.MAX_VALUE;
            for (int v = t; v != s; v = parentFlow[v]) {
                int u = parentFlow[v];
                pathFlow = Math.min(pathFlow, residual[u][v]);
            }

            for (int v = t; v != s; v = parentFlow[v]) {
                int u = parentFlow[v];
                residual[u][v] -= pathFlow;
                residual[v][u] += pathFlow;
            }

            flow += pathFlow;
        }

        boolean[] visioted = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        visioted[s] = true;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v = 0; v < V; v++) {
                if (!visioted[v] && residual[u][v] > 0) {
                    visioted[v] = true;
                    q.add(v);
                }
            }
        }

        for (int i = 0; i < V; i++) reachable[i] = visioted[i];
        return flow;
    }

    static void buildTree() {
        for (int i = 1; i < V; i++)
            parent[i] = 0;

        for (int s = 1; s < V; s++) {
            int t = parent[s];
            boolean[] reachable = new boolean[V];
            int flow = maxFlow(s, t, reachable);
            cutValue[s] = flow;

            for (int i = s + 1; i < V; i++) {
                if (parent[i] == t && reachable[i]) parent[i] = s;
            }

            if (reachable[parent[t]]) {
                parent[s] = parent[t];
                parent[t] = s;

                cutValue[s] = cutValue[t];
                cutValue[t] = flow;
            }
        }
    }

    public static void main(String[] args) {

        capacity[0][1] = 3;      // edge 1-2 weight 3
        capacity[1][0] = 3;

        capacity[0][2] = 2;      // edge 1-3 weight 2
        capacity[2][0] = 2;

        capacity[1][3] = 4;      // edge 2-4 weight 4
        capacity[3][1] = 4;

        capacity[2][3] = 1;      // edge 3-4 weight 1
        capacity[3][2] = 1;


        buildTree();             // build Gomory-Hu tree


        System.out.println("Gomory-Hu Tree Edges:");

        for (int i = 1; i < V; i++) {
            System.out.println(parent[i] + " - " + i + " weight = " + cutValue[i]);
        }

    }
}

