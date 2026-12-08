// Problem 4: Jump Game II (LeetCode 45)
// B level: backward greedy - from the end, jump back to the LEFTMOST index that reaches it, O(n^2)
// A level: forward greedy (implicit BFS by levels) - one pass with a jump window, O(n)
public class P4JumpGame {

    // B: target = last index; each step picks the leftmost i with i + nums[i] >= target
    public static int jumpB(int[] nums) {
        int target = nums.length - 1, jumps = 0;
        while (target > 0) {
            for (int i = 0; i < target; i++) {           // scan from the left
                if (i + nums[i] >= target) {             // farthest-back position that reaches target
                    target = i;
                    jumps++;
                    break;
                }
            }
        }
        return jumps;
    }

    // A: [start, end] = indices reachable with `jumps` jumps (one BFS level)
    public static int jumpA(int[] nums) {
        int jumps = 0, end = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);  // best reach of the next level
            if (i == end) {                              // current level finished -> must jump
                jumps++;
                end = farthest;
                if (end >= nums.length - 1) break;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        int[][] tests = {{2, 3, 1, 1, 4}, {2, 3, 0, 1, 4}, {0}, {1, 2}, {1, 1, 1, 1}, {5, 9, 3, 2, 1, 0, 2, 3, 3, 1, 0, 0}};
        int[] exp = {2, 2, 0, 1, 3, 3};
        int passed = 0;
        for (int t = 0; t < tests.length; t++) {
            int b = jumpB(tests[t]), a = jumpA(tests[t]);
            boolean ok = b == exp[t] && a == exp[t];
            if (ok) passed++;
            System.out.printf("Test %d: %s -> B=%d, A=%d, expected %d  %s%n",
                    t + 1, java.util.Arrays.toString(tests[t]), b, a, exp[t], ok ? "PASS" : "FAIL");
        }
        System.out.println(passed + "/" + tests.length + " passed");
    }
}
