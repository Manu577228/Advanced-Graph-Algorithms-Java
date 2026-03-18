package org.example.SteinerForestAlgorithm;

import java.util.*;

public class PeachBlossomSpringUVA1496 {
    static final int INF = 1 << 28;
    static int n;
    static List<int[]>[] adj;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            adj = new List[n];

            for (int i = 0; i < n; i++)
                adj[i] = new ArrayList<>();

            for (int e = 0; e < m; e++) {
                int u = sc.nextInt() - 1;
                int v = sc.nextInt() - 1;

                int w = sc.nextInt();

                adj[u].add(new int[]{v, w});
                adj[v].add(new int[]{u, w});
            }

            int numT = 2 * k;
            int[] term = new int[numT];

            for (int i = 0; i < k; i++) term[i] = i;

            for (int i = 0; i < k; i++) term[k + i] = n - k + i;

            int[][] dp = steinerDP(numT, term);

            int[] minDP = new int[1 << numT];
            Arrays.fill(minDP, INF);

            for (int S = 0; S < (1 << numT); S++)
                for (int v = 0; v < n; v++)
                    minDP[S] = Math.min(minDP[S], dp[S][v]);

            int[] perm = new int[k];

            for (int i = 0; i < k; i++)
                perm[i] = i;

            int ans = INF;

            do {
                int[] forestDP = new int[1 << k];
                Arrays.fill(forestDP, INF);

                forestDP[0] = 0;

                for (int P = 1; P < (1 << k); P++) {
                    for (int Q = P; Q > 0; Q = (Q - 1) & P) {
                        int tmask = 0;

                        for (int i = 0; i < k; i++)
                            if ((Q >> i & 1) == 1) {
                                tmask |= (1 << i);
                                tmask |= (1 << (k + perm[i]));
                            }

                        int tc = minDP[tmask];
                        int rem = P ^ Q;

                        if (tc < INF && forestDP[rem] < INF)
                            forestDP[P] = Math.min(forestDP[P], tc + forestDP[rem]);

                        if (Q == 0) break;
                    }
                }

                ans = Math.min(ans, forestDP[(1 << k) - 1]);
            } while (nextPermutation(perm));

            System.out.println(ans >= INF ? "No solution" : ans);
        }
    }


    static int[][] steinerDP(int numT, int[] term) {
        int[][] dp = new int[1 << numT][n];

        for (int[] row : dp) Arrays.fill(row, INF);

        for (int i = 0; i < numT; i++) dp[1 << i][term[i]] = 0;

        for (int S = 1; S < (1 << numT); S++) {
            for (int sub = (S - 1) & S; sub > 0; sub = (sub - 1) & S) {
                int comp = S ^ sub;

                if (sub < comp) continue;

                for (int v = 0; v < n; v++)
                    if (dp[sub][v] < INF && dp[comp][v] < INF)
                        dp[S][v] = Math.min(dp[S][v], dp[sub][v] + dp[comp][v]);
            }

            int[] d = dp[S].clone();

            PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(x -> x[0]));

            for (int v = 0; v < n; v++)
                if (d[v] < INF)
                    pq.add(new int[]{
                            d[v], v
                    });

            while (!pq.isEmpty()) {
                int[] cur = pq.poll();

                if (cur[0] > d[cur[1]]) continue;

                for (int[] nb : adj[cur[1]])
                    if (d[cur[1]] + nb[1] < d[nb[0]]) {
                        d[nb[0]] = d[cur[1]] + nb[1];
                        pq.add(new int[]{
                                d[nb[0]], nb[0]
                        });
                    }
            }

            dp[S] = d;
        }

        return dp;
    }

    static boolean nextPermutation(int[] a) {
        int i = a.length - 2;

        while (i >= 0 && a[i] >= a[i + 1]) i--;

        if (i < 0) {
            Arrays.sort(a);
            return false;
        }

        int j = a.length - 1;

        while (a[j] <= a[i]) j--;

        int t = a[i];
        a[i] = a[j];
        a[j] = t;

        for (int l = i + 1, r = a.length - 1; l < r; l++, r--) {
            t = a[l];
            a[l] = a[r];
            a[r] = t;
        }

        return true;
    }
}
