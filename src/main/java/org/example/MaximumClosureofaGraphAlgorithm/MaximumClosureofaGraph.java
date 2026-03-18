package org.example.MaximumClosureofaGraphAlgorithm;

//Maximum Closure of a Graph finds a subset of vertices such that:
//If a vertex is chosen, all its outgoing neighbors must also be chosen
//The total weight (profit) of selected vertices is maximized
//It is solved using a max-flow / min-cut transformation.

import java.io.*;
import java.util.*;

public class MaximumClosureofaGraph {
    static class Edge {
        int to;
        int capacity;
        int rev;


        Edge(int t, int c, int r) {
            to = t;
            capacity = c;
            rev = r;
        }
    }

    static List<Edge>[] graph;

    static void addEdge(int u, int v, int cap) {
        graph[u].add(new Edge(v, cap, graph[v].size()));
        graph[v].add(new Edge(u, 0, graph[u].size() - 1));
    }

    static int[] level;
    static int[] ptr;

    static boolean bfs(int s, int t) {
        Arrays.fill(level, -1);
        Queue<Integer> q = new ArrayDeque<>();
        q.add(s);
        level[s] = 0;

        while (!q.isEmpty()) {
            int u = q.poll();

            for (Edge e : graph[u]) {
                if (e.capacity > 0 && level[e.to] == -1) {
                    level[e.to] = level[u] + 1;
                    q.add(e.to);
                }
            }
        }

        return level[t] != -1;
    }

    static int dfs(int u, int t, int flow) {
        if (u == t || flow == 0) return flow;

        for (; ptr[u] < graph[u].size(); ptr[u]++) {
            Edge e = graph[u].get(ptr[u]);

            if (e.capacity > 0 && level[e.to] == level[u] + 1) {
                int pushed = dfs(e.to, t, Math.min(flow, e.capacity));

                if (pushed > 0) {
                    e.capacity -= pushed;
                    graph[e.to].get(e.rev).capacity += pushed;
                    return pushed;
                }
            }
        }

        return 0;
    }

    static int maxFlow(int s, int t) {
        int flow = 0;

        while (bfs(s, t)) {
            Arrays.fill(ptr, 0);

            int pushed;
            while ((pushed = dfs(s, t, Integer.MAX_VALUE)) > 0) {
                flow += pushed;
            }
        }

        return flow;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = 3; // nodes A, B, C
        int source = 0, sink = n + 1;

        graph = new ArrayList[n + 2];
        for (int i = 0; i <= n + 1; i++) graph[i] = new ArrayList<>();

        level = new int[n + 2];
        ptr = new int[n + 2];

        int[] weight = {0, 5, 3, -4};

        int totalPositive = 0;

        for (int i = 1; i <= n; i++) {
            if (weight[i] > 0) {
                addEdge(source, i, weight[i]); // source → node
                totalPositive += weight[i];
            } else {
                addEdge(i, sink, -weight[i]); // node → sink
            }
        }

        addEdge(1, 3, Integer.MAX_VALUE); // A → C
        addEdge(2, 3, Integer.MAX_VALUE); // B → C

        int flow = maxFlow(source, sink);

        int result = totalPositive - flow;

        out.println(result);
        out.flush();
    }
}