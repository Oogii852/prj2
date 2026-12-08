"""Problem 1: Find the Index of the First Occurrence in a String (LeetCode 28)
KMP (Knuth-Morris-Pratt) string search, no built-in search function (find, index, in ...)
"""


def build_lps(needle):
    # lps[i] = length of the longest proper prefix of needle[0..i] that is also its suffix
    m = len(needle)
    lps = [0] * m
    length, i = 0, 1                            # length of the current matched prefix
    while i < m:
        if needle[i] == needle[length]:
            length += 1
            lps[i] = length
            i += 1
        elif length > 0:
            length = lps[length - 1]            # fall back, i stays
        else:
            lps[i] = 0
            i += 1
    return lps


def str_str(haystack, needle):
    n, m = len(haystack), len(needle)
    if m == 0:
        return 0
    lps = build_lps(needle)
    j = 0                                       # number of matched characters of needle
    for i in range(n):                          # i never moves back
        c = haystack[i]
        while j > 0 and c != needle[j]:
            j = lps[j - 1]
        if c == needle[j]:
            j += 1
            if j == m:                          # full match ends at i
                return i - m + 1
    return -1


def str_str_naive(haystack, needle):
    """naive search, used only for comparison in tests and benchmark"""
    n, m = len(haystack), len(needle)
    for i in range(n - m + 1):
        k = 0
        while k < m and haystack[i + k] == needle[k]:
            k += 1
        if k == m:
            return i
    return -1


class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        return str_str(haystack, needle)


if __name__ == "__main__":
    tests = [("sadbutsad", "sad", 0), ("leetcode", "leeto", -1), ("a", "a", 0),
             ("mississippi", "issip", 4), ("aaaaab", "aab", 3), ("abc", "abcd", -1)]
    passed = 0
    for t, (h, nd, exp) in enumerate(tests, 1):
        got = str_str(h, nd)
        ok = got == exp and str_str_naive(h, nd) == exp
        passed += ok
        print(f'Test {t}: ("{h}", "{nd}") -> {got}, expected {exp}  {"PASS" if ok else "FAIL"}')
    print(f"{passed}/{len(tests)} passed")
