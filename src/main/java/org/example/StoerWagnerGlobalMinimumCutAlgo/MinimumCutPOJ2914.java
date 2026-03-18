package org.example.StoerWagnerGlobalMinimumCutAlgo;

//Stoer–Wagner Minimum Cut Algorithm is a deterministic algorithm
//used to find the global minimum cut of an undirected weighted graph.
//
//It repeatedly performs minimum cut phases by greedily growing a set of
//vertices and contracting nodes until only one vertex remains. The smallest cut
//found across all phases is the global minimum cut.

import java.io.*;
import java.util.*;

class MinimumCutPOJ2914 {
    static long StoerWagner(long[][] g, int n){
        int[] v = new int[n];

        for(int i = 0; i < n; i++) v[i] = i;

        long best = Long.MAX_VALUE;

        while(n > 1){
            long[] w = new long[n];
            boolean[] added = new boolean[n];

            int prev = -1, last = -1;

            for(int i = 0; i < n; i++){
                int sel = -1;

                for(int j = 0; j < n; j++)
                    if(!added[j] && (sel == -1 || w[j] > w[sel]))
                        sel = j;

                added[sel] = true;

                prev = last;
                last = sel;

                for(int j = 0; j < n; j++)
                    if(!added[j])
                        w[j] += g[v[sel]][v[j]];
            }

            best = Math.min(best, w[last]);

            for(int j = 0; j < n; j++){
                g[v[prev]][v[j]] += g[v[last]][v[j]];
                g[v[j]][v[prev]] = g[v[prev]][v[j]];
            }

            v[last] = v[n - 1];
            n--;
        }

        return best;
    }

    public static void main(String[] args) throws Exception {

        // Fast input reader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line;  // Store each input line

        // Process multiple test cases until EOF
        while ((line = br.readLine()) != null && !line.isEmpty()) {

            // Parse first line containing n and m
            StringTokenizer st = new StringTokenizer(line);

            int n = Integer.parseInt(st.nextToken()); // number of vertices
            int m = Integer.parseInt(st.nextToken()); // number of edges

            long[][] g = new long[n][n];  // adjacency matrix storing edge counts

            // Read all edges
            for (int i = 0; i < m; i++) {

                st = new StringTokenizer(br.readLine());

                int a = Integer.parseInt(st.nextToken()); // vertex A
                int b = Integer.parseInt(st.nextToken()); // vertex B
                int c = Integer.parseInt(st.nextToken()); // number of edges between A and B

                g[a][b] += c;  // add edges to adjacency matrix
                g[b][a] += c;  // undirected graph (mirror edge)
            }

            // Compute and print minimum cut
            System.out.println(StoerWagner(g, n));
        }
    }
}

