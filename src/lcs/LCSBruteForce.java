/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lcs;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author omari
 */
public class LCSBruteForce {

    public LCSBruteForce() {
    }
    
    public static LCSResult run(String x, String y) 
    {
        x = x.toLowerCase();
        y = y.toLowerCase();
        if (x.length() > y.length()) {
            String tmp = x; x = y; y = tmp;
        }

        int n = x.length();
        int m = y.length();
        int total = 1 << n;

        String best = "";
        long start = System.nanoTime();
        int count = 0;

        for (int mask = 0; mask < total; mask++) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                count++;
                if ((mask & (1 << i)) != 0) {
                    sb.append(x.charAt(i));
                }
            }

            String subseq = sb.toString();

            if (isSubsequence(subseq, y)) {
                count++;
                if (subseq.length() > best.length()) {
                    best = subseq;
                }
            }
        }
        best = best.toUpperCase();
        long end = System.nanoTime();
        return new LCSResult(best.length(), best, end - start, count);
    }

    private static boolean isSubsequence(String s, String t) 
    {
        int i = 0, j = 0;

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) i++;
            j++;
        }
        return i == s.length();
    }

}
