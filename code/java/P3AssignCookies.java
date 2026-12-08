// Problem 3: Assign Cookies (LeetCode 455)
// Greedy: sort both arrays, give each child the smallest cookie that satisfies them
import java.util.Arrays;

public class P3AssignCookies {

    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);                                  // greed factors, ascending
        Arrays.sort(s);                                  // cookie sizes, ascending
        int child = 0;
        for (int cookie = 0; cookie < s.length && child < g.length; cookie++) {
            if (s[cookie] >= g[child]) child++;          // smallest enough cookie -> content child
            // otherwise this cookie is too small for every remaining child: skip it
        }
        return child;
    }

    public static void main(String[] args) {
        int[][][] tests = {
                {{1, 2, 3}, {1, 1}}, {{1, 2}, {1, 2, 3}}, {{10, 9, 8, 7}, {5, 6, 7, 8}},
                {{1, 2, 3}, {}}, {{2}, {1, 1, 1}}, {{1, 1, 1}, {3}},
        };
        int[] exp = {1, 2, 2, 0, 0, 1};
        int passed = 0;
        for (int t = 0; t < tests.length; t++) {
            String in = "g=" + Arrays.toString(tests[t][0]) + ", s=" + Arrays.toString(tests[t][1]);
            int got = findContentChildren(tests[t][0].clone(), tests[t][1].clone());
            boolean ok = got == exp[t];
            if (ok) passed++;
            System.out.printf("Test %d: %s -> %d, expected %d  %s%n", t + 1, in, got, exp[t], ok ? "PASS" : "FAIL");
        }
        System.out.println(passed + "/" + tests.length + " passed");
    }
}
