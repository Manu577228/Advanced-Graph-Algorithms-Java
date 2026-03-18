package org.example.HowardsMinimumCycleMeanAlgorithm;

import java.io.*;
import java.util.*;

public class MaximizingYourWinnings {
    static final double INF = 1e15;
    static int N;
    static double[][] W;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        while (true) {
            int n = Integer.parseInt(br.readLine().trim());
            if (n == 0) break;

            N = n;
            W = new double[N][N];

            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());

                for (int j = 0; j < N; j++)
                    W[i][j] = Double.parseDouble(st.nextToken());
            }

            int t = Integer.parseInt(br.readLine().trim());
            out.println(howardSolve(t, true) + " " + howardSolve(t, false));

        }

        out.flush();
    }

    static long howardSolve(int t, boolean maximize) {
        double lambda = howardPolicyIteration(maximize);
        double sentinel = maximize ? -INF : INF;
        double[] dp = new double[N];

        Arrays.fill(dp, sentinel);

        dp[0] = 0.0;

        for (int step = 0; step < t; step++) {
            double[] ndp = new double[N];
            Arrays.fill(ndp, sentinel);

            for (int j = 0; j < N; j++) {
                for (int i = 0; i < N; i++) {
                    if (dp[i] == sentinel) continue;
                    double val = dp[i] + W[i][j];

                    if (maximize ? val > ndp[j] : val < ndp[j]) ndp[j] = val;
                }
            }

            boolean settled = true;

            for (int i = 0; i < N; i++) {
                if (ndp[i] == sentinel) continue;

                if (dp[i] == sentinel) {
                    settled = false;
                    break;
                }

                if (Math.abs((ndp[i] - dp[i]) - lambda) > 1e-6) {
                    settled = false;
                    break;
                }
            }

            dp = ndp;
            if (settled) {
                int remaining = t - 1 - step;

                if (remaining > 0) {
                    for (int i = 0; i < N; i++) if (dp[i] != sentinel) dp[i] += lambda * remaining;
                }

                break;
            }
        }

        double best = maximize ? -INF : INF;

        for (double v : dp)
            if (v != sentinel && (maximize ? v > best : v < best)) best = v;

        return Math.round(best);
    }

    static double howardPolicyIteration(boolean maximize) {
        int[] pi = new int[N];
        for (int i = 0; i < N; i++) {
            pi[i] = 0;
            double best = maximize ? -INF : INF;

            for (int j = 0; j < N; j++) {
                if (maximize ? W[i][j] > best : W[i][j] < best) {
                    best = W[i][j];
                    pi[i] = j;
                }
            }
        }

        double lambda = 0;
        double[] v = new double[N];

        for (int iter = 0; iter < N * N + 10; iter++) {
            int[] visited = new int[N];

            int[] cycleID = new int[N];
            Arrays.fill(cycleID, -1);

            double[] cycleLambda = new double[N];

            int numCycles = 0;
            Arrays.fill(v, 0);

            for (int start = 0; start < N; start++) {
                if (visited[start] != 0) continue;

                List<Integer> path = new ArrayList<>();
                int curr = start;

                while (visited[curr] == 0) {
                    visited[curr] = 1;
                    path.add(curr);
                    curr = pi[curr];
                }

                if (visited[curr] == 1) {
                    double cycleWeight = 0;
                    int cycleLen = 0;
                    int c = curr;

                    do {
                        cycleWeight += W[c][pi[c]];
                        cycleLen++;
                        cycleID[c] = numCycles;
                        c = pi[c];
                    } while (c != curr);

                    double lam = cycleWeight / cycleLen;
                    cycleLambda[numCycles] = lam;

                    double runningV = 0;
                    c = curr;

                    do {
                        v[c] = runningV;
                        runningV += W[c][pi[c]] - lam;
                        c = pi[c];
                    } while (c != curr);

                    numCycles++;
                }

                for (int node : path) visited[node] = 2;
            }

            lambda = maximize ? -INF : INF;

            for (int c = 0; c < numCycles; c++) {
                if (maximize ? cycleLambda[c] > lambda : cycleLambda[c] < lambda)
                    lambda = cycleLambda[c];
            }

            List<List<Integer>> revPi = new ArrayList<>();
            for (int i = 0; i < N; i++) revPi.add(new ArrayList<>());

            boolean[] onCycle = new boolean[N];
            for (int i = 0; i < N; i++) if (cycleID[i] >= 0) onCycle[i] = true;

            Queue<Integer> queue = new LinkedList<>();
            boolean[] inQueue = new boolean[N];

            for (int i = 0; i < N; i++) {
                revPi.get(pi[i]).add(i);
                if (onCycle[i]) {
                    queue.add(i);
                    inQueue[i] = true;
                }
            }

            while (!queue.isEmpty()) {
                int node = queue.poll();

                for (int pred : revPi.get(node)) {
                    if (!onCycle[pred] && !inQueue[pred]) {

                        v[pred] = v[node] - W[pred][pi[pred]] + lambda;
                        queue.add(pred);
                        inQueue[pred] = true;
                    }
                }
            }

            boolean improved = false;

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    double curr = W[i][pi[i]] - v[pi[i]];
                    double cand = W[i][j] - v[j];

                    if (maximize ? cand > curr + 1e-9 : cand < curr - 1e-9) {
                        pi[i] = j;
                        improved = true;
                    }
                }
            }

            if (!improved) break;
        }

        return lambda;
    }
}

