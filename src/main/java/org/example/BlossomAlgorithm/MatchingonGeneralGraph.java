package org.example.BlossomAlgorithm;

import java.io.*;
import java.util.*;

public class MatchingonGeneralGraph {
    static final int MAXN = 501;
    static final int MAXM = MAXN * (MAXN - 1);
    static int n, m;
    static int[] adj = new int[MAXN];
    static int[] next = new int[MAXM];
    static int[] to = new int[MAXM];
    static int edgeCount = 0;
    static int[] mate = new int[MAXN];
    static int[] q = new int[MAXN];
    static int qSize;
    static int[] type = new int[MAXN];
    static int[] parent = new int[MAXN];
    static int[] base = new int[MAXN];
    static int[] book = new int[MAXN];
    static int bookMark = 0;

    static void addEdge(int u, int v) {
        next[++edgeCount] = adj[u];
        to[adj[u] = edgeCount] = v;

        next[++edgeCount] = adj[v];
        to[adj[v] = edgeCount] = u;
    }

    static void augment(int u) {
        while (u != 0) {
            int nu = mate[parent[u]];
            mate[mate[u] = parent[u]] = u;
            u = nu;
        }
    }

    static int lca(int u, int v) {
        bookMark++;

        while (true) {
            if (u != 0) {
                if (book[u] == bookMark) return u;
                book[u] = bookMark;
                u = base[parent[mate[u]]];
            }

            int t = u;
            u = v;
            v = t;
        }
    }

    static void blossomUp(int u, int v, int lca) {
        while (base[u] != lca) {
            parent[u] = v;
            v = mate[u];

            if (type[v] == 1) {
                type[q[++qSize] = v] = 0;
            }

            base[u] = base[v] = lca;
            u = parent[v];
        }
    }

    static void compressBase() {
        for (int i = 1; i <= n; i++) {
            base[i] = base[base[i]];
        }
    }

    static boolean bfsMatch(int start) {
        for (int i = 1; i <= n; i++) {
            base[i] = i;
            type[i] = -1;
        }

        qSize = 1;
        q[1] = start;
        type[start] = 0;

        for (int i = 1; i <= qSize; i++) {
            int u = q[i];

            for (int e = adj[u]; e != 0; e = next[e]) {
                int v = to[e];
                if (type[v] == -1) {
                    parent[v] = u;
                    type[v] = 1;

                    int mv = mate[v];

                    if (mv == 0) {
                        augment(v);
                        return true;
                    }

                    type[q[++qSize] = mv] = 0;
                } else if (type[v] == 0 && base[u] != base[v]) {
                    int lca = lca(u, v);

                    blossomUp(u, v, lca);
                    blossomUp(v, u, lca);

                    compressBase();
                }
            }
        }

        return false;
    }

    static int maxMatching() {
        int matches = 0;
        for (int i = 1; i <= n; i++) {
            if (mate[i] == 0 && bfsMatch(i)) matches++;
        }

        return matches;
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        for (int i = 0; i < m; i++) {

            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken()) + 1;
            int v = Integer.parseInt(st.nextToken()) + 1;

            addEdge(u, v);
        }

        int ans = maxMatching();

        out.println(ans);

        for (int i = 1; i <= n; i++) {

            if (mate[i] > i)
                out.println((mate[i] - 1) + " " + (i - 1));
        }

        out.flush();
    }
}
