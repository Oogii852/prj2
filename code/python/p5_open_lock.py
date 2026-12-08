"""Problem 5: Open the Lock (LeetCode 752)
B level: breadth-first search (BFS) over string states, set for visited and deadends
A level: bidirectional BFS over integer states (0..10^k-1), bytearrays, no strings
Works for any number of wheels k = len(target) (LeetCode uses k = 4)
"""
from collections import deque


def open_lock_b(deadends, target):
    k = len(target)
    start = "0" * k
    visited = set(deadends)                     # deadends are never entered
    if start in visited:
        return -1
    queue = deque([start])
    visited.add(start)
    steps = 0
    while queue:
        for _ in range(len(queue)):             # one BFS level
            cur = queue.popleft()
            if cur == target:
                return steps
            for w in range(k):
                d = int(cur[w])
                for nd in ((d + 1) % 10, (d - 1) % 10):     # turn wheel w up / down
                    nxt = cur[:w] + str(nd) + cur[w + 1:]
                    if nxt not in visited:
                        visited.add(nxt)
                        queue.append(nxt)
        steps += 1
    return -1


def open_lock_a(deadends, target):
    k = len(target)
    total = 10 ** k
    pow10 = [10 ** w for w in range(k)]
    dead = bytearray(total)
    for d in deadends:
        dead[int(d)] = 1
    goal = int(target)
    if dead[0] or dead[goal]:
        return -1
    if goal == 0:
        return 0
    seen_a, seen_b = bytearray(total), bytearray(total)
    seen_a[0] = seen_b[goal] = 1
    front_a, front_b = [0], [goal]
    steps = 0
    while front_a and front_b:
        if len(front_a) > len(front_b):         # always expand the smaller frontier
            front_a, front_b = front_b, front_a
            seen_a, seen_b = seen_b, seen_a
        steps += 1
        nxt = []
        for cur in front_a:
            for p in pow10:
                digit = cur // p % 10
                up = cur - 9 * p if digit == 9 else cur + p
                down = cur + 9 * p if digit == 0 else cur - p
                for v in (up, down):
                    if seen_b[v]:               # the two searches met
                        return steps
                    if not seen_a[v] and not dead[v]:
                        seen_a[v] = 1
                        nxt.append(v)
        front_a = nxt
    return -1


class Solution:
    def openLock(self, deadends, target):
        return open_lock_a(deadends, target)


if __name__ == "__main__":
    tests = [(["0201", "0101", "0102", "1212", "2002"], "0202", 6), (["8888"], "0009", 1),
             (["8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"], "8888", -1),
             (["0000"], "8888", -1), ([], "0000", 0), ([], "5555", 20)]
    passed = 0
    for t, (dead, target, exp) in enumerate(tests, 1):
        b, a = open_lock_b(dead, target), open_lock_a(dead, target)
        ok = b == exp and a == exp
        passed += ok
        print(f'Test {t}: target="{target}", {len(dead)} deadends -> B={b}, A={a}, expected {exp}  '
              f'{"PASS" if ok else "FAIL"}')
    print(f"{passed}/{len(tests)} passed")
