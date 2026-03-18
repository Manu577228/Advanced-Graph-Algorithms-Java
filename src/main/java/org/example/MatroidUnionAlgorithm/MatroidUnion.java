package org.example.MatroidUnionAlgorithm;

//The Matroid Union Algorithm finds the largest possible set
//that is independent in the union of multiple matroids.
//It extends the concept of matching/greedy by using
//augmenting paths to combine independent sets across matroids.

import java.io.*;
import java.util.*;

public class MatroidUnion {
    static int n = 3;

    static boolean matroid1(boolean[] set) {
        int cnt = 0;
        for (int i = 0; i < n; i++) if (set[i]) cnt++;
        return cnt <= 1;
    }

    static boolean matroid2(boolean[] set) {
        int cnt = 0;
        for (int i = 0; i < n; i++) if (set[i]) cnt++;
        return cnt <= 2;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        boolean[] res = new boolean[n];

        for (int i = 0; i < n; i++) {
            res[i] = true;

            if (!matroid1(res) || !matroid2(res)) {
                boolean added = false;

                for (int j = 0; j < n; j++) {
                    if (res[j] && j != i) {
                        res[j] = false;

                        if (matroid1(res) && matroid2(res)) {
                            added = true;
                            break;
                        }

                        res[j] = true;
                    }
                }

                if (!added) res[i] = false;
            }
        }
        for (int i = 0; i < n; i++) {
            if (res[i]) out.print((char) ('a' + i) + " ");
        }
        out.flush();
    }
}
