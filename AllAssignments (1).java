import java.util.*;

public class AllAssignments {

    // =====================
    // 1) შეგიძლიათ პალინდრომი
    
    public static String canBePalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                if (isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1)) {
                    return "YES";
                } else {
                    return "NO";
                }
            }
            left++;
            right--;
        }
        return "YES";
    }

    private static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // =====================
    // 2) ყველა შესაძლო ფრჩხილი
    
    public static void printAllParentheses(int n) {
        if (n <= 0) {
            System.out.println("");
            return;
        }
        backtrack(new StringBuilder(), 0, 0, n);
    }

    private static void backtrack(StringBuilder sb, int open, int close, int n) {
        if (open == n && close == n) {
            System.out.println(sb.toString());
            return;
        }
        if (open < n) {
            sb.append('(');
            backtrack(sb, open + 1, close, n);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            backtrack(sb, open, close + 1, n);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    // =====================
    // 3) ორი დალაგებული სიის გაერთიანება
  
    public static List<Integer> merge(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) <= list2.get(j)) {
                result.add(list1.get(i++));
            } else {
                result.add(list2.get(j++));
            }
        }

        while (i < list1.size()) result.add(list1.get(i++));
        while (j < list2.size()) result.add(list2.get(j++));

        return result;
    }

    // =====================
    // 4) დიდ რიცხვს +1
  
    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }

    
    // 5) Max Area Container
    
    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int area = width * minHeight;
            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    
    // Main - ყველა ამოცანის ტესტირება
    
    public static void main(String[] args) {
        // 1) პალინდრომი
        String s = "abca";
        System.out.println("Can be palindrome: " + canBePalindrome(s)); // YES

        // 2) ყველა შესაძლო ფრჩხილი
        int n = 3;
        System.out.println("All parentheses combinations for n=" + n + ":");
        printAllParentheses(n);

        // 3) ორი დალაგებული სიის გაერთიანება
        List<Integer> list1 = Arrays.asList(1, 2, 4);
        List<Integer> list2 = Arrays.asList(1, 3, 4);
        List<Integer> merged = merge(list1, list2);
        System.out.println("Merged list: " + merged); // [1,1,2,3,4,4]

        // 4) დიდი რიცხვი +1
        int[] number1 = {1,2,3};
        int[] number2 = {9,9,9};
        System.out.println("PlusOne [1,2,3]: " + Arrays.toString(plusOne(number1))); // [1,2,4]
        System.out.println("PlusOne [9,9,9]: " + Arrays.toString(plusOne(number2))); // [1,0,0,0]

        // 5) Max Area Container
        int[] heights = {1,8,6,2,5,4,8,3,7};
        System.out.println("Max Area = " + maxArea(heights)); // 49
    }
}