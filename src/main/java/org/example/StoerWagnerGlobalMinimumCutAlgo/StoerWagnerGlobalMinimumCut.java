package org.example.StoerWagnerGlobalMinimumCutAlgo;

import java.io.*;

class Main {

    public static void main(String[] args) throws Exception {

        PrintWriter out = new PrintWriter(System.out);

        int n = 4;

        int[][] g = {
                {0, 3, 1, 2},
                {3, 0, 2, 4},
                {1, 2, 0, 2},
                {2, 4, 2, 0}
        };

        int ans = stoerWagner(g, n);
        out.println("Global Minimum cut = " + ans);
        out.flush();

    }

    static int stoerWagner(int[][] g, int n) {
        int[] v = new int[n];

        for (int i = 0; i < n; i++) v[i] = i;

        int best = Integer.MAX_VALUE;

        while (n > 1) {
            int[] w = new int[n];
            boolean[] added = new boolean[n];
            int prev = -1;
            int last = -1;

            for (int i = 0; i < n; i++) {
                int sel = -1;
                for (int j = 0; j < n; j++) {
                    if (!added[j] && (sel == -1 || w[j] > w[sel]))
                        sel = j;
                }

                added[sel] = true;
                prev = last;
                last = sel;

                for (int j = 0; j < n; j++) {
                    if (!added[j]) w[j] += g[v[sel]][v[j]];
                }
            }

            if (w[last] < best) best = w[last];

            for (int i = 0; i < n; i++) {
                g[v[i]][v[prev]] += g[v[i]][v[last]];
                g[v[prev]][v[i]] = g[v[i]][v[prev]];
            }

            v[last] = v[n - 1];
            n--;
        }

        return best;
    }
}