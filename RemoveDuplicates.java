import java.util.HashSet;
import java.util.Scanner;

class RemoveDuplicates {
    public static String removeduplicates(String s) {
        HashSet<Character> h = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        
        for (char ch : s.toCharArray()) {
            if (!h.contains(ch)) {
                h.add(ch);
                sb.append(ch);
            }
        }
        
        return sb.toString();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(removeduplicates(s));
    }
}
