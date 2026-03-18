package org.example.HowardsMinimumCycleMeanAlgorithm;

//Howard’s Minimum Cycle Mean Algorithm (also called Policy Iteration
//for Minimum Mean Cycle) finds the cycle in a directed weighted graph
//whose average edge weight is minimum.
//
//Instead of checking all cycles, it iteratively improves a policy
//(one outgoing edge per node) until the minimum mean cycle is found.

import java.util.*;
import java.io.*;

public class HowardsMinimumCycleMeanAlgorithm {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = 4;

        int[][] to = {
                {1},
                {2, 3},
                {0},
                {1}
        };

        int[][] w = {
                {3},
                {2, 1},
                {4},
                {1},
        };

        int[] policy = new int[n];

        policy[0] = 0;
        policy[1] = 0;
        policy[2] = 0;
        policy[3] = 0;

        boolean improved = true;

        while (improved) {
            improved = false;
            double bestMean = findCycleMean(policy, to, w, n);

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < to[i].length; j++) {
                    int old = policy[i];
                    policy[i] = j;
                    double newMean = findCycleMean(policy, to, w, n);

                    if (newMean < bestMean) {
                        bestMean = newMean;
                        improved = true;
                        break;
                    } else {
                        policy[i] = old;
                    }
                }
            }
        }

        double ans = findCycleMean(policy, to, w, n);
        out.println("Minimum Cycle Mean = " + ans);
        out.flush();
    }

    static double findCycleMean(int[] policy, int[][] to, int[][] w, int n) {
        boolean[] vis = new boolean[n];
        double best = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int curr = i;
            Arrays.fill(vis, false);
            int sum = 0;
            int len = 0;

            while (!vis[curr]) {
                vis[curr] = true;
                int p = policy[curr];
                sum += w[curr][p];
                curr = to[curr][p];
                len++;
            }

            double mean = (double) sum / len;
            best = Math.min(best, mean);
        }

        return best;
    }
}
