
class Solution(object):
    def generateParenthesis(self, n):
        result = []
        cur = []

        def backtrack(open_count, close_count):

            # Base condition
            if open_count == n and close_count == n:
                result.append("".join(cur))
                return

            # Choice 1: Add opening bracket
            if open_count < n:
                cur.append("(")

                backtrack(open_count + 1, close_count)

                # Backtracking
                cur.pop()

            # Choice 2: Add closing bracket
            if close_count < open_count:
                cur.append(")")

                backtrack(open_count, close_count + 1)

                # Backtracking
                cur.pop()

        backtrack(0, 0)

        return result
