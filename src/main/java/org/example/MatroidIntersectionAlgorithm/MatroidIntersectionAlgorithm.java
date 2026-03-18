package org.example.MatroidIntersectionAlgorithm;

//    Matroid Intersection Algorithm finds the largest set of elements that is
//    independent in two different matroids simultaneously.
//    It generalizes many optimization problems such as
//    bipartite matching, spanning trees, and scheduling constraints.
//    The algorithm incrementally grows a feasible set using
//    augmenting paths while maintaining independence in both matroids.

import java.io.*;
import java.util.*;

public class MatroidIntersectionAlgorithm {
    static int k = 2;

    static boolean matroid1(List<Integer> s) {
        return s.size() <= k;
    }

    static boolean matroid2(List<Integer> s) {
        int sum = 0;
        for (int v : s) sum += v;
        return sum % 2 == 0;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int[] e = {1, 2, 3, 4};

        List<Integer> ans = new ArrayList<>();

        for (int x : e) {
            ans.add(x);

            if (!(matroid1(ans) && matroid2(ans))) {
                ans.remove(ans.size() - 1);
            }
        }

        for (int v : ans) {
            out.print(v + " ");
        }

        out.println();
        out.flush();
    }
}
