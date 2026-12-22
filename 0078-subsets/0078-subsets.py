
class Solution(object):
    def createSubset(self, nums, cur, result, index):

        # Base condition
        if index == len(nums):
            result.append(cur[:])
            return

        # Choice 1: Don't include
        self.createSubset(nums, cur, result, index + 1)

        # Choice 2: Include
        cur.append(nums[index])

        self.createSubset(nums, cur, result, index + 1)

        # Backtracking
        cur.pop()

    def subsets(self, nums):
        result = []
        cur = []

        self.createSubset(nums, cur, result, 0)

        return result
