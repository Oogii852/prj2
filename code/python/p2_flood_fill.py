"""Problem 2: Flood Fill (LeetCode 733)
Depth-first search (DFS) with an explicit stack (no deep recursion on large images)
"""


def flood_fill(image, sr, sc, color):
    old = image[sr][sc]
    if old == color:                            # nothing to change (also avoids infinite loop)
        return image
    rows, cols = len(image), len(image[0])
    image[sr][sc] = color                       # paint when pushed = visited mark
    stack = [(sr, sc)]
    while stack:
        r, c = stack.pop()                      # take the most recent pixel (DFS order)
        for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
            if 0 <= nr < rows and 0 <= nc < cols and image[nr][nc] == old:
                image[nr][nc] = color
                stack.append((nr, nc))
    return image


class Solution:
    def floodFill(self, image, sr, sc, color):
        return flood_fill(image, sr, sc, color)


if __name__ == "__main__":
    tests = [
        ([[1, 1, 1], [1, 1, 0], [1, 0, 1]], 1, 1, 2, [[2, 2, 2], [2, 2, 0], [2, 0, 1]]),
        ([[0, 0, 0], [0, 0, 0]], 0, 0, 0, [[0, 0, 0], [0, 0, 0]]),
        ([[0, 0, 0], [0, 1, 1]], 1, 1, 1, [[0, 0, 0], [0, 1, 1]]),
        ([[1, 0, 1], [0, 1, 0], [1, 0, 1]], 1, 1, 3, [[1, 0, 1], [0, 3, 0], [1, 0, 1]]),
    ]
    passed = 0
    for t, (img, sr, sc, color, exp) in enumerate(tests, 1):
        got = flood_fill(img, sr, sc, color)
        ok = got == exp
        passed += ok
        print(f"Test {t}: {got}  {'PASS' if ok else 'FAIL'}")
    print(f"{passed}/{len(tests)} passed")
