package org.example.MatroidUnionAlgorithm;

import java.io.*;
import java.util.*;

public class GrowingTreesCodeforces {
    static int n, m;
    static int[] eu, ev;
    static int[] ea, eb;

    static final long INF = (long) 1e13 + 100;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        StringBuilder out = new StringBuilder();

        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            eu = new int[m];
            ev = new int[m];
            ea = new int[m];
            eb = new int[m];

            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                eu[i] = Integer.parseInt(st.nextToken()) - 1;
                ev[i] = Integer.parseInt(st.nextToken()) - 1;
                ea[i] = Integer.parseInt(st.nextToken());
                eb[i] = Integer.parseInt(st.nextToken());
            }

            out.append(solve(k)).append('\n');
        }

        System.out.println(out);
    }


    static long solve(int k) {
        long[] basis = new long[m];
        Arrays.fill(basis, INF);

        long low = 0;

        for (int round = m; round > 0; round--) {
            long hi = INF;

            while (low + 1 < hi) {
                long mid = (low + hi) / 2;

                if (matroidUnionFeasible(mid, basis, k))
                    low = mid;
                else
                    hi = mid;
            }

            int idx = (int) ((low + 1) % m);
            long val = (low - idx) / m;
            long sat = ((val - eb[idx]) / ea[idx] + 1) / 2;
            basis[idx] = sat;
            low++;
        }

        long cost = 0;
        for (int i = 0; i < m; i++)
            cost += ea[i] * basis[i] * basis[i] + eb[i] * basis[i];

        return cost;
    }

    static boolean matroidUnionFeasible(long treshold, long[] basis, int k) {
        long[] indep = matroidUnionComputeIndepSet(treshold, basis);

        long rank = 0;
        for (long x : indep) rank += x;

        int src = 0;
        int snk = n + m + 1;
        int nodes = n + m + 2;

        Dinic d = new Dinic(nodes);

        for (int v = 0; v < n; v++)
            d.addEdge(src, v + 1, k);

        for (int i = 0; i < m; i++) {
            int edgeNode = n + 1 + i;

            d.addEdge(eu[i] + 1, edgeNode, INF);
            d.addEdge(ev[i] + 1, edgeNode, INF);

            d.addEdge(edgeNode, snk, indep[i]);
        }

        if (d.maxFlow(src, snk) < rank) return false;

        for (int pivot = 0; pivot < n; pivot++) {
            Dinic d2 = new Dinic(nodes);

            for (int v = 0; v < n; v++)
                if (v != pivot)
                    d2.addEdge(src, v + 1, k);

            for (int i = 0; i < m; i++) {
                int edgeNode = n + 1 + i;

                d2.addEdge(eu[i] + 1, edgeNode, INF);
                d2.addEdge(ev[i] + 1, edgeNode, INF);

                d2.addEdge(edgeNode, snk, indep[i]);
            }

            if (d2.maxFlow(src, snk) < rank) return false;
        }

        return true;
    }

    static long[] matroidUnionComputeIndepSet(long treshold, long[] basis) {
        long[] indep = new long[m];

        for (int i = 0; i < m; i++) {
            long val = (treshold - i) / m;

            if (val < 0) {
                indep[i] = 0;
                continue;
            }

            long t = ((val - eb[i]) / ea[i] + 1) / 2;
            indep[i] = Math.max(0, Math.min(basis[i], t));
        }

        return indep;
    }

    static class Dinic {
        int n;
        int[] head, next, to, level, cur;
        long[] cap;
        int cnt = 0;

        Dinic(int n) {
            this.n = n;
            head = new int[n];
            Arrays.fill(head, -1);

            next = new int[6 * (n + 10)];
            to = new int[6 * (n + 10)];
            cap = new long[6 * (n + 10)];

            level = new int[n];
            cur = new int[n];
        }

        void addEdge(int u, int v, long c) {
            to[cnt] = v;
            cap[cnt] = c;
            next[cnt] = head[u];
            head[u] = cnt++;

            to[cnt] = u;
            cap[cnt] = 0;
            next[cnt] = head[v];
            head[v] = cnt++;
        }

        boolean bfs(int s, int t) {
            Arrays.fill(level, -1);

            Queue<Integer> q = new ArrayDeque<>();

            level[s] = 0;
            q.add(s);

            while (!q.isEmpty()) {
                int u = q.poll();
                for (int e = head[u]; e != -1; e = next[e]) {
                    if (cap[e] > 0 && level[to[e]] < 0) {
                        level[to[e]] = level[u] + 1;
                        q.add(to[e]);
                    }
                }
            }

            return level[t] >= 0;
        }

        long dfs(int u, int t, long pushed) {
            if (u == t) return pushed;

            for (; cur[u] != -1; cur[u] = next[cur[u]]) {
                int e = cur[u], v = to[e];

                if (cap[e] <= 0 || level[v] != level[u] + 1) continue;

                long f = dfs(v, t, Math.min(pushed, cap[e]));

                if (f > 0) {
                    cap[e] -= f;
                    cap[e ^ 1] += f;
                    return f;
                }
            }

            return 0;
        }

        long maxFlow(int s, int t) {
            long flow = 0;

            while (bfs(s, t)) {
                System.arraycopy(head, 0, cur, 0, n);

                long f;

                while ((f = dfs(s, t, Long.MAX_VALUE)) > 0)
                    flow += f;
            }

            return flow;
        }
    }
}
