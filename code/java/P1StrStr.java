// Problem 1: Find the Index of the First Occurrence in a String (LeetCode 28)
// KMP (Knuth-Morris-Pratt) string search, no built-in search function (indexOf, contains ...)
public class P1StrStr {

    // lps[i] = length of the longest proper prefix of needle[0..i] that is also its suffix
    static int[] buildLps(String needle) {
        int m = needle.length();
        int[] lps = new int[m];
        int len = 0;                                     // length of the current matched prefix
        for (int i = 1; i < m; ) {
            if (needle.charAt(i) == needle.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];                      // fall back, i stays
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    public static int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        int[] lps = buildLps(needle);
        int j = 0;                                       // number of matched characters of needle
        for (int i = 0; i < n; i++) {                    // i never moves back
            while (j > 0 && haystack.charAt(i) != needle.charAt(j)) j = lps[j - 1];
            if (haystack.charAt(i) == needle.charAt(j)) j++;
            if (j == m) return i - m + 1;                // full match ends at i
        }
        return -1;
    }

    // naive search, used only for comparison in tests and benchmark
    public static int strStrNaive(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        for (int i = 0; i + m <= n; i++) {
            int k = 0;
            while (k < m && haystack.charAt(i + k) == needle.charAt(k)) k++;
            if (k == m) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        String[][] tests = {
                {"sadbutsad", "sad", "0"}, {"leetcode", "leeto", "-1"}, {"a", "a", "0"},
                {"mississippi", "issip", "4"}, {"aaaaab", "aab", "3"}, {"abc", "abcd", "-1"},
        };
        int passed = 0;
        for (int t = 0; t < tests.length; t++) {
            String h = tests[t][0], nd = tests[t][1];
            int exp = Integer.parseInt(tests[t][2]);
            int got = strStr(h, nd);
            boolean ok = got == exp && strStrNaive(h, nd) == exp;
            if (ok) passed++;
            System.out.printf("Test %d: (\"%s\", \"%s\") -> %d, expected %d  %s%n",
                    t + 1, h, nd, got, exp, ok ? "PASS" : "FAIL");
        }
        System.out.println(passed + "/" + tests.length + " passed");
    }
}
