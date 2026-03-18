package org.example.ChuLiuEdmondsAlgorithm;


//The Chu–Liu/Edmonds Algorithm finds the Minimum
//Spanning Arborescence (Directed MST) of a directed graph rooted at a specific node.
//It selects edges so that every node (except root)
//has exactly one incoming edge and the total weight is minimum.

import java.util.*;

public class ChuLiuEdmondsDirectedMST {
    static class Edge {
        int u;
        int v;
        int w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    static int directedMST(int root, int n, List<Edge> edges) {
        int ans = 0;

        while (true) {
            int[] in = new int[n];
            int[] pre = new int[n];

            Arrays.fill(in, Integer.MAX_VALUE);

            for (Edge e : edges) {
                if (e.u != e.v && e.w < in[e.v]) {
                    pre[e.v] = e.u;
                    in[e.v] = e.w;
                }
            }

            in[root] = 0;

            for (int i = 0; i < n; i++) {
                if (in[i] == Integer.MAX_VALUE)
                    return -1;
            }

            int cnt = 0;
            int[] id = new int[n];
            int[] vis = new int[n];
            Arrays.fill(id, -1);
            Arrays.fill(vis, -1);

            for (int i = 0; i < n; i++) {
                ans += in[i];
                int v = i;

                while (vis[v] != i && id[v] == -1 && v != root) {
                    vis[v] = i;
                    v = pre[v];
                }

                if (v != root && id[v] == -1) {
                    for (int u = pre[v]; u != v; u = pre[u])
                        id[u] = cnt;
                    id[v] = cnt++;
                }
            }

            if (cnt == 0) break;

            for (int i = 0; i < n; i++)
                if (id[i] == -1) id[i] = cnt++;

            List<Edge> newEdges = new ArrayList<>();

            for (Edge e : edges) {
                int u = id[e.u];
                int v = id[e.v];
                int w = e.w;

                if (u != v)
                    w -= in[e.v];

                newEdges.add(new Edge(u, v, w));
            }

            n = cnt;
            root = id[root];
            edges = newEdges;
        }

        return ans;
    }

    public static void main(String[] args){

        int n=4;

        int root=0;

        List<Edge> edges=new ArrayList<>();

        edges.add(new Edge(0,1,5));
        edges.add(new Edge(0,2,3));
        edges.add(new Edge(1,2,2));
        edges.add(new Edge(1,3,6));
        edges.add(new Edge(2,3,7));
        edges.add(new Edge(2,1,4));

        int res=directedMST(root,n,edges);

        System.out.println("Directed MST Cost = "+res);
    }
}

