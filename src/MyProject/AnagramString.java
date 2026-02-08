package MyProject;

public class AnagramString {
    public static void main(String[] args) {
        String str = "Listen";
        String str2 = "Silent";

        //Java 7 Approach
           /*  if (str.length() == str2.length()) {
           char[] charArray = str.toLowerCase().toCharArray();
            Arrays.sort(charArray);
            char[] charArray1 = str2.toLowerCase().toCharArray();
            Arrays.sort(charArray1);
            boolean equals = Arrays.equals(charArray, charArray1);
            System.out.println("Given String are anagram " +equals);
        }else {
            System.out.println("Given String are not anagram");
        */

        //Java 8 Approach - 1

          /*  List<Character> collect = str.toLowerCase()
                    .chars()
                    .mapToObj(c -> (char) c)
                    .sorted()
                    .collect(Collectors.toList());

            List<Character> collect1 = str2.toLowerCase().chars()
                    .sorted()
                    .mapToObj(ch -> (char) ch)
                    .collect(Collectors.toList());

            System.out.println(collect.equals(collect1));
        }else {
            System.out.println("Given String is not Anagram");*/

        //Java 8 Approach - 2

        if (str.length() == str2.length()) {
            String string1 = str.toLowerCase().chars()
                    .sorted()
                    .collect(StringBuilder::new,
                            StringBuilder::appendCodePoint,
                            StringBuilder::append).toString();
            String string2 = str2.toLowerCase().chars()
                    .sorted()
                    .collect(StringBuilder::new,
                            StringBuilder::appendCodePoint,
                            StringBuilder::append).toString();

            System.out.println("String is anagram "+string1.equals(string2));

        } else {
            System.out.println("String is not anagram");
        }

    }
}



