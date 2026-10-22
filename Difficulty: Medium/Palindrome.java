class Solution {
    public int minimumSum(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        // Step 1: Make the string symmetric (Palindrome check)
        for (int i = 0; i < n / 2; i++) {
            char left = arr[i];
            char right = arr[n - 1 - i];

            if (left == '?' && right != '?') {
                arr[i] = right;
            } else if (left != '?' && right == '?') {
                arr[n - 1 - i] = left;
            } else if (left != '?' && right != '?' && left != right) {
                return -1; // Impossible to form a palindrome
            }
        }

        // Step 2: Fill remaining '?' using nearest left-side character
        char prev = '?';
        for (int i = 0; i < n; i++) {
            if (arr[i] != '?') {
                prev = arr[i];
            } else if (prev != '?') {
                arr[i] = prev;
            }
        }

        // Fill any remaining leading '?' using nearest right-side character
        for (int nIdx = n - 1; nIdx >= 0; nIdx--) {
            if (arr[nIdx] != '?') {
                prev = arr[nIdx];
            } else if (prev != '?') {
                arr[nIdx] = prev;
            }
        }

        // If the entire string was '?', default to 'a'
        for (int i = 0; i < n; i++) {
            if (arr[i] == '?') {
                arr[i] = 'a';
            }
        }

        // Step 3: Calculate the sum of absolute ASCII differences between adjacent characters
        int sum = 0;
        for (int i = 0; i < n - 1; i++) {
            sum += Math.abs(arr[i] - arr[i + 1]);
        }

        return sum;
    }
}
