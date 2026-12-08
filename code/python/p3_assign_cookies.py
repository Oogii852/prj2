"""Problem 3: Assign Cookies (LeetCode 455)
Greedy: sort both lists, give each child the smallest cookie that satisfies them
"""


def find_content_children(g, s):
    g = sorted(g)                               # greed factors, ascending
    s = sorted(s)                               # cookie sizes, ascending
    child = 0
    for size in s:
        if child == len(g):
            break
        if size >= g[child]:                    # smallest enough cookie -> content child
            child += 1
        # otherwise this cookie is too small for every remaining child: skip it
    return child


class Solution:
    def findContentChildren(self, g, s):
        return find_content_children(g, s)


if __name__ == "__main__":
    tests = [([1, 2, 3], [1, 1], 1), ([1, 2], [1, 2, 3], 2), ([10, 9, 8, 7], [5, 6, 7, 8], 2),
             ([1, 2, 3], [], 0), ([2], [1, 1, 1], 0), ([1, 1, 1], [3], 1)]
    passed = 0
    for t, (g, s, exp) in enumerate(tests, 1):
        got = find_content_children(g, s)
        ok = got == exp
        passed += ok
        print(f"Test {t}: g={g}, s={s} -> {got}, expected {exp}  {'PASS' if ok else 'FAIL'}")
    print(f"{passed}/{len(tests)} passed")
