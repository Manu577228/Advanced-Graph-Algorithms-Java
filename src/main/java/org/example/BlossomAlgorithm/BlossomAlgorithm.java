package org.example.BlossomAlgorithm;

//The Blossom Algorithm finds the maximum matching in a general
//        undirected graph, even when the graph contains odd cycles.
//
//It was introduced by Jack Edmonds in 1965 and 
//is the first polynomial-time algorithm solving this problem.
//
//The algorithm works by shrinking odd cycles
//        (called blossoms) into single nodes so that augmenting paths can be found.

import java.io.*;
import java.util.*;

public class BlossomAlgorithm {
    static int n = 6;
    static int[][] g = new int[10][10];
    static int[] match = new int[10];
    static int[] parent = new int[10];
    static boolean[] used = new boolean[10];

    static boolean findPath(int root) {
        Arrays.fill(parent, -1);
        Arrays.fill(used, false);
        Queue<Integer> q = new LinkedList<>();
        q.add(root);
        used[root] = true;

        while (!q.isEmpty()) {
            int v = q.poll();

            for (int u = 1; u <= 5; u++) {
                if (g[v][u] == 1 && match[v] != u) {
                    if (match[u] == 0) {
                        match[u] = v;
                        match[v] = u;
                        return true;
                    }

                    int m = match[u];
                    if (!used[m]) {
                        used[m] = true;
                        parent[m] = v;
                        q.add(m);
                    }
                }
            }
        }

        return false;
    }

    public static void main(String[] args) throws Exception {

        g[1][2] = g[2][1] = 1;
        g[2][3] = g[3][2] = 1;
        g[3][5] = g[5][3] = 1;
        g[5][1] = g[1][5] = 1;
        g[5][4] = g[4][5] = 1;

        int ans = 0;

        for (int i = 1; i <= 5; i++) {

            if (match[i] == 0) {

                if (findPath(i)) ans++;
            }
        }

        System.out.println("Maximum Matching:");

        for (int i = 1; i <= 5; i++) {

            if (match[i] > i) {

                System.out.println(i + " - " + match[i]);
            }
        }

        System.out.println("Matching Size = " + ans);
    }
}
