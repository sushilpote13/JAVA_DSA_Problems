class Solution {
    public void generate(String digits,String[] alpha,List<String> result,
        StringBuilder current,int index) {
        // Base condition
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        int num = digits.charAt(index) - '2';
        String letters = alpha[num];

        for (int i = 0; i < letters.length(); i++) {

            // Choose
            current.append(letters.charAt(i));

            // Explore
            generate(digits, alpha, result, current, index + 1);

            // Undo choice
            current.deleteCharAt(current.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {

        String[] alpha = {
            "abc", "def", "ghi", "jkl",
            "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> result = new ArrayList<>();

        if (digits.isEmpty()) return result;

        generate(digits, alpha, result, new StringBuilder(), 0);

        return result;
    }
}