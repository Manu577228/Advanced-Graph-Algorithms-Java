package org.example.ChuLiuEdmondsAlgorithm;

import java.io.*;
import java.util.*;

public class ChuLiuDirectedMST {
    static class DSU {
        int[] p;

        DSU(int n) {
            p = new int[n];
            Arrays.fill(p, -1);
        }

        int find(int x) {
            if (p[x] < 0) return x;
            return p[x] = find(p[x]);
        }

        boolean join(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b) return false;

            if (p[a] > p[b]) {
                int t = a;
                a = b;
                b = t;
            }

            p[a] += p[b];
            p[b] = a;

            return true;
        }
    }

    static class RollbackDSU {
        int[] p;
        int[][] stack;
        int top = 0;

        RollbackDSU(int n) {
            p = new int[n];
            Arrays.fill(p, -1);

            stack = new int[n * 2][2];
        }

        int find(int x) {
            while (p[x] >= 0) x = p[x];

            return x;
        }

        boolean same(int a, int b) {
            return find(a) == find(b);
        }

        int time() {
            return top;
        }

        boolean join(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b) return false;

            if (p[a] > p[b]) {
                int t = a;
                a = b;
                b = t;
            }

            stack[top][0] = b;
            stack[top][1] = p[b];
            top++;

            p[a] += p[b];
            p[b] = a;

            return true;
        }

        void rollback(int t) {
            while (top > t) {
                top--;

                int b = stack[top][0];
                int pb = stack[top][1];

                int a = p[b];

                p[a] -= pb;
                p[b] = pb;
            }
        }
    }

    static class Node {
        int l = -1;
        int r = -1;

        int from;
        int to;

        long w;
        long lz;
    }

    static class DirectedMST {
        int n;
        ArrayList<Node> nodes = new ArrayList<>();
        int[] heap;

        DirectedMST(int n, int m) {
            this.n = n;
            heap = new int[n];
            Arrays.fill(heap, -1);
            nodes.ensureCapacity(m);
        }

        void apply(int i, long x) {
            Node t = nodes.get(i);

            t.w -= x;
            t.lz += x;
        }

        void push(int i) {
            Node t = nodes.get(i);

            if (t.l != -1) apply(t.l, t.lz);
            if (t.r != -1) apply(t.r, t.lz);

            t.lz = 0;
        }

        int merge(int a, int b) {
            if (a == -1) return b;
            if (b == -1) return a;

            if (nodes.get(b).w < nodes.get(a).w) {
                int t = a;
                a = b;
                b = t;
            }

            push(a);

            Node na = nodes.get(a);

            na.r = merge(na.r, b);

            int tmp = na.l;
            na.l = na.r;
            na.r = tmp;

            return a;
        }

        void pop(int v) {
            int h = heap[v];
            push(h);
            Node t = nodes.get(h);
            heap[v] = merge(t.l, t.r);
        }

        void addEdge(int u, int v, long w) {
            Node t = new Node();

            t.from = u;
            t.to = v;
            t.w = w;

            nodes.add(t);
            int id = nodes.size() - 1;
            heap[v] = merge(heap[v], id);
        }

        Pair solve(int root) {
            long ans = 0;

            int[] edge = new int[n];
            Arrays.fill(edge, -1);

            ArrayList<int[]> cycles = new ArrayList<>();

            DSU dsuCyc = new DSU(n);
            RollbackDSU dsu = new RollbackDSU(n);

            for (int i = 0; i < n; i++) {
                if (i == root) continue;

                int v = i;

                while (true) {
                    if (heap[v] == -1) return new Pair(0, new int[0]);

                    edge[v] = heap[v];

                    ans += nodes.get(edge[v]).w;

                    apply(edge[v], nodes.get(edge[v]).w);

                    int from = nodes.get(edge[v]).from;

                    if (dsuCyc.join(v, dsu.find(from))) break;

                    int vnext = dsu.find(from);
                    int t = dsu.time();

                    while (dsu.join(v, vnext)) {
                        int r = dsu.find(v);

                        heap[r] = merge(heap[v], heap[vnext]);

                        v = r;

                        vnext = dsu.find(nodes.get(edge[vnext]).from);
                    }

                    cycles.add(new int[]{
                            edge[v], t
                    });

                    while (heap[v] != -1 && dsu.same(nodes.get(heap[v]).from, v)) {
                        pop(v);
                    }
                }
            }

            for (int i = cycles.size() - 1; i >= 0; i--) {
                int[] c = cycles.get(i);

                int e = c[0];
                int t = c[1];

                int v = dsu.find(nodes.get(e).to);

                dsu.rollback(t);

                int vinc = dsu.find(nodes.get(edge[v]).to);

                int tmp = edge[v];
                edge[v] = e;
                edge[vinc] = tmp;
            }

            int[] parent = new int[n];

            for (int i = 0; i < n; i++)
                parent[i] = (i == root) ? -1 : nodes.get(edge[i]).from;
            return new Pair(ans, parent);
        }
    }

    static class Pair {
        long cost;
        int[] parent;

        Pair(long c, int[] p) {
            cost = c;
            parent = p;
        }
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));   // fast input reader
        PrintWriter out = new PrintWriter(System.out);                               // fast output writer

        StringTokenizer st = new StringTokenizer(br.readLine());                     // read first line tokens

        int n = Integer.parseInt(st.nextToken());                                     // number of vertices
        int m = Integer.parseInt(st.nextToken());                                     // number of edges
        int root = Integer.parseInt(st.nextToken());                                  // root vertex

        DirectedMST g = new DirectedMST(n, m);                                        // create directed MST structure

        for (int i = 0; i < m; i++) {                                                  // read all edges

            st = new StringTokenizer(br.readLine());                                   // read edge line

            int u = Integer.parseInt(st.nextToken());                                  // source vertex
            int v = Integer.parseInt(st.nextToken());                                  // destination vertex
            int w = Integer.parseInt(st.nextToken());                                  // edge weight

            g.addEdge(u, v, w);                                                        // add directed edge to graph
        }

        Pair res = g.solve(root);                                                      // compute directed MST from root

        out.println(res.cost);                                                         // print total weight of MST

        for (int i = 0; i < n; i++) {                                                  // print parent of each node
            out.print((i == root ? i : res.parent[i]) + " ");
        }

        out.flush();                                                                   // flush output buffer
    }
}

