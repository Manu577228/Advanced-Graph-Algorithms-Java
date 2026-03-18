package org.example.KarpsMinimumMeanCycleAlgorithm;

//Karp’s algorithm finds the cycle whose
//average edge weight is minimum in a directed weighted graph.
//It computes the minimum mean weight cycle,
//where mean = (total cycle weight) / (number of edges in that cycle).

import java.io.*;

public class KarpsMMC {
    static class Edge {
        int u;
        int v;
        int w;

        Edge(int uu, int vv, int ww) {
            u = uu;
            v = vv;
            w = ww;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = 3;

        Edge[] edges = new Edge[4];
        edges[0] = new Edge(0, 1, 3);
        edges[1] = new Edge(1, 2, 2);
        edges[2] = new Edge(2, 0, 1);
        edges[3] = new Edge(1, 0, 4);

        long INF = (long) 4e18;

        long[][] dp = new long[n + 1][n];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = INF;
            }
        }

        for (int v = 0; v < n; v++) {
            dp[0][v] = 0;
        }

        for (int k = 1; k <= n; k++) {
            for (int i = 0; i < edges.length; i++) {
                int u = edges[i].u;
                int v = edges[i].v;
                int w = edges[i].w;

                if (dp[k - 1][u] != INF) {

                    long cand = dp[k - 1][u] + w;
                    if (cand < dp[k][v]) {
                        dp[k][v] = cand;
                    }
                }
            }
        }

        double ans = Double.POSITIVE_INFINITY;

        for (int v = 0; v < n; v++) {
            if (dp[n][v] == INF) {
                continue;
            }

            double mx = Double.NEGATIVE_INFINITY;

            for (int k = 0; k < n; k++) {
                if (dp[k][v] == INF) {
                    continue;
                }

                long num = dp[n][v] - dp[k][v];
                int den = n - k;
                double cur = (double) num / den;

                if (cur > mx) {
                    mx = cur;
                }
            }

            if (mx < ans) {
                ans = mx;
            }
        }

        out.println("Hardcoded Graph:");
        out.println("0 -> 1 (3)");
        out.println("1 -> 2 (2)");
        out.println("2 -> 0 (1)");
        out.println("1 -> 0 (4)");
        out.println();

        out.println("DP Table: dp[k][v] = min cost to reach v using exactly k edges");
        for (int k = 0; k <= n; k++) {
            out.print("k = " + k + " : ");
            for (int v = 0; v < n; v++) {
                if (dp[k][v] == INF) {
                    out.println("INF ");
                } else {
                    out.print(dp[k][v] + " ");
                }
            }

            out.println();
        }

        out.println();
        out.printf("Minimum Mean Cycle Weight = %.6f%n", ans);
        out.flush();
        br.close();
    }
}

