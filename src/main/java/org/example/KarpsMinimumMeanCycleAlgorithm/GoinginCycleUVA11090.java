package org.example.KarpsMinimumMeanCycleAlgorithm;

import java.util.*;

public class GoinginCycleUVA11090 {
    static final double INF = 1e18;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            double[][] dp = new double[n + 1][n + 1];

            for (double[] row : dp) Arrays.fill(row, INF);

            int[][] edges = new int[m][3];

            for (int i = 0; i < m; i++) {
                edges[i][0] = sc.nextInt() - 1;
                edges[i][1] = sc.nextInt() - 1;
                edges[i][2] = sc.nextInt();
            }

            for (int v = 0; v < n; v++) dp[0][v] = 0;

            for (int k = 1; k <= n; k++) {
                for (int[] e : edges) {
                    int u = e[0], v = e[1], w = e[2];
                    if (dp[k - 1][u] != INF) {
                        dp[k][v] = Math.min(dp[k][v], dp[k - 1][u] + w);
                    }
                }
            }

            double res = INF;
            boolean cycleFound = false;

            for (int v = 0; v < n; v++) {
                if (dp[n][v] == INF) continue;

                double maxVal = -INF;

                for (int k = 0; k < n; k++) {
                    if (dp[k][v] != INF) {
                        double val = (dp[n][v] - dp[k][v]) / (n - k);
                        maxVal = Math.max(maxVal, val);
                    }
                }

                if (maxVal != -INF) {
                    res = Math.min(res, maxVal);
                    cycleFound = true;
                }
            }

            System.out.printf("Case #%d: ", t);

            if (!cycleFound)
                System.out.println("No cycle found.");

            else
                System.out.printf("%.2f%n", res);
        }
    }
}

