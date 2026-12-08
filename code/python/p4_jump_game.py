"""Problem 4: Jump Game II (LeetCode 45)
B level: backward greedy - from the end, jump back to the LEFTMOST index that reaches it, O(n^2)
A level: forward greedy (implicit BFS by levels) - one pass with a jump window, O(n)
"""


def jump_b(nums):
    # target = last index; each step picks the leftmost i with i + nums[i] >= target
    target, jumps = len(nums) - 1, 0
    while target > 0:
        for i in range(target):                 # scan from the left
            if i + nums[i] >= target:           # farthest-back position that reaches target
                target = i
                jumps += 1
                break
    return jumps


def jump_a(nums):
    # [start, end] = indices reachable with `jumps` jumps (one BFS level)
    jumps = end = farthest = 0
    last = len(nums) - 1
    for i in range(last):
        if i + nums[i] > farthest:              # best reach of the next level
            farthest = i + nums[i]
        if i == end:                            # current level finished -> must jump
            jumps += 1
            end = farthest
            if end >= last:
                break
    return jumps


class Solution:
    def jump(self, nums):
        return jump_a(nums)


if __name__ == "__main__":
    tests = [([2, 3, 1, 1, 4], 2), ([2, 3, 0, 1, 4], 2), ([0], 0), ([1, 2], 1), ([1, 1, 1, 1], 3),
             ([5, 9, 3, 2, 1, 0, 2, 3, 3, 1, 0, 0], 3)]
    passed = 0
    for t, (nums, exp) in enumerate(tests, 1):
        b, a = jump_b(nums), jump_a(nums)
        ok = b == exp and a == exp
        passed += ok
        print(f"Test {t}: {nums} -> B={b}, A={a}, expected {exp}  {'PASS' if ok else 'FAIL'}")
    print(f"{passed}/{len(tests)} passed")
