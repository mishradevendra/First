package MyProject;

public class OddCharacter {
    public static void main(String[] args) {
        String str = "Devendra";
        for(int i = 0; i< str.length(); i +=2){
            System.out.println(str.charAt(i));
        }
    }
}
