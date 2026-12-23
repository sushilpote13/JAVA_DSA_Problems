class Solution(object):
    def combinationSum(self, candidates, target):
        result = []
        curr = []

        def generateList(index, sum):

            # Base condition
            if sum == target:
                result.append(curr[:])
                return

            if index == len(candidates) or sum > target:
                return

            # Don't choose the current number
            generateList(index + 1, sum)

            # Choose the current number
            curr.append(candidates[index])
            generateList(index, sum + candidates[index])

            # Backtrack
            curr.pop()

        generateList(0, 0)
        return result