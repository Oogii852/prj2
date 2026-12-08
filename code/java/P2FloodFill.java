// Problem 2: Flood Fill (LeetCode 733)
// Depth-first search (DFS) with an explicit stack (no deep recursion on large images)
import java.util.Arrays;

public class P2FloodFill {

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old = image[sr][sc];
        if (old == color) return image;                  // nothing to change (also avoids infinite loop)
        int rows = image.length, cols = image[0].length;
        int[] stack = new int[rows * cols];              // each pixel is pushed at most once
        int top = 0;
        image[sr][sc] = color;                           // paint when pushed = visited mark
        stack[top++] = sr * cols + sc;
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        while (top > 0) {
            int cell = stack[--top];                     // take the most recent pixel (DFS order)
            int r = cell / cols, c = cell % cols;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && image[nr][nc] == old) {
                    image[nr][nc] = color;
                    stack[top++] = nr * cols + nc;
                }
            }
        }
        return image;
    }

    public static void main(String[] args) {
        int[][][] in = {
                {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}},
                {{0, 0, 0}, {0, 0, 0}},
                {{0, 0, 0}, {0, 1, 1}},
                {{1, 0, 1}, {0, 1, 0}, {1, 0, 1}},
        };
        int[][] start = {{1, 1, 2}, {0, 0, 0}, {1, 1, 1}, {1, 1, 3}};
        int[][][] exp = {
                {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}},
                {{0, 0, 0}, {0, 0, 0}},
                {{0, 0, 0}, {0, 1, 1}},
                {{1, 0, 1}, {0, 3, 0}, {1, 0, 1}},
        };
        int passed = 0;
        for (int t = 0; t < in.length; t++) {
            int[][] got = floodFill(in[t], start[t][0], start[t][1], start[t][2]);
            boolean ok = Arrays.deepEquals(got, exp[t]);
            if (ok) passed++;
            System.out.printf("Test %d: %s  %s%n", t + 1, Arrays.deepToString(got), ok ? "PASS" : "FAIL");
        }
        System.out.println(passed + "/" + in.length + " passed");
    }
}
