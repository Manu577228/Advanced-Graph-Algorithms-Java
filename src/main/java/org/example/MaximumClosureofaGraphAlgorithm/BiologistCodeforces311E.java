package org.example.MaximumClosureofaGraphAlgorithm;

import java.util.*;
import java.io.*;

public class BiologistCodeforces311E {
    static int[] to, cap, next, head;
    static int[] dis, gap;
    static int top, S, T, N;
    static int ans = 0;
    static final int INF = 1000000000;

    static void init(int maxNodes, int maxEdges) {
        to = new int[maxEdges];
        cap = new int[maxEdges];
        next = new int[maxEdges];
        head = new int[maxNodes];
        dis = new int[maxNodes];
        gap = new int[maxNodes];

        Arrays.fill(head, -1);
        top = 1;
    }

    static void add(int u, int v, int w) {
        top++;
        to[top] = v;
        cap[top] = w;
        next[top] = head[u];
        head[u] = top;
    }

    static void addEdge(int u, int v, int w) {
        add(u, v, w);
        add(v, u, 0);
    }

    static void implies(int p, int q) {
        add(q, p, INF);
        add(p, q, 0);
    }

    static void setValue(int i, int j, int k) {
        k = -k;

        if (j == 0) {
            if (k > 0) {
                add(i, T, k);
                add(T, i, 0);
            } else {
                ans += k;
                add(S, i, -k);
                add(i, S, 0);
            }
        } else {
            if (k > 0) {
                add(S, i, k);
                add(i, S, 0);
            } else {
                ans += k;
                add(i, T, -k);
                add(T, i, 0);
            }
        }
    }

    static int sap(int x, int flow) {
        if (x == T) return flow;

        int res = 0;

        for (int i = head[x]; i != -1; i = next[i]) {
            if (cap[i] > 0 && dis[x] == dis[to[i]] + 1) {
                int delta = sap(to[i], Math.min(cap[i], flow));

                cap[i] -= delta;
                cap[i ^ 1] += delta;

                flow -= delta;
                res += delta;

                if (dis[S] >= N || flow == 0) return res;
            }
        }

        gap[dis[x]]--;

        if (gap[dis[x]] == 0) dis[S] = N;

        dis[x]++;
        gap[dis[x]]++;

        return res;
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int P = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        S = P + Q + 1;
        T = P + Q + 2;
        N = T;

        init(N + 5, 400000);

        int[] ini = new int[P + 1];
        int[] v = new int[P + 1];

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= P; i++)
            ini[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= P; i++)
            v[i] = Integer.parseInt(st.nextToken());

        for (int i = 1; i <= P; i++)
            setValue(i, ini[i] == 0 ? 1 : 0, -v[i]);

        for (int i = 1; i <= Q; i++) {

            st = new StringTokenizer(br.readLine());

            int opr = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int[] dogs = new int[M];

            for (int k = 0; k < M; k++)
                dogs[k] = Integer.parseInt(st.nextToken());

            int friend_ = Integer.parseInt(st.nextToken());

            if (opr == 0) {

                for (int x : dogs)
                    implies(x, P + i);

                setValue(P + i, 0, w);

                if (friend_ == 1)
                    setValue(P + i, 1, -K);

            } else {

                for (int x : dogs)
                    implies(P + i, x);

                setValue(P + i, 1, w);

                if (friend_ == 1)
                    setValue(P + i, 0, -K);
            }
        }

        gap[0] = N;

        while (dis[S] < N)
            ans += sap(S, INF);

        ans = -ans;

        PrintWriter out = new PrintWriter(System.out);
        out.println(ans);
        out.flush();
    }
}
