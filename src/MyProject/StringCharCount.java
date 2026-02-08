package MyProject;

public class StringCharCount {
        public static void main(String[] args) {
            String s = "aaabbccaabbbddaaaaaccccc";
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < s.length()) {
                char ch = s.charAt(i);
                int count = 0;
                while (i < s.length() && s.charAt(i) == ch) {
                    count++;
                    i++;
                }
                result.append(count).append(ch);  // Count first, then char
            }
            System.out.println(result);  // 3a2b2c2a3b2d5a5c
        }
    }


