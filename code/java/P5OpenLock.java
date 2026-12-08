// Problem 5: Open the Lock (LeetCode 752)
// B level: breadth-first search (BFS) over string states, HashSet for visited and deadends
// A level: bidirectional BFS over integer states (0..10^k-1), boolean arrays, no strings
// Works for any number of wheels k = target.length() (LeetCode uses k = 4)
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

public class P5OpenLock {

    // ---------------------------------------------------------------- B
    public static int openLockB(String[] deadends, String target) {
        int k = target.length();
        String start = "0".repeat(k);
        Set<String> visited = new HashSet<>();
        for (String d : deadends) visited.add(d);        // deadends are never entered
        if (visited.contains(start)) return -1;
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.add(start);
        visited.add(start);
        int steps = 0;
        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {   // one BFS level
                String cur = queue.poll();
                if (cur.equals(target)) return steps;
                char[] c = cur.toCharArray();
                for (int w = 0; w < k; w++) {
                    char orig = c[w];
                    for (int d = -1; d <= 1; d += 2) {   // turn wheel w down / up
                        c[w] = (char) ('0' + (orig - '0' + d + 10) % 10);
                        String next = new String(c);
                        if (visited.add(next)) queue.add(next);
                    }
                    c[w] = orig;
                }
            }
            steps++;
        }
        return -1;
    }

    // ---------------------------------------------------------------- A
    public static int openLockA(String[] deadends, String target) {
        int k = target.length();
        int total = 1;
        for (int i = 0; i < k; i++) total *= 10;
        int[] pow = new int[k];
        pow[0] = 1;
        for (int i = 1; i < k; i++) pow[i] = pow[i - 1] * 10;
        boolean[] dead = new boolean[total];
        for (String d : deadends) dead[Integer.parseInt(d)] = true;
        int goal = Integer.parseInt(target);
        if (dead[0] || dead[goal]) return -1;
        if (goal == 0) return 0;

        boolean[] seenA = new boolean[total], seenB = new boolean[total];
        int[] frontA = new int[total], frontB = new int[total], next = new int[total];
        int sizeA = 1, sizeB = 1;
        frontA[0] = 0;
        seenA[0] = true;
        frontB[0] = goal;
        seenB[goal] = true;
        int steps = 0;
        while (sizeA > 0 && sizeB > 0) {
            if (sizeA > sizeB) {                         // always expand the smaller frontier
                int[] t = frontA; frontA = frontB; frontB = t;
                boolean[] s = seenA; seenA = seenB; seenB = s;
                int z = sizeA; sizeA = sizeB; sizeB = z;
            }
            steps++;
            int n = 0;
            for (int i = 0; i < sizeA; i++) {
                int cur = frontA[i];
                for (int w = 0; w < k; w++) {
                    int digit = cur / pow[w] % 10;
                    int up = cur + (digit == 9 ? -9 : 1) * pow[w];
                    int down = cur + (digit == 0 ? 9 : -1) * pow[w];
                    for (int nb = 0; nb < 2; nb++) {
                        int v = nb == 0 ? up : down;
                        if (seenB[v]) return steps;      // the two searches met
                        if (!seenA[v] && !dead[v]) {
                            seenA[v] = true;
                            next[n++] = v;
                        }
                    }
                }
            }
            int[] t = frontA; frontA = next; next = t;
            sizeA = n;
        }
        return -1;
    }

    public static void main(String[] args) {
        String[][] dead = {
                {"0201", "0101", "0102", "1212", "2002"}, {"8888"},
                {"8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"}, {"0000"}, {}, {},
        };
        String[] target = {"0202", "0009", "8888", "8888", "0000", "5555"};
        int[] exp = {6, 1, -1, -1, 0, 20};
        int passed = 0;
        for (int t = 0; t < target.length; t++) {
            int b = openLockB(dead[t], target[t]), a = openLockA(dead[t], target[t]);
            boolean ok = b == exp[t] && a == exp[t];
            if (ok) passed++;
            System.out.printf("Test %d: target=\"%s\", %d deadends -> B=%d, A=%d, expected %d  %s%n",
                    t + 1, target[t], dead[t].length, b, a, exp[t], ok ? "PASS" : "FAIL");
        }
        System.out.println(passed + "/" + target.length + " passed");
    }
}
