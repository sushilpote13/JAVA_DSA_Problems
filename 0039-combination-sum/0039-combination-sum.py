class Solution(object):
    def combinationSum(self, candidates, target):
        result = []
        curr = []

        def generateList(index, target):

            # Target achieved
            if target == 0:
                result.append(curr[:])
                return

            # No more candidates
            if index == len(candidates):
                return

            # Skip current candidate
            generateList(index + 1, target)

            # Choose current candidate
            if candidates[index] <= target:
                curr.append(candidates[index])

                # Same index because repetition is allowed
                generateList(index, target - candidates[index])

                # Backtrack
                curr.pop()

        generateList(0, target)
        return result