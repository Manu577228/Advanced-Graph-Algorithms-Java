package org.example.MatroidIntersectionAlgorithm;

import java.util.*;
import java.io.*;

public class SeollalCodeforces1284 {

    static final int MAX = 1005;

    static int rows, cols;

    static char[][] grid;

    static int[] cellColor = new int[MAX];

    static int[] edgeU = new int[MAX];
    static int[] edgeV = new int[MAX];
    static int[] edgeWeight = new int[MAX];

    static int edgeCount = 0;
    static int startEdgeIndex = 0;

    static boolean[] chosen = new boolean[MAX];

    static int[] colorUsage = new int[MAX];

    static int[] parentDSU = new int[MAX];
    static int[] rankDSU = new int[MAX];

    static int[] parentVirtual = new int[MAX];
    static int[] rankVirtual = new int[MAX];

    @SuppressWarnings("unchecked")
    static List<Integer>[] graph = new ArrayList[MAX];

    static int[] distance = new int[MAX];
    static int[] parent = new int[MAX];



    static int cellId(int r, int c) {
        return (r - 1) * cols + c;
    }



    static int findDSU(int x) {
        if (parentDSU[x] == x) return x;
        return parentDSU[x] = findDSU(parentDSU[x]);
    }

    static void initDSU(int n) {
        for (int i = 1; i <= n; i++) {
            parentDSU[i] = i;
            rankDSU[i] = 1;
        }
    }

    static void unionDSU(int a, int b) {

        a = findDSU(a);
        b = findDSU(b);

        if (a == b) return;

        if (rankDSU[a] < rankDSU[b]) {
            int t = a;
            a = b;
            b = t;
        }

        parentDSU[b] = a;
        rankDSU[a] = Math.max(rankDSU[a], rankDSU[b] + 1);
    }

    static boolean sameComponentDSU(int a, int b) {
        return findDSU(a) == findDSU(b);
    }



    static int findVirtual(int x) {
        if (parentVirtual[x] == x) return x;
        return parentVirtual[x] = findVirtual(parentVirtual[x]);
    }

    static void initVirtual(int n) {
        for (int i = 1; i <= n; i++) {
            parentVirtual[i] = i;
            rankVirtual[i] = 1;
        }
    }

    static void unionVirtual(int a, int b) {

        a = findVirtual(a);
        b = findVirtual(b);

        if (a == b) return;

        if (rankVirtual[a] < rankVirtual[b]) {
            int t = a;
            a = b;
            b = t;
        }

        parentVirtual[b] = a;
        rankVirtual[a] = Math.max(rankVirtual[a], rankVirtual[b] + 1);
    }

    static boolean sameComponentVirtual(int a, int b) {
        return findVirtual(a) == findVirtual(b);
    }



    static boolean augment() {

        int totalNodes = edgeCount + 3;

        for (int i = startEdgeIndex; i < totalNodes; i++) {

            if (graph[i] == null)
                graph[i] = new ArrayList<>();
            else
                graph[i].clear();

            distance[i] = 0;
        }

        initVirtual(cellId(rows, cols));

        for (int i = startEdgeIndex; i <= edgeCount; i++)
            if (chosen[i])
                unionVirtual(edgeU[i], edgeV[i]);



        for (int i = startEdgeIndex; i <= edgeCount; i++) {

            if (chosen[i]) {

                initDSU(cellId(rows, cols));

                for (int j = startEdgeIndex; j <= edgeCount; j++)
                    if (chosen[j] && i != j)
                        unionDSU(edgeU[j], edgeV[j]);

                for (int j = startEdgeIndex; j <= edgeCount; j++)
                    if (!chosen[j] && !sameComponentDSU(edgeU[j], edgeV[j]))
                        graph[i].add(j);

            } else {

                for (int j = startEdgeIndex; j <= edgeCount; j++)
                    if (chosen[j] && (colorUsage[edgeWeight[i]] < 2 || edgeWeight[i] == edgeWeight[j]))
                        graph[i].add(j);
            }
        }



        for (int i = startEdgeIndex; i <= edgeCount; i++) {

            if (!chosen[i] && !sameComponentVirtual(edgeU[i], edgeV[i]))
                graph[edgeCount + 1].add(i);

            if (!chosen[i] && colorUsage[edgeWeight[i]] < 2)
                graph[i].add(edgeCount + 2);
        }



        int source = edgeCount + 1;
        int sink = edgeCount + 2;

        Queue<Integer> queue = new ArrayDeque<>();

        queue.add(source);
        distance[source] = 1;



        outer:
        while (!queue.isEmpty()) {

            int u = queue.poll();

            for (int v : graph[u]) {

                if (distance[v] == 0) {

                    distance[v] = distance[u] + 1;
                    parent[v] = u;

                    if (v == sink)
                        break outer;

                    queue.add(v);
                }
            }
        }



        if (distance[sink] == 0)
            return false;



        for (int v = parent[sink]; v != source; v = parent[v]) {

            colorUsage[edgeWeight[v]] += 1 - 2 * (chosen[v] ? 1 : 0);
            chosen[v] = !chosen[v];
        }

        return true;
    }



    static void solve(BufferedReader br, StringBuilder out) throws IOException {

        StringTokenizer st = new StringTokenizer(br.readLine());

        rows = Integer.parseInt(st.nextToken());
        cols = Integer.parseInt(st.nextToken());



        while (edgeCount > 0)
            chosen[edgeCount--] = false;



        grid = new char[rows + 1][];



        for (int i = 1; i <= rows; i++) {

            String line = br.readLine();
            grid[i] = (" " + line).toCharArray();

            for (int j = 1; j <= cols; j++) {

                colorUsage[cellId(i, j)] = 0;

                cellColor[cellId(i, j)] = (~(i + j)) & 1;
            }
        }



        colorUsage[cellId(1, 1)] = (int) -1e9;

        int needed = 0;



        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= cols; j++) {

                if (j < cols && grid[i][j] == 'O' && grid[i][j + 1] == 'O') {

                    edgeCount++;

                    edgeU[edgeCount] = cellId(i, j);
                    edgeV[edgeCount] = cellId(i, j + 1);

                    edgeWeight[edgeCount] =
                            cellColor[cellId(i, j)] != 0 ? cellId(i, j) : cellId(i, j + 1);
                }

                if (i < rows && grid[i][j] == 'O' && grid[i + 1][j] == 'O') {

                    edgeCount++;

                    edgeU[edgeCount] = cellId(i, j);
                    edgeV[edgeCount] = cellId(i + 1, j);

                    edgeWeight[edgeCount] =
                            cellColor[cellId(i, j)] != 0 ? cellId(i, j) : cellId(i + 1, j);
                }

                if (cellColor[cellId(i, j)] != 0 && grid[i][j] == 'O' && i + j != 2)
                    needed += 2;

                if (i + j == 2)
                    startEdgeIndex = edgeCount + 1;
            }
        }



        while (augment())
            needed--;



        if (needed != 0) {

            out.append("NO\n");
            return;
        }

        out.append("YES\n");



        initDSU(cellId(rows, cols));

        for (int i = 1; i <= edgeCount; i++)
            if (chosen[i])
                unionDSU(edgeU[i], edgeV[i]);

        for (int i = 1; i <= edgeCount; i++)
            if (!chosen[i] && !sameComponentDSU(edgeU[i], edgeV[i])) {

                unionDSU(edgeU[i], edgeV[i]);
                chosen[i] = true;
            }



        int savedEdgeCount = edgeCount;

        edgeCount = 0;



        char[][] output = new char[2 * rows][2 * cols - 1];



        for (int i = 1; i <= rows; i++) {

            Arrays.fill(output[2 * i - 2], ' ');

            if (i < rows)
                Arrays.fill(output[2 * i - 1], ' ');

            for (int j = 1; j <= cols; j++) {

                output[2 * i - 2][2 * j - 2] = grid[i][j];

                if (j < cols && grid[i][j] == 'O' && grid[i][j + 1] == 'O')
                    if (chosen[++edgeCount])
                        output[2 * i - 2][2 * j - 1] = 'O';

                if (i < rows && grid[i][j] == 'O' && grid[i + 1][j] == 'O')
                    if (chosen[++edgeCount])
                        output[2 * i - 1][2 * j - 2] = 'O';
            }

            out.append(output[2 * i - 2]).append('\n');

            if (i != rows)
                out.append(output[2 * i - 1]).append('\n');
        }

        edgeCount = savedEdgeCount;
    }



    public static void main(String[] args) throws IOException {

        for (int i = 0; i < MAX; i++)
            graph[i] = new ArrayList<>();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder output = new StringBuilder();

        int tc = Integer.parseInt(br.readLine().trim());

        while (tc-- > 0)
            solve(br, output);

        System.out.print(output);
    }
}